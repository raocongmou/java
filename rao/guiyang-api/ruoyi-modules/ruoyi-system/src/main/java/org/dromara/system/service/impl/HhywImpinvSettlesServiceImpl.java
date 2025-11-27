package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IIeFilesuploadService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.system.service.IHhywImpinvSettlesService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 代理进口结算单主表Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpinvSettlesServiceImpl extends ServiceImpl<HhywImpinvSettlesMapper, HhywImpinvSettles> implements IHhywImpinvSettlesService {

    private final HhywImpinvSettlesMapper baseMapper;
    private final HhywImpinvSetPdtMapper hhywImpinvSetPdtMapper;
    private final HhywImpinvSetRecMapper hhywImpinvSetRecMapper;
    private final HhywImpinvSetPayfeeMapper hhywImpinvSetPayfeeMapper;
    private final HhywImpinvSetWareMapper hhywImpinvSetWareMapper;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final HhywImpcontractsMapper hhywImpcontractsMapper;
    private final HhywImpnoticsMapper hhywImpnoticsMapper;
    private final HhywCriditletterMapper hhywCriditletterMapper;
    private final IIeFilesuploadService ieFilesuploadService;
    private final HhywFinancesummaryMapper hhywFinancesummaryMapper;
    private  final VEmpMapper vempmapper;



    /**
     * 查询代理进口结算单主表
     *
     * @param pkid 主键
     * @return 代理进口结算单主表
     */
    @Override
    public HhywImpinvSettlesVo queryById(Long pkid) {
        if (pkid == null) {
            throw new ServiceException("主键不能为空");
        }

        HhywImpinvSettlesBo bo = new HhywImpinvSettlesBo();
        bo.setPkid(pkid);
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        bo.getParams().put("tenantId", tenantId);

        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(1);

        TableDataInfo<HhywImpinvSettlesVo> page = this.queryPageList(bo, pageQuery);
        List<HhywImpinvSettlesVo> rows = page.getRows();

        if (CollUtil.isEmpty(rows)) {
            throw new ServiceException("结算单不存在：" + pkid);
        }

        return rows.get(0);
    }

    /**
     * 分页查询代理进口结算单主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 代理进口结算单主表分页列表
     */
    @Override
    public TableDataInfo<HhywImpinvSettlesVo> queryPageList(HhywImpinvSettlesBo bo, PageQuery pageQuery) {
//        LambdaQueryWrapper<HhywImpinvSettles> lqw = buildQueryWrapper(bo);
//        Page<HhywImpinvSettlesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
//        List<HhywImpinvSettlesVo> listre = result.getRecords();
//        //去除字符串属性的前后空格
//        CommTools.clearStrBlank(listre);
//        return TableDataInfo.build(result);
        // 1) 分页查主表
        LambdaQueryWrapper<HhywImpinvSettles> lqw = buildQueryWrapper(bo);
        String field = "";
        String whereOr = "";

        Page<HhywImpinvSettles> page = pageQuery.build();
        page.addOrder(OrderItem.desc("pkid"));


        Page<HhywImpinvSettlesVo> result = baseMapper.selectVoPageEx(field, whereOr, page, bo, lqw);
        List<HhywImpinvSettlesVo> pageVos = result.getRecords();

        if (CollUtil.isEmpty(pageVos)) {
            return TableDataInfo.build(result);
        }

        // 2) 本页主键集合
        List<Long> ids = pageVos.stream()
            .map(HhywImpinvSettlesVo::getPkid)
            .filter(Objects::nonNull)
            .toList();

        if (CollUtil.isNotEmpty(ids)) {
            // 3) 一次性查四张子表
            List<HhywImpinvSetPdt> pdts = hhywImpinvSetPdtMapper.selectList(
                Wrappers.lambdaQuery(HhywImpinvSetPdt.class).in(HhywImpinvSetPdt::getSettleid, ids)
            );
            List<HhywImpinvSetRec> recs = hhywImpinvSetRecMapper.selectList(
                Wrappers.lambdaQuery(HhywImpinvSetRec.class).in(HhywImpinvSetRec::getSettleid, ids)
            );
            List<HhywImpinvSetPayfee> payfees = hhywImpinvSetPayfeeMapper.selectList(
                Wrappers.lambdaQuery(HhywImpinvSetPayfee.class).in(HhywImpinvSetPayfee::getSettleid, ids)
            );
            List<HhywImpinvSetWare> wares = hhywImpinvSetWareMapper.selectList(
                Wrappers.lambdaQuery(HhywImpinvSetWare.class).in(HhywImpinvSetWare::getSettleid, ids)
            );

            // 4) 分组映射
            Map<Long, List<HhywImpinvSetPdt>> pdtMap = pdts.stream()
                .filter(p -> p != null && p.getSettleid() != null)
                .collect(Collectors.groupingBy(HhywImpinvSetPdt::getSettleid));

            Map<Long, List<HhywImpinvSetRec>> recMap = recs.stream()
                .filter(r -> r != null && r.getSettleid() != null)
                .collect(Collectors.groupingBy(HhywImpinvSetRec::getSettleid));

            Map<Long, List<HhywImpinvSetPayfee>> payfeeMap = payfees.stream()
                .filter(pf -> pf != null && pf.getSettleid() != null)
                .collect(Collectors.groupingBy(HhywImpinvSetPayfee::getSettleid));

            Map<Long, List<HhywImpinvSetWare>> wareMap = wares.stream()
                .filter(w -> w != null && w.getSettleid() != null)
                .collect(Collectors.groupingBy(HhywImpinvSetWare::getSettleid));

            // 5) 回填到 VO
            for (HhywImpinvSettlesVo vo : pageVos) {
                Long id = vo.getPkid();
                vo.setPdtList(pdtMap.getOrDefault(id, Collections.emptyList()));
                vo.setRecList(recMap.getOrDefault(id, Collections.emptyList()));
                vo.setPayfeeList(payfeeMap.getOrDefault(id, Collections.emptyList()));
                vo.setWareList(wareMap.getOrDefault(id, Collections.emptyList()));

                List<HhywImpinvSetWare> wareList = wareMap.getOrDefault(id, Collections.emptyList());
                // 👉 新增这一段代码：计算 jssl（入库数量总和）
                BigDecimal jssl = wareList.stream()
                    .map(HhywImpinvSetWare::getSrksl)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                vo.setJssl(jssl);
            }
        }

        // 6.5) 格式化金额字段，避免前端显示 0E-8
        for (HhywImpinvSettlesVo vo : pageVos) {
            vo.setAmount1(formatDecimal(vo.getAmount1()));
            vo.setAmount2(formatDecimal(vo.getAmount2()));
            vo.setAmount3(formatDecimal(vo.getAmount3()));
            vo.setAmount4(formatDecimal(vo.getAmount4()));
            vo.setAmount5(formatDecimal(vo.getAmount5()));
            vo.setAmount6(formatDecimal(vo.getAmount6()));
            vo.setAmount7(formatDecimal(vo.getAmount7()));
            vo.setAmount8(formatDecimal(vo.getAmount8()));
            vo.setAmount9(formatDecimal(vo.getAmount9()));
            vo.setAmount10(formatDecimal(vo.getAmount10()));
            vo.setAmount11(formatDecimal(vo.getAmount11()));
            vo.setAmount12(formatDecimal(vo.getAmount12()));
            vo.setTaxamount1(formatDecimal(vo.getTaxamount1()));
            vo.setTaxamount2(formatDecimal(vo.getTaxamount2()));
            vo.setTaxamount3(formatDecimal(vo.getTaxamount3()));
        }

        // 7) 去除字符串属性前后空格
        CommTools.clearStrBlank(pageVos);

        // 8) 返回
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的代理进口结算单主表列表
     *
     * @param bo 查询条件
     * @return 代理进口结算单主表列表
     */
    @Override
    public List<HhywImpinvSettlesVo> queryList(HhywImpinvSettlesBo bo) {
        LambdaQueryWrapper<HhywImpinvSettles> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoListEx(lqw);
    }


    private LambdaQueryWrapper<HhywImpinvSettles> buildQueryWrapper(HhywImpinvSettlesBo bo) {
        //  Map<String, Object> params = bo.getParams();
        Map<String, Object> params = bo.getParams();
        if (params == null) {
            params = new HashMap<>();
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        String tenantId = loginUser.getTenantId();
        LambdaQueryWrapper<HhywImpinvSettles> lqw = Wrappers.<HhywImpinvSettles>lambdaQuery(HhywImpinvSettles.class)
            .eq(StringUtils.isNotBlank(tenantId), HhywImpinvSettles::getTenantId, tenantId);

        lqw.eq(bo.getPkid() != null, HhywImpinvSettles::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getSettleno()), HhywImpinvSettles::getSettleno, bo.getSettleno());
        lqw.eq(bo.getDocdate() != null, HhywImpinvSettles::getDocdate, bo.getDocdate());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywImpinvSettles::getConamejc, bo.getConamejc());
        lqw.like(bo.getDeptid() != null, HhywImpinvSettles::getDeptid, bo.getDeptid());
        lqw.eq(bo.getEmployeeid() != null, HhywImpinvSettles::getEmployeeid, bo.getEmployeeid());
        lqw.like(bo.getSaleperson() != null, HhywImpinvSettles::getSaleperson, bo.getSaleperson());
        lqw.like(bo.getEmpid() != null, HhywImpinvSettles::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolno()), HhywImpinvSettles::getProtocolno, bo.getProtocolno());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorno()), HhywImpinvSettles::getVendorno, bo.getVendorno());
        lqw.like(StringUtils.isNotBlank(bo.getVendorname()), HhywImpinvSettles::getVendorname, bo.getVendorname());
        lqw.eq(StringUtils.isNotBlank(bo.getOrdertypeno()), HhywImpinvSettles::getOrdertypeno, bo.getOrdertypeno());
        lqw.eq(StringUtils.isNotBlank(bo.getOrdertype()), HhywImpinvSettles::getOrdertype, bo.getOrdertype());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywImpinvSettles::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate1() != null, HhywImpinvSettles::getExchrate1, bo.getExchrate1());
        lqw.eq(bo.getExchrate2() != null, HhywImpinvSettles::getExchrate2, bo.getExchrate2());
        //lqw.eq(StringUtils.isNotBlank(bo.getAuditstatus()), HhywImpinvSettles::getAuditstatus, bo.getAuditstatus());
        lqw.eq(bo.getAuditorid() != null, HhywImpinvSettles::getAuditorid, bo.getAuditorid());
        lqw.eq(bo.getAuditdate() != null, HhywImpinvSettles::getAuditdate, bo.getAuditdate());
        lqw.eq(bo.getAmount1() != null, HhywImpinvSettles::getAmount1, bo.getAmount1());
        lqw.eq(bo.getAmount2() != null, HhywImpinvSettles::getAmount2, bo.getAmount2());
        lqw.eq(bo.getAmount3() != null, HhywImpinvSettles::getAmount3, bo.getAmount3());
        lqw.eq(bo.getAmount4() != null, HhywImpinvSettles::getAmount4, bo.getAmount4());
        lqw.eq(bo.getAmount5() != null, HhywImpinvSettles::getAmount5, bo.getAmount5());
        lqw.eq(bo.getAmount6() != null, HhywImpinvSettles::getAmount6, bo.getAmount6());
        lqw.eq(bo.getAmount7() != null, HhywImpinvSettles::getAmount7, bo.getAmount7());
        lqw.eq(bo.getAmount8() != null, HhywImpinvSettles::getAmount8, bo.getAmount8());
        lqw.eq(bo.getAmount9() != null, HhywImpinvSettles::getAmount9, bo.getAmount9());
        lqw.eq(bo.getAmount10() != null, HhywImpinvSettles::getAmount10, bo.getAmount10());
        lqw.eq(bo.getAmount11() != null, HhywImpinvSettles::getAmount11, bo.getAmount11());
        lqw.eq(bo.getAmount12() != null, HhywImpinvSettles::getAmount12, bo.getAmount12());
        lqw.eq(bo.getTaxamount1() != null, HhywImpinvSettles::getTaxamount1, bo.getTaxamount1());
        lqw.eq(bo.getTaxamount2() != null, HhywImpinvSettles::getTaxamount2, bo.getTaxamount2());
        lqw.eq(bo.getTaxamount3() != null, HhywImpinvSettles::getTaxamount3, bo.getTaxamount3());
        lqw.eq(bo.getAtr() != null, HhywImpinvSettles::getAtr, bo.getAtr());
        lqw.eq(StringUtils.isNotBlank(bo.getAccounttype()), HhywImpinvSettles::getAccounttype, bo.getAccounttype());
        lqw.eq(bo.getFeerate() != null, HhywImpinvSettles::getFeerate, bo.getFeerate());
        lqw.eq(StringUtils.isNotBlank(bo.getMemo()), HhywImpinvSettles::getMemo, bo.getMemo());
        lqw.eq(bo.getDocid() != null, HhywImpinvSettles::getDocid, bo.getDocid());
        lqw.like(StringUtils.isNotBlank(bo.getDocno()), HhywImpinvSettles::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getBasetype()), HhywImpinvSettles::getBasetype, bo.getBasetype());
        lqw.like(StringUtils.isNotBlank(bo.getRefno1()), HhywImpinvSettles::getRefno1, bo.getRefno1());
        lqw.eq(bo.getFlag1() != null, HhywImpinvSettles::getFlag1, bo.getFlag1());
        lqw.eq(bo.getSetdate() != null, HhywImpinvSettles::getSetdate, bo.getSetdate());
        lqw.eq(bo.getSysdate() != null, HhywImpinvSettles::getSysdate, bo.getSysdate());

        applyBetweenStr(lqw, params, "begindocdate", "enddocdate", HhywImpinvSettles::getDocdate);

        Object auditstatusObj = params.get("auditstatus");

        if (auditstatusObj instanceof Collection<?> coll && CollUtil.isNotEmpty(coll)) {
            // 前端传数组：["Y","N"]
            lqw.in(HhywImpinvSettles::getAuditstatus, coll);

        } else if (auditstatusObj instanceof String str && StrUtil.isNotBlank(str)) {
            if (str.contains(",")) {
                // 前端传逗号分隔字符串："Y,N"
                List<String> list = Arrays.stream(str.split(","))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .toList();
                lqw.in(HhywImpinvSettles::getAuditstatus, list);
            } else {
                // 前端传单个值："Y"
                lqw.eq(HhywImpinvSettles::getAuditstatus, str.trim());
            }
        }
        String keyword = Convert.toStr(params.get("keyword"));
        if (StrUtil.isNotBlank(keyword)) {
            // 只对 vendorname 做模糊查询
            lqw.like(HhywImpinvSettles::getVendorname, keyword);
        }
        return lqw;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywImpinvSettlesVo insertByBo(JSONObject param) {
        // 1. 主表参数转对象
        HhywImpinvSettles main = BeanUtil.toBean(param, HhywImpinvSettles.class);
        if (main == null) {
            throw new ServiceException("结算单数据不能为空");
        }
        // 如果没传结算单号，则自动生成
        if (StrUtil.isBlank(main.getSettleno())) {
            Object codeObj = commFuncServiceImpl.getNextObjno("JS02", "");
            String settleno = java.util.Objects.toString(codeObj, null);
            if (StrUtil.isBlank(settleno)) {
                throw new ServiceException("生成结算单号失败");
            }
            main.setSettleno(settleno);
        } else {
            // 唯一性校验
            long cnt = this.count(Wrappers.lambdaQuery(HhywImpinvSettles.class)
                .eq(HhywImpinvSettles::getSettleno, main.getSettleno()));
            if (cnt > 0) {
                throw new ServiceException("结算单号已存在，不能重复插入：" + main.getSettleno());
            }
        }

        // 3. 设置制单人、制单时间
        LoginUser loginUser = LoginHelper.getLoginUser();
        main.setEmpid(loginUser.getEmployeeid());  // 制单人
        main.setSetdate(DateUtil.date());          // 制单日期
        main.setSysdate(DateUtil.date());          // 系统日期
        main.setAuditstatus("D"); // 审核状态
        //插入主表
        this.save(main);

        Long pkid = main.getPkid();
        String settleno = main.getSettleno();

        // 初始化返回VO
        HhywImpinvSettlesVo resultVo = this.baseMapper.selectVoById(pkid);

        // 5. 插入商品明细
        JSONArray pdtArray = param.getJSONObject("pdtList").getJSONArray("insertRecords");
        List<HhywImpinvSetPdt> pdtList = new ArrayList<>();
        if (CollUtil.isNotEmpty(pdtArray)) {
            List<HhywImpinvSetPdt> tempPdtList = pdtArray.toList(HhywImpinvSetPdt.class);
            for (HhywImpinvSetPdt item : tempPdtList) {
                item.setSettleid(pkid);
                item.setSettleno(settleno);
                item.setSysdate(DateUtil.date());
                hhywImpinvSetPdtMapper.insert(item);
                pdtList.add(item);
            }
        }
        resultVo.setPdtList(pdtList);

        // 6. 插入收款信息
        JSONArray recArray = param.getJSONObject("recList").getJSONArray("insertRecords");
        List<HhywImpinvSetRec> recList = new ArrayList<>();
        if (CollUtil.isNotEmpty(recArray)) {
            List<HhywImpinvSetRec> tempRecList = recArray.toList(HhywImpinvSetRec.class);
            for (HhywImpinvSetRec item : tempRecList) {
                item.setSettleid(pkid);
                item.setSettleno(settleno);
                item.setSysdate(DateUtil.date());
                hhywImpinvSetRecMapper.insert(item);
                recList.add(item);
            }
        }
        resultVo.setRecList(recList);

        // 7. 插入付款信息
        JSONArray payfeeArray = param.getJSONObject("payfeeList").getJSONArray("insertRecords");
        List<HhywImpinvSetPayfee> payfeeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(payfeeArray)) {
            List<HhywImpinvSetPayfee> tempPayfeeList = payfeeArray.toList(HhywImpinvSetPayfee.class);
            for (HhywImpinvSetPayfee item : tempPayfeeList) {
                item.setSettleid(pkid);
                item.setSettleno(settleno);
                item.setSysdate(DateUtil.date());
                hhywImpinvSetPayfeeMapper.insert(item);
                payfeeList.add(item);
            }
        }
        resultVo.setPayfeeList(payfeeList);

        // 8. 插入出入库信息
        JSONArray wareArray = param.getJSONObject("wareList").getJSONArray("insertRecords");
        List<HhywImpinvSetWare> wareList = new ArrayList<>();
        if (CollUtil.isNotEmpty(wareArray)) {
            List<HhywImpinvSetWare> tempWareList = wareArray.toList(HhywImpinvSetWare.class);
            for (HhywImpinvSetWare item : tempWareList) {
                item.setSettleid(pkid);
                item.setSettleno(settleno);
                item.setSysdate(DateUtil.date());
                hhywImpinvSetWareMapper.insert(item);
                wareList.add(item);
            }
        }
        resultVo.setWareList(wareList);


        Map<String, Object> financeMap = this.getFinanceAmountsByDocid(JSONUtil.createObj().set("docid", main.getDocid()));



        BigDecimal amount5 = Convert.toBigDecimal(financeMap.get("amount5"));
        BigDecimal fyamount = Convert.toBigDecimal(financeMap.get("fyamount"));
        BigDecimal amount7 = Convert.toBigDecimal(financeMap.get("amount7"));
        BigDecimal tax1 = Convert.toBigDecimal(financeMap.get("taxamount1"));
        BigDecimal tax2 = Convert.toBigDecimal(financeMap.get("taxamount2"));
        BigDecimal tax3 = Convert.toBigDecimal(financeMap.get("taxamount3"));

        BigDecimal feeamount = amount5;

        // 更新主表金额字段
        main.setAmount5(amount5);
        main.setFeeamount(feeamount);
        main.setFyamount(fyamount);
        main.setAmount7(amount7);
        main.setTaxamount1(tax1);
        main.setTaxamount2(tax2);
        main.setTaxamount3(tax3);
        this.updateById(main); // 再更新一次主表字段

        // ===== 计算 jsamount = amount5 + fyamount + taxamount1 + taxamount2 + taxamount3 + amount7 =====jsamount是结算金额

        HhywImpinvSettles updated = this.getById(pkid);
        BigDecimal jsamount = BigDecimal.ZERO;

        jsamount = jsamount.add(Optional.ofNullable(updated.getAmount5()).orElse(BigDecimal.ZERO));
        jsamount = jsamount.add(Optional.ofNullable(updated.getFyamount()).orElse(BigDecimal.ZERO));
        jsamount = jsamount.add(Optional.ofNullable(updated.getTaxamount1()).orElse(BigDecimal.ZERO));
        jsamount = jsamount.add(Optional.ofNullable(updated.getTaxamount2()).orElse(BigDecimal.ZERO));
        jsamount = jsamount.add(Optional.ofNullable(updated.getTaxamount3()).orElse(BigDecimal.ZERO));
        jsamount = jsamount.add(Optional.ofNullable(updated.getAmount7()).orElse(BigDecimal.ZERO));

        updated.setJsamount(jsamount);
        this.updateById(updated);


        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(main.getPkid());
                obj.setObjno(main.getSettleno());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        HhywImpinvSettlesVo vo = MapstructUtils.convert(main, HhywImpinvSettlesVo.class);


        vo.setPdtList(hhywImpinvSetPdtMapper.selectList(
            Wrappers.lambdaQuery(HhywImpinvSetPdt.class).eq(HhywImpinvSetPdt::getSettleid, pkid)
        ));
        vo.setRecList(hhywImpinvSetRecMapper.selectList(
            Wrappers.lambdaQuery(HhywImpinvSetRec.class).eq(HhywImpinvSetRec::getSettleid, pkid)
        ));

        vo.setPayfeeList(hhywImpinvSetPayfeeMapper.selectList(
            Wrappers.lambdaQuery(HhywImpinvSetPayfee.class).eq(HhywImpinvSetPayfee::getSettleid, pkid)
        ));

        vo.setWareList(hhywImpinvSetWareMapper.selectList(
            Wrappers.lambdaQuery(HhywImpinvSetWare.class).eq(HhywImpinvSetWare::getSettleid, pkid)
        ));
        return vo;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywImpinvSettlesVo updateByBo(JSONObject param) {

        // 1. 主表更新
        HhywImpinvSettles main = BeanUtil.toBean(param, HhywImpinvSettles.class);
        if (main == null || main.getPkid() == null) {
            throw new ServiceException("主表不能为空，且必须包含主键 ID");
        }

        // 校验重复（可选）
        if (StrUtil.isBlank(main.getSettleno())) {
            throw new ServiceException("结算单号不能为空");
        }

        LambdaQueryWrapper<HhywImpinvSettles> wrapper = Wrappers.lambdaQuery(HhywImpinvSettles.class)
            .eq(HhywImpinvSettles::getSettleno, main.getSettleno())
            .ne(HhywImpinvSettles::getPkid, main.getPkid());

        long count = this.count(wrapper);
        if (count > 0) {
            throw new ServiceException("结算单号已存在：" + main.getSettleno());
        }

        this.updateById(main);

        Long pkid = main.getPkid();
        String settleno = main.getSettleno();

        // ========== 2. 商品明细（pdtList） ==========
        JSONObject pdtObj = param.getJSONObject("pdtList");
        if (pdtObj != null) {
            JSONArray insertArr = pdtObj.getJSONArray("insertRecords");
            JSONArray updateArr = pdtObj.getJSONArray("updateRecords");
            JSONArray removeArr = pdtObj.getJSONArray("removeRecords");

            if (CollUtil.isNotEmpty(insertArr)) {
                List<HhywImpinvSetPdt> list = insertArr.toList(HhywImpinvSetPdt.class);
                for (HhywImpinvSetPdt item : list) {
                    item.setSettleid(pkid);
                    item.setSettleno(settleno);
                    item.setSysdate(DateUtil.date());
                    hhywImpinvSetPdtMapper.insert(item);
                }
            }

            if (CollUtil.isNotEmpty(updateArr)) {
                List<HhywImpinvSetPdt> item = updateArr.toList(HhywImpinvSetPdt.class);
                hhywImpinvSetPdtMapper.updateById(item);
            }


            if (CollUtil.isNotEmpty(removeArr)) {
                List<Long> delIds = new ArrayList<>();
                for (int i = 0; i < removeArr.size(); i++) {
                    Long id = removeArr.getJSONObject(i).getLong("pkid");
                    if (id != null) delIds.add(id);
                }
                if (CollUtil.isNotEmpty(delIds)) {
                    hhywImpinvSetPdtMapper.deleteBatchIds(delIds);
                }
            }
        }

        // ========== 3. 收款明细（recList） ==========
        JSONObject recObj = param.getJSONObject("recList");
        if (recObj != null) {
            JSONArray insertArr = recObj.getJSONArray("insertRecords");
            JSONArray updateArr = recObj.getJSONArray("updateRecords");
            JSONArray removeArr = recObj.getJSONArray("removeRecords");

            if (CollUtil.isNotEmpty(insertArr)) {
                List<HhywImpinvSetRec> item = insertArr.toList(HhywImpinvSetRec.class);
                hhywImpinvSetRecMapper.insert(item);

            }

            if (CollUtil.isNotEmpty(updateArr)) {
                List<HhywImpinvSetRec> item = updateArr.toList(HhywImpinvSetRec.class);
                hhywImpinvSetRecMapper.updateById(item);

            }

            if (CollUtil.isNotEmpty(removeArr)) {
                List<Long> delIds = new ArrayList<>();
                for (int i = 0; i < removeArr.size(); i++) {
                    Long id = removeArr.getJSONObject(i).getLong("pkid");
                    if (id != null) delIds.add(id);
                }
                if (CollUtil.isNotEmpty(delIds)) {
                    hhywImpinvSetRecMapper.deleteBatchIds(delIds);
                }
            }
        }

        // ========== 4. 付款信息（payfeeList） ==========
        JSONObject payfeeObj = param.getJSONObject("payfeeList");
        if (payfeeObj != null) {
            JSONArray insertArr = payfeeObj.getJSONArray("insertRecords");
            JSONArray updateArr = payfeeObj.getJSONArray("updateRecords");
            JSONArray removeArr = payfeeObj.getJSONArray("removeRecords");

            if (CollUtil.isNotEmpty(insertArr)) {
                List<HhywImpinvSetPayfee> item = insertArr.toList(HhywImpinvSetPayfee.class);
                hhywImpinvSetPayfeeMapper.insert(item);

            }

            if (CollUtil.isNotEmpty(updateArr)) {
                List<HhywImpinvSetPayfee> item = updateArr.toList(HhywImpinvSetPayfee.class);
                hhywImpinvSetPayfeeMapper.updateById(item);

            }

            if (CollUtil.isNotEmpty(removeArr)) {
                List<Long> delIds = new ArrayList<>();
                for (int i = 0; i < removeArr.size(); i++) {
                    Long id = removeArr.getJSONObject(i).getLong("pkid");
                    if (id != null) delIds.add(id);
                }
                if (CollUtil.isNotEmpty(delIds)) {
                    hhywImpinvSetPayfeeMapper.deleteBatchIds(delIds);
                }
            }
        }

        // ========== 5. 出入库信息（wareList） ==========
        JSONObject wareObj = param.getJSONObject("wareList");
        if (wareObj != null) {
            JSONArray insertArr = wareObj.getJSONArray("insertRecords");
            JSONArray updateArr = wareObj.getJSONArray("updateRecords");
            JSONArray removeArr = wareObj.getJSONArray("removeRecords");

            if (CollUtil.isNotEmpty(insertArr)) {
                List<HhywImpinvSetWare> item = insertArr.toList(HhywImpinvSetWare.class);
                hhywImpinvSetWareMapper.insert(item);

            }

            if (CollUtil.isNotEmpty(updateArr)) {
                List<HhywImpinvSetWare> item = updateArr.toList(HhywImpinvSetWare.class);
                hhywImpinvSetWareMapper.updateById(item);
            }

            if (CollUtil.isNotEmpty(removeArr)) {
                List<Long> delIds = new ArrayList<>();
                for (int i = 0; i < removeArr.size(); i++) {
                    Long id = removeArr.getJSONObject(i).getLong("pkid");
                    if (id != null) delIds.add(id);
                }
                if (CollUtil.isNotEmpty(delIds)) {
                    hhywImpinvSetWareMapper.deleteBatchIds(delIds);
                }
            }
        }

//        this.refreshFeeAmountByDocid(pkid);

        // ========== 6. 附件信息（IeFilesupload） ==========
        JSONObject fileJson = param.getJSONObject("IeFilesupload");
        if (fileJson != null) {
            if (fileJson.containsKey("insertRecords")) {
                List<IeFilesuploadBo> addList = BeanUtil.copyToList(fileJson.getJSONArray("insertRecords"), IeFilesuploadBo.class);
                CollUtil.map(addList, f -> {
                    f.setDocentry(pkid);
                    f.setObjno(settleno);
                    return f;
                }, false);
                ieFilesuploadService.addall(addList);
            }

            // 删除附件
            if (fileJson != null && fileJson.containsKey("removeRecords")) {
                JSONArray delArr = fileJson.getJSONArray("removeRecords");
                List<IeFilesuploadBo> deleteList = BeanUtil.copyToList(delArr, IeFilesuploadBo.class);
                if (CollUtil.isNotEmpty(deleteList)) {
                    ieFilesuploadService.delall(deleteList);
                }
            }

        }

        return this.queryById(pkid);
    }


    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpinvSettles entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除代理进口结算单主表信息
     *
     * @param pkids 待删除的主键集合
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteWithValidByIds(List<Long> pkids) {
        // 1. 删除子表 - 商品明细
        hhywImpinvSetPdtMapper.delete(
            Wrappers.lambdaQuery(HhywImpinvSetPdt.class).in(HhywImpinvSetPdt::getSettleid, pkids)
        );

        // 2. 删除子表 - 收款信息
        hhywImpinvSetRecMapper.delete(
            Wrappers.lambdaQuery(HhywImpinvSetRec.class).in(HhywImpinvSetRec::getSettleid, pkids)
        );

        // 3. 删除子表 - 付款信息
        hhywImpinvSetPayfeeMapper.delete(
            Wrappers.lambdaQuery(HhywImpinvSetPayfee.class).in(HhywImpinvSetPayfee::getSettleid, pkids)
        );

        // 4. 删除子表 - 出入库信息
        hhywImpinvSetWareMapper.delete(
            Wrappers.lambdaQuery(HhywImpinvSetWare.class).in(HhywImpinvSetWare::getSettleid, pkids)
        );


        // 6. 删除主表
        baseMapper.deleteBatchIds(pkids);
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param HhywImpinvSettlesBos
     * @return
     */
    @Override
    public boolean insertBatch(List<HhywImpinvSettlesBo> HhywImpinvSettlesBos) {
        List<HhywImpinvSettles> HhywImpinvSettless = BeanUtil.copyToList(HhywImpinvSettlesBos, HhywImpinvSettles.class);
        return baseMapper.saveBatchCom(HhywImpinvSettless);
    }

    /**
     * 查询所有金额数据
     */

    @Override
    public Map<String, Object> getFinanceAmountsByDocid(JSONObject param) {
            Long impordersid = param.getLong("docid"); // 进口定单ID
            if (impordersid == null) {
                throw new ServiceException("缺少 docid（进口定单ID）");
            }

            Map<String, Object> result = new HashMap<>();

            // ===== amount1: 进口订单原币金额 =====
            HhywImpcontracts contract = hhywImpcontractsMapper.selectOne(
                Wrappers.lambdaQuery(HhywImpcontracts.class)
                    .eq(HhywImpcontracts::getImpordersid, impordersid)
                    .last("limit 1")
            );
            putAmount(result, "amount1",
                Optional.ofNullable(contract).map(HhywImpcontracts::getTotalprice).orElse(BigDecimal.ZERO));

            // ===== amount2: 信用证原币金额合计 =====
            putAmount(result, "amount2", baseMapper.sumAmountByOrderno(impordersid,"LC04"));

            // ===== amount3: 到单原币金额合计 =====
            putAmount(result, "amount3", baseMapper.sumTotalPriceByOrderno(impordersid,"SM17"));

            // ===== amount4 + amount5: 付款单原币合计 + CNY合计 =====
            Map<String, BigDecimal> payAmount = baseMapper.sumDueSumAndAmountByOrderid(impordersid);
            BigDecimal amount4 = payAmount.getOrDefault("amount4", BigDecimal.ZERO);
            BigDecimal amount5 = payAmount.getOrDefault("amount5", BigDecimal.ZERO);

            putAmount(result, "amount4", amount4);
            putAmount(result, "amount5", amount5);

            // ===== amount6: 收款记录 CNY 合计 =====
            putAmount(result, "amount6", baseMapper.sumPayAmountByOrderno(impordersid));

            // ===== amount7: 手续费 = amount5 * feerate =====
             BigDecimal feeRate = Optional.ofNullable(contract)
            .map(HhywImpcontracts::getFeerate)
            .orElse(BigDecimal.ZERO);

            // 把费率当百分比使用
            BigDecimal percentRate = feeRate.divide(BigDecimal.valueOf(100), 8, RoundingMode.HALF_UP);

            putAmount(result, "amount7", amount4.multiply(percentRate));

            // ===== 税额明细 =====
            Map<String, Object> taxMap = baseMapper.selectTaxAmountByImpordersid(impordersid);
            if (taxMap != null) {
                putAmount(result, "taxamount1", Convert.toBigDecimal(taxMap.get("taxamount1")));
                putAmount(result, "taxamount2", Convert.toBigDecimal(taxMap.get("taxamount2")));
                putAmount(result, "taxamount3", Convert.toBigDecimal(taxMap.get("taxamount3")));
            } else {
                putAmount(result, "taxamount1", BigDecimal.ZERO);
                putAmount(result, "taxamount2", BigDecimal.ZERO);
                putAmount(result, "taxamount3", BigDecimal.ZERO);
            }

            //应收金额 取验收后的出库单的应收金额全部相加
            BigDecimal ysje = baseMapper.sumYsjeByImpordersid(impordersid);
            putAmount(result, "ysje", ysje);

            // fkje： 取所有付款单的折CNY金额
            BigDecimal fkje = baseMapper.sumFkjeByImpordersid(impordersid);
            putAmount(result, "fkje", fkje);

            //需支付金额 应收-收款Amount6
             BigDecimal amount6 = Convert.toBigDecimal(result.get("amount6"));
             putAmount(result, "amount8", ysje.subtract(amount6));


             putAmount(result, "fyamount", baseMapper.sumFyAmountByDocid(impordersid));

//             ===== fyamount：费用合计（非税费项） =====
//           Long settleid = baseMapper.selectSettleidByImpordersid(impordersid);

        Date criditdate = hhywCriditletterMapper.selectCriditdateByImpordersid(impordersid);
        result.put("criditdate", criditdate);
        return result;

        }




    /**
     * 查询所有子表内容返回
     *
     * @param param
     * @return
     */
    @Override
    public Map<String, Object> getRefSubListByDocno(JSONObject param) {
        Long impordersid = param.getLong("docid"); // 进口定单ID
        if (impordersid == null) {
            throw new ServiceException("缺少 docid（进口定单ID）");
        }


        Map<String, Object> result = new HashMap<>();
        // ========== ① 商品明细（订单或到单） ==========
        List<HhywImpinvSetPdtVo> pdtList = baseMapper.selectItemListByOrderno(impordersid);
        result.put("pdtList", pdtList);

        // ========== ⑤ 信用证当日汇率（rmbexchrate → exchrate1） ==========
        BigDecimal exchrate1 = baseMapper.selectExchRateByOrderno(impordersid);
        result.put("exchrate1", exchrate1);

        // ========== ② 收款明细 ==========
        List<HhywImpinvSetRecVo> recList = baseMapper.selectRecListByOrderno(impordersid);
        result.put("recList", recList);


        // ========== ③ 付款明细 ==========
        List<HhywImpinvSetPayfeeVo> payList = baseMapper.selectPayfeeListByOrderno(impordersid);
        // 计算 amount2 = amount1 * exchrate
        for (HhywImpinvSetPayfeeVo pay : payList) {
            BigDecimal amount1 = pay.getAmount1();
            BigDecimal exchrate = pay.getExchrate();

            if (amount1 != null && exchrate != null) {
                // 保留2位小数四舍五入（根据你项目需要调整精度）
                BigDecimal amount2 = amount1.multiply(exchrate).setScale(2, RoundingMode.HALF_UP);
                pay.setAmount2(amount2);
            }
        }
        result.put("payList", payList);


        // ========== ④ 出入库明细 ==========
        List<Long> impordersIds = Collections.singletonList(impordersid);
        List<HhywImpinvSetWareVo> wareList = baseMapper.selectWareListByOrderno(impordersIds);
        result.put("wareList", wareList);




        return result;
    }

    @Override
    public TableDataInfo<HhywImpinvSettlesVo> selectVoListEx(HhywImpinvSettlesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpinvSettles> lqw = buildQueryWrapper(bo);
        Page<HhywImpinvSettles> page = pageQuery.build();
        page.setOrders(new ArrayList<>()); // 避免 null
        page.addOrder(OrderItem.desc("pkid")); // 自定义排序字段

        Page<HhywImpinvSettlesVo> result = baseMapper.selectVoPageEx(null, null, page, bo, lqw);
        // 遍历每个 VO，计算 wareList 的 srk_sl 总和
        for (HhywImpinvSettlesVo vo : result.getRecords()) {
            Long settleId = vo.getPkid(); // 主表主键 ID


            if (settleId != null) {

                // 拼接商品名
                String pdtnames = baseMapper.selectPdtNamesBySettleId(settleId);
                vo.setPdtnames(pdtnames);

                Long impordersid = baseMapper.selectDocidBySettleid(settleId);
                if (impordersid != null) {

                    List<Long> expNoticsIds = baseMapper.selectExpNoticsIdsByImpordersid(impordersid);

                    if (CollUtil.isNotEmpty(expNoticsIds)) {

                        List<HhywImpinvSetWareVo> wareVoList = baseMapper.selectWareListByOrderno(expNoticsIds);


                        BigDecimal jssl = baseMapper.selectJsslBySettleid(settleId);
                        vo.setJssl(jssl);

                    }
                    }
            }

            vo.setAmount2(formatDecimal(vo.getAmount2()));
            vo.setAmount7(formatDecimal(vo.getAmount7()));
        }


        return TableDataInfo.build(result);

    }



    /**
     * 权限控制 - 结算单
     */
    @Override
    public TableDataInfo<HhywImpinvSettlesVo> getSettlesList(int userid, HhywImpinvSettlesBo bo, PageQuery pageQuery) {
        // 模块标识：结算单
        String objectno = "JS02";

        // 业务员数据权限 (合作方ID + 业务员ID)
        String sd01 = commFuncServiceImpl.getDatashareSyntax(objectno, userid, "hhyw_impinv_settles.employeeid", "hhyw_impinv_settles.saleperson");//业务员
        // 部门/公司权限
        String iniQuerySyntax1 = commFuncServiceImpl.getIniQuerySyntax1(objectno);
        // 清理拼接语句头部的 AND
        String cleanIniQuerySyntax1 = StrUtil.removePrefixIgnoreCase(StrUtil.trimToEmpty(iniQuerySyntax1), "AND").trim();
        String cleanSd01 = StrUtil.removePrefixIgnoreCase(StrUtil.trimToEmpty(sd01), "AND").trim();

        String field = "";

          String whereOr = "";
        Map<String, Object> params = bo.getParams();

        // 构造 Wrapper
        LambdaQueryWrapper<HhywImpinvSettles> impinvSettlesLambdaQueryWrapper = buildQueryWrapper(bo);

        LoginUser loginUser = LoginHelper.getLoginUser();
        if (!StrUtil.equals("inner", loginUser.getSqlserverusertype())) {
            // 如果有额外逻辑，可以写在这里，比如非 inner 用户再做限制
            // sd01 = StrUtil.format("(hhyw_impinv_settles.employeeid = {} or hhyw_impinv_settles.empid = {})",
            //        loginUser.getEmployeeid(), loginUser.getEmployeeid());
        }

        // 数据权限拼接
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
//            sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());
            impinvSettlesLambdaQueryWrapper.eq(HhywImpinvSettles::getEmployeeid, loginUser.getEmployeeid());
        }

//        //数据权限
//        if (StrUtil.isNotBlank(impinvSettlesLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
////            如果有查询条件
//            //    whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
//        } else {
//            //没有查询条件  一般情况下
//
//           // whereOr = StrUtil.replace(StrUtil.format("{} AND {} AND {}", "UPPER ( hhyw_impinv_settles.auditstatus ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(iniQuerySyntax1), sd01), "hhyw_impinv_settles", "hhyw_impinv_settles");
//
//            whereOr = StrUtil.format(
//                "{} AND {} AND {}",
//                "UPPER(hhyw_impinv_settles.auditstatus) NOT IN ('Y', 'Y1', 'Y2')",
//                cleanIniQuerySyntax1,
//                cleanSd01
//            );
//        }

        if (StrUtil.isBlank(impinvSettlesLambdaQueryWrapper.getSqlSegment()) && StrUtil.isBlank(Convert.toStr(params.get("searchall")))) {
            List<String> whereConditions = new ArrayList<>();
            whereConditions.add("UPPER(hhyw_impinv_settles.auditstatus) NOT IN ('Y', 'Y1', 'Y2')");

            if (StrUtil.isNotBlank(cleanIniQuerySyntax1)) {
                whereConditions.add(cleanIniQuerySyntax1);
            }
            if (StrUtil.isNotBlank(cleanSd01)) {
                whereConditions.add(cleanSd01);
            }
        }
//        Page<HhywImpinvSettlesVo> impinvsettlesVos = baseMapper.selectVoPageEx( field, whereOr, pageQuery.build(), bo, impinvSettlesLambdaQueryWrapper);
//        CommTools.clearStrBlank(impinvsettlesVos.getRecords());
//
////        IPage<HhywImpcontractsVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
//        if (CollUtil.isEmpty(impinvsettlesVos.getRecords())) {
//            return TableDataInfo.build();
//        }
        Page<HhywImpinvSettles> page = pageQuery.build();
        page.setOrders(new ArrayList<>());
        page.addOrder(OrderItem.desc("pkid"));

        Page<HhywImpinvSettlesVo> result = baseMapper.selectVoPageEx(field, whereOr, page, bo, impinvSettlesLambdaQueryWrapper);

        // 字段后处理（pdtnames、jssl、amount2、amount7）
        for (HhywImpinvSettlesVo vo : result.getRecords()) {
            Long settleId = vo.getPkid();
            if (settleId != null) {
                // 商品名称拼接
                String pdtnames = baseMapper.selectPdtNamesBySettleId(settleId);
                vo.setPdtnames(pdtnames);

                Long impordersid = baseMapper.selectDocidBySettleid(settleId);
                if (impordersid != null) {
                    List<Long> expNoticsIds = baseMapper.selectExpNoticsIdsByImpordersid(impordersid);
                    if (CollUtil.isNotEmpty(expNoticsIds)) {
                        List<HhywImpinvSetWareVo> wareVoList = baseMapper.selectWareListByOrderno(expNoticsIds);
                        BigDecimal jssl = baseMapper.selectJsslBySettleid(settleId);
                        vo.setJssl(jssl);
                    }
                }
            }

            // 保留小数处理
            vo.setAmount2(formatDecimal(vo.getAmount2()));
            vo.setAmount7(formatDecimal(vo.getAmount7()));
        }

        CommTools.clearStrBlank(result.getRecords());
        return TableDataInfo.build(result);
        //return TableDataInfo.build(impinvsettlesVos);
    }

    private BigDecimal formatDecimal(BigDecimal val) {
        if (val == null) return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        return val.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 工具方法：金额写入 Map 时统一保留两位小数
     */
    private void putAmount(Map<String, Object> map, String key, BigDecimal value) {
        if (map == null || key == null) return;
        if (value == null) {
            map.put(key, BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
        } else {
            map.put(key, value.setScale(2, RoundingMode.HALF_UP));
        }
    }

    public static <T> void applyBetweenStr(LambdaQueryWrapper<T> wrapper, Map<String, Object> params,
                                           String beginKey, String endKey,
                                           SFunction<T, ?> column) {
        String beginStr = Convert.toStr(params.get(beginKey));
        String endStr = Convert.toStr(params.get(endKey));
        if (StrUtil.isNotBlank(beginStr) && StrUtil.isNotBlank(endStr)) {
            // 补全时间部分（如果只传了日期）
            if (beginStr.length() == 10) {
                beginStr += " 00:00:00";
            }
            if (endStr.length() == 10) {
                endStr += " 23:59:59";
            }
            wrapper.between(column, beginStr, endStr);
        } else if (StrUtil.isNotBlank(beginStr)) {
            if (beginStr.length() == 10) {
                beginStr += " 00:00:00";
            }
            wrapper.ge(column, beginStr);
        } else if (StrUtil.isNotBlank(endStr)) {
            if (endStr.length() == 10) {
                endStr += " 23:59:59";
            }
            wrapper.le(column, endStr);
        }
    }

    /**
     * 审批通过后回写
     * @param spf
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void AuditPassHandle(spFileaudit spf) {
        Integer objid = spf.getObjid();         // 主表 ID
        String objectno = spf.getObjectno();    // 模块编号，应为 JS02
        String auditstatus = spf.getAuditstatus();

        if (objid == null || !StrUtil.equalsIgnoreCase(objectno, "JS02")) {
            return;
        }

        boolean approved = "Y".equalsIgnoreCase(auditstatus)
            || "Y1".equalsIgnoreCase(auditstatus)
            || "Y2".equalsIgnoreCase(auditstatus);

        boolean revoke = "UN".equalsIgnoreCase(auditstatus)
            || "UA".equalsIgnoreCase(auditstatus);

        Date now = DateUtil.date();
        Long auditorid = Convert.toLong(spf.getAuditman());

        // JS02 技术服务单审批通过/撤回 → 回填字段
        baseMapper.update(
            null,
            Wrappers.<HhywImpinvSettles>lambdaUpdate()
                .set(approved, HhywImpinvSettles::getAuditdate, now)
                .set(approved, HhywImpinvSettles::getAuditorid, auditorid)
                .set(HhywImpinvSettles::getAuditstatus, auditstatus)
                .eq(HhywImpinvSettles::getPkid, Long.valueOf(objid))
        );


        // ② 插入台账记录 + 重新计算余额（仅在审批通过时执行）
        if (approved) {
            HhywImpinvSettles settle = baseMapper.selectById(objid);
            if (settle != null && settle.getAmount7() != null && settle.getAmount7().compareTo(BigDecimal.ZERO) != 0) {
                HhywFinancesummary summary = new HhywFinancesummary();
                summary.setRecDate(now);
                summary.setRano(settle.getSettleno()); // 使用结算单号
//                summary.setCoName(settle.getVendorname());
                summary.setOrderNo(settle.getDocno());
                summary.setItemType("代理费");
                summary.setCurrencyCode("RMB");
                summary.setDueAmount(settle.getAmount7()); // 原币手续费
                summary.setZcexchRate(new BigDecimal("1.0000")); // 汇率
                summary.setDueAmountS(settle.getAmount7()); // RMB折算金额
                summary.setSzType("结算");
                summary.setSysDate( now);
                summary.setSaleperSon(settle.getSaleperson());
                summary.setDeptId(settle.getDeptid());
                Map<String, Object> empInfo = baseMapper.selectEmpInfoByEmployeeId(settle.getEmployeeid());

//                Long empId = ((Number) empInfo.get("employeeid")).longValue();
                summary.setEmployeeId(Convert.toLong(empInfo.get("employeeid")));
                summary.setTenantId(Convert.toStr(empInfo.get("tenant_id")));
                summary.setJGCityID(Convert.toLong(empInfo.get("JGCityID")));
                summary.setStrength(Convert.toStr(empInfo.get("Strength")));
                summary.setJobDutyID(Convert.toLong(empInfo.get("JobDutyID")));
                summary.setFirstName(Convert.toStr(empInfo.get("FirstName")));
                hhywFinancesummaryMapper.insert(summary);
            }


        }
    }

    /**
     * 同意撤销审批 回写
     * @param spf
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void AuditCancelHandle(spFileaudit spf) {

        Integer objid = spf.getObjid();         // 主表ID
        String objectno = spf.getObjectno();    // 模块编号
//        String auditstatus = spf.getAuditstatus();

        // 只处理 JS02（代理结算）模块
        if (objid == null || !StrUtil.equalsIgnoreCase(objectno, "JS02")) {
            return;
        }

//        // 判断是否为撤销状态（UN 或 UA）
//        boolean revoke = "UN".equalsIgnoreCase(auditstatus)
//            || "UA".equalsIgnoreCase(auditstatus);
//        if (!revoke) return;

        // 1. 查结算单
        HhywImpinvSettles settle = baseMapper.selectById(objid);
        if (settle == null) return;

        String settleNo = settle.getSettleno();


        // 2. 查询将要删除的记录（带租户）
        List<HhywFinancesummary> records = hhywFinancesummaryMapper.selectList(
            Wrappers.lambdaQuery(HhywFinancesummary.class)
                .select(HhywFinancesummary::getRowNumber,
                    HhywFinancesummary::getRano,
                    HhywFinancesummary::getSzType,
                    HhywFinancesummary::getTenantId,
                    HhywFinancesummary::getEmployeeId)
                .eq(HhywFinancesummary::getRano, settleNo)
                .eq(HhywFinancesummary::getSzType, "结算")
                .eq(HhywFinancesummary::getItemType, "代理费")
        );
        if (CollUtil.isNotEmpty(records)) {
            List<Long> ids = records.stream()
                .map(HhywFinancesummary::getRowNumber)
                .filter(Objects::nonNull)
                .toList();

            String tenantId = records.get(0).getTenantId();  // 假设所有记录 tenant 一致

            int delCount = hhywFinancesummaryMapper.delete(
                Wrappers.lambdaQuery(HhywFinancesummary.class)
                    .in(HhywFinancesummary::getRowNumber, ids)
                    .eq(HhywFinancesummary::getTenantId, tenantId)  // 多租户必加
            );
            System.out.println("删除记录数：" + delCount);

        }

    }

    /**
     *
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, String> map) {


        String pkid = Convert.toStr(map.get("pkid"));
        if (ObjectUtil.isNull(pkid)){
            throw new ServiceException("请输入正确的发票号");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (loginUser == null || loginUser.getEmployeeid() == null) {
            throw new ServiceException("无法获取当前用户信息");
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywImpinvSettlesBo bo = new HhywImpinvSettlesBo();
        bo.setPkid(Convert.toLong(pkid));

        TableDataInfo<HhywImpinvSettlesVo> res = this.getSettlesList(Convert.toInt(loginUser.getEmployeeid()), bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }





}
