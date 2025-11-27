package org.dromara.system.service.impl;

import org.dromara.system.domain.vo.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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
    import org.dromara.system.domain.bo.HhywCheckinStockBo;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeFilesuploadService;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywImpnoticsBo;
import org.dromara.system.service.IHhywImpnoticsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
    import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 进口信用证Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-26
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpnoticsServiceImpl extends ServiceImpl<HhywImpnoticsMapper, HhywImpnotics> implements IHhywImpnoticsService {

    private final HhywImpnoticsMapper baseMapper;
    private final IIeFileprocessService ieFileprocessService;
    private final HhywImpcontractsMapper hhywImpcontractsMapper;
    private final HhywCriditletterMapper hhywCriditletterMapper;
    private final HhywImpnoticmMapper hhywImpnoticmMapper;
    private final IIeFilesuploadService ieFilesuploadService;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final HhywImpnoticinfoMapper hhywImpnoticinfoMapper;
    private final HhywImpnotics1Mapper hhywImpnotics1Mapper;
    private final RedissonClient redissonClient;
    private final HhywImpcontractmMapper hhywImpcontractmMapper;
    private final HhywWarehousesMapper hhywWarehousesMapper;
    private static final Logger log = LoggerFactory.getLogger(HhywImpnoticsServiceImpl.class);
//    @Autowired
//    private CommFuncServiceImpl commFuncServicebean;


    /**
     * 查询进口信用证
     *
     * @param ImpNoticsId 主键
     * @return 进口信用证
     */
    @Override
    public HhywImpnoticsVo queryById(Long ImpNoticsId) {
//        return baseMapper.selectVoById(ImpNoticsId);
        if (ImpNoticsId == null) {
            throw new ServiceException("主键不能为空");
        }

        // 只带主键条件，交给 queryPageList 去回填三张子表
        HhywImpnoticsBo bo = new HhywImpnoticsBo();
        bo.setImpNoticsId(ImpNoticsId);
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        bo.getParams().put("tenantId", tenantId);

        PageQuery pq = new PageQuery();
        pq.setPageNum(1);
        pq.setPageSize(1); // 只要一条；如果你们框架用 -1 表示不分页，也可以用 -1

        TableDataInfo<HhywImpnoticsVo> page = queryPageList(bo, pq);
        List<HhywImpnoticsVo> rows = page.getRows();

        if (rows == null || rows.isEmpty()) {
            throw new ServiceException("进口信用证不存在：" + ImpNoticsId);
        }

        HhywImpnoticsVo vo = rows.get(0);
        if (vo.getTotalprice() != null) {
            vo.setTotalprice(vo.getTotalprice().setScale(2, RoundingMode.HALF_UP));
        }
        if (vo.getTotalpricea() != null) {
            vo.setTotalpricea(vo.getTotalpricea().setScale(2, RoundingMode.HALF_UP));
        }


        HhywCriditletter credit = vo.getCreditList();
        if (credit != null) {
            vo.setCreditList(credit); // 这步可以省略，除非你想手动设值
        }

        return vo;
    }

    /**
     * 分页查询进口信用证列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口信用证分页列表
     */
    @Override
    public TableDataInfo<HhywImpnoticsVo> queryPageList(HhywImpnoticsBo bo, PageQuery pageQuery) {
//        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
//        Page<HhywImpnoticsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
//        List<HhywImpnoticsVo> listre = result.getRecords();
//        //去除字符串属性的前后空格
//        CommTools.clearStrBlank(listre);
//        return TableDataInfo.build(result);
        // 1) 分页查主表（VO）
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
        String field = "";

        String whereOr = "";
        Page<HhywImpnoticsVo> result = baseMapper.selectVoPageEx(field, whereOr, pageQuery.build(), bo, lqw);
        List<HhywImpnoticsVo> pageVos = result.getRecords();

        if (CollUtil.isEmpty(pageVos)) {
            return TableDataInfo.build(result);
        }

        // 2) 本页主键集合
        List<Long> ids = pageVos.stream()
            .map(HhywImpnoticsVo::getImpNoticsId)
            .filter(Objects::nonNull)
            .toList();

        if (CollUtil.isNotEmpty(ids)) {
            // 3) 一次性查三张子表
            List<HhywCriditletter> credits = hhywCriditletterMapper.selectList(
                Wrappers.lambdaQuery(HhywCriditletter.class).in(HhywCriditletter::getImpnoticsid, ids)
            );
            List<HhywImpnoticm> details = hhywImpnoticmMapper.selectList(
                Wrappers.lambdaQuery(HhywImpnoticm.class).in(HhywImpnoticm::getImpnoticsid, ids)
            );
            List<HhywImpnoticinfo> infos = hhywImpnoticinfoMapper.selectList(
                Wrappers.lambdaQuery(HhywImpnoticinfo.class).in(HhywImpnoticinfo::getContinfoid, ids)
            );

            // 4) 分组映射（按外键）
            Map<Long, List<HhywCriditletter>> creditMap = credits.stream()
                .filter(c -> c != null && c.getImpnoticsid() != null)
                .collect(Collectors.groupingBy(HhywCriditletter::getImpnoticsid));
            //商品明细表
            Map<Long, List<HhywImpnoticm>> detailMap = details.stream()
                .filter(d -> d != null && d.getImpnoticsid() != null)
                .collect(Collectors.groupingBy(HhywImpnoticm::getImpnoticsid));
            //联系明细
            Map<Long, List<HhywImpnoticinfo>> infoMap = infos.stream()
                .filter(i -> i != null && i.getContinfoid() != null)
                .collect(Collectors.groupingBy(HhywImpnoticinfo::getContinfoid));
            //到单
            List<HhywImpnotics1> assistList = hhywImpnotics1Mapper.selectList(
                Wrappers.lambdaQuery(HhywImpnotics1.class)
                    .in(HhywImpnotics1::getImpnoticsid, ids)
            );

            Map<Long, HhywImpnotics1> assistMap = assistList.stream()
                .collect(Collectors.toMap(
                    HhywImpnotics1::getImpnoticsid,
                    Function.identity(),
                    (a, b) -> a // 保留一个即可
                ));


            // 5) 回填到本页 VO
            for (HhywImpnoticsVo vo : pageVos) {
                Long id = vo.getImpNoticsId();
                List<HhywCriditletter> creditList = creditMap.getOrDefault(id, Collections.emptyList());

                if (CollUtil.isNotEmpty(creditList)) {
                    vo.setCreditList(creditList.get(0));
                }
                vo.setDetailList(detailMap.getOrDefault(id, Collections.emptyList()));
                // 商品明细格式化
                for (HhywImpnoticm detailVo : vo.getDetailList()) {
                    detailVo.setOverage(formatDecimal(detailVo.getOverage()));
                    detailVo.setShortage(formatDecimal(detailVo.getShortage()));
                }

                vo.setInfoList(infoMap.getOrDefault(id, Collections.emptyList()));
                vo.setImpnotics1(assistMap.get(id));
            }
        }

        // 5.1) 批量提取 empid
        Set<Long> empIds = pageVos.stream()
            .map(HhywImpnoticsVo::getEmpid)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        if (CollUtil.isNotEmpty(empIds)) {
            List<HrEmployeex> empList = baseMapper.selectEmpnamesByEmpids(empIds);
            Map<Long, String> empMap = empList.stream()
                .collect(Collectors.toMap(
                    e -> e.getEmployeeid().longValue(),
                    HrEmployeex::getEmployeename
                ));

            for (HhywImpnoticsVo vo : pageVos) {
                vo.setEmpname(empMap.get(vo.getEmpid()));
            }
        }
        // 5.2) 批量提取合作方 employeeid，回显合作方名称/编码
        Set<Long> partnerEmpIds = pageVos.stream()
            .map(HhywImpnoticsVo::getEmployeeid)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        if (CollUtil.isNotEmpty(partnerEmpIds)) {
            List<HrEmployeex> partnerEmpList = baseMapper.selectEmpnamesByEmpids(partnerEmpIds);

            Map<Long, String> partnerNameMap = partnerEmpList.stream()
                .filter(e -> e != null && e.getEmployeeid() != null)
                .collect(Collectors.toMap(
                    e -> e.getEmployeeid().longValue(),
                    HrEmployeex::getEmployeename
                ));

            Map<Long, String> partnerNoMap = new HashMap<>();
            for (HrEmployeex emp : partnerEmpList) {
                if (emp.getEmployeeid() != null) {
                    partnerNoMap.put(emp.getEmployeeid().longValue(),
                        emp.getEmployeeno() != null ? emp.getEmployeeno() : "");
                }
            }

            for (HhywImpnoticsVo vo : pageVos) {
                vo.setEmployeename(partnerNameMap.get(vo.getEmployeeid()));
                vo.setEmployeeNo(partnerNoMap.get(vo.getEmployeeid()));
            }
        }

        // 6) 去除字符串属性前后空格（你原有逻辑）
        CommTools.clearStrBlank(pageVos);

        for (HhywImpnoticsVo vo : pageVos) {
            if (vo.getTotalprice() != null) {
                vo.setTotalprice(vo.getTotalprice().setScale(2, RoundingMode.HALF_UP));
            }
            if (vo.getTotalpricea() != null) {
                vo.setTotalpricea(vo.getTotalpricea().setScale(2, RoundingMode.HALF_UP));
            }
            if (vo.getPayamount() != null) {
                vo.setPayamount(vo.getPayamount().setScale(2, RoundingMode.HALF_UP));
            }
        }

        // 7) 返回原分页结果（records 已经是带子表的 VO）
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进口信用证列表
     *
     * @param bo 查询条件
     * @return 进口信用证列表
     */
    @Override
    public List<HhywImpnoticsVo> queryList(HhywImpnoticsBo bo) {
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);

        // 调用自定义的 selectVoListWithJoin 方法来执行带有 JOIN 的查询
        return baseMapper.selectVoListWithJoin(lqw);
    }

    private LambdaQueryWrapper<HhywImpnotics> buildQueryWrapper(HhywImpnoticsBo bo) {
        Map<String, Object> params = bo.getParams();
        LoginUser loginUser = LoginHelper.getLoginUser();
        String tenantId = loginUser.getTenantId();
        LambdaQueryWrapper<HhywImpnotics> lqw = Wrappers.<HhywImpnotics>lambdaQuery()
            .eq(StringUtils.isNotBlank(tenantId), HhywImpnotics::getTenantId, tenantId);

        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), HhywImpnotics::getAuditstatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));

        lqw.like(StringUtils.isNotBlank(bo.getCustno()), HhywImpnotics::getCustno, bo.getCustno());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywImpnotics::getConamejc, bo.getConamejc());

        lqw.eq(StringUtils.isNotBlank(bo.getCreditno()), HhywImpnotics::getCreditno, bo.getCreditno());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvport()), HhywImpnotics::getDlvport, bo.getDlvport());

        lqw.eq(StringUtils.isNotBlank(bo.getExpectdays()), HhywImpnotics::getExpectdays, bo.getExpectdays());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrycode()), HhywImpnotics::getCountrycode, bo.getCountrycode());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrynamec()), HhywImpnotics::getCountrynamec, bo.getCountrynamec());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrynamee()), HhywImpnotics::getCountrynamee, bo.getCountrynamee());
        lqw.eq(StringUtils.isNotBlank(bo.getShipvia()), HhywImpnotics::getShipvia, bo.getShipvia());
        lqw.eq(bo.getLastshipdate() != null, HhywImpnotics::getLastshipdate, bo.getLastshipdate());
        lqw.eq(StringUtils.isNotBlank(bo.getPartialshipment()), HhywImpnotics::getPartialshipment, bo.getPartialshipment());
        lqw.eq(StringUtils.isNotBlank(bo.getTranshipment()), HhywImpnotics::getTranshipment, bo.getTranshipment());
        lqw.eq(StringUtils.isNotBlank(bo.getPortshipping()), HhywImpnotics::getPortshipping, bo.getPortshipping());
        lqw.eq(StringUtils.isNotBlank(bo.getPortdesignation()), HhywImpnotics::getPortdesignation, bo.getPortdesignation());
        lqw.eq(StringUtils.isNotBlank(bo.getExptport()), HhywImpnotics::getExptport, bo.getExptport());
        lqw.eq(StringUtils.isNotBlank(bo.getTransshipport()), HhywImpnotics::getTransshipport, bo.getTransshipport());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywImpnotics::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate() != null, HhywImpnotics::getExchrate, bo.getExchrate());
        lqw.eq(bo.getTotalprice() != null, HhywImpnotics::getTotalprice, bo.getTotalprice());
        lqw.eq(bo.getTotalpricea() != null, HhywImpnotics::getTotalpricea, bo.getTotalpricea());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpnotics::getRemark, bo.getRemark());

        lqw.eq(bo.getImpNoticsId() != null, HhywImpnotics::getImpNoticsId, bo.getImpNoticsId());
        lqw.like(bo.getImpordersid() != null, HhywImpnotics::getImpordersid, bo.getImpordersid());
        lqw.eq(StringUtils.isNotBlank(bo.getControlb()), HhywImpnotics::getControlb, bo.getControlb());
        lqw.eq(bo.getAuditorid() != null, HhywImpnotics::getAuditorid, bo.getAuditorid());
        lqw.eq(bo.getAuditdate() != null, HhywImpnotics::getAuditdate, bo.getAuditdate());
        // lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywImpnotics::getObjectno, bo.getObjectno());
        lqw.eq(bo.getRmbexchrate() != null, HhywImpnotics::getRmbexchrate, bo.getRmbexchrate());
        lqw.eq(bo.getRkFlag() != null, HhywImpnotics::getRkFlag, bo.getRkFlag());
        lqw.eq(bo.getQuantity() != null, HhywImpnotics::getQuantity, bo.getQuantity());
        lqw.eq(bo.getFlag1() != null, HhywImpnotics::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywImpnotics::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, HhywImpnotics::getFlag3, bo.getFlag3());
        lqw.eq(bo.getSysdate() != null, HhywImpnotics::getSysdate, bo.getSysdate());


        lqw.like(StringUtils.isNotBlank(bo.getStatus()), HhywImpnotics::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getPayterm()), HhywImpnotics::getPayterm, bo.getPayterm());
        lqw.like(StringUtils.isNotBlank(bo.getDlvterm()), HhywImpnotics::getDlvterm, bo.getDlvterm());
        lqw.like(StringUtils.isNotBlank(bo.getImpNoticNo()), HhywImpnotics::getImpNoticNo, bo.getImpNoticNo());
        lqw.like(bo.getDeptid() != null, HhywImpnotics::getDeptid, bo.getDeptid());
        lqw.like(StringUtils.isNotBlank(bo.getEmployeename()), HhywImpnotics::getEmployeename, bo.getEmployeename());
        lqw.like(StringUtils.isNotBlank(bo.getConamee()), HhywImpnotics::getConamee, bo.getConamee());
        lqw.like(StringUtils.isNotBlank(bo.getReltvcontractno()), HhywImpnotics::getReltvcontractno, bo.getReltvcontractno());
        lqw.like(bo.getPayflag() != null, HhywImpnotics::getPayflag, bo.getPayflag());
        lqw.like(StringUtils.isNotBlank(bo.getConform()), HhywImpnotics::getConform, bo.getConform());
//        Object auditstatusObj = params.get("auditstatus");
//        if (auditstatusObj instanceof Collection<?> coll && CollUtil.isNotEmpty(coll)) {
//            // 多选下拉，数组
//            lqw.in(HhywImpnotics::getAuditstatus, coll);
//        } else if (auditstatusObj instanceof String str && StrUtil.isNotBlank(str)) {
//            // 单选，字符串
//            lqw.eq(HhywImpnotics::getAuditstatus, str);
//        }
        Object auditstatusObj = params.get("auditstatus");

        if (auditstatusObj instanceof Collection<?> coll && CollUtil.isNotEmpty(coll)) {
            // 前端传数组：["Y","N"]
            lqw.in(HhywImpnotics::getAuditstatus, coll);

        } else if (auditstatusObj instanceof String str && StrUtil.isNotBlank(str)) {
            if (str.contains(",")) {
                // 前端传逗号分隔字符串："Y,N"
                List<String> list = Arrays.stream(str.split(","))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .toList();
                lqw.in(HhywImpnotics::getAuditstatus, list);
            } else {
                // 前端传单个值："Y"
                lqw.eq(HhywImpnotics::getAuditstatus, str.trim());
            }
        }


        bo.setEmployeeid(Convert.toLong(params.get("employeeid")));
        lqw.like(bo.getSaleperson() != null, HhywImpnotics::getSaleperson, bo.getSaleperson());
        lqw.like(bo.getEmpid() != null, HhywImpnotics::getEmpid, bo.getEmpid());
        lqw.like(StringUtils.isNotBlank(bo.getOrderno()), HhywImpnotics::getOrderno, bo.getOrderno());
        lqw.eq(bo.getEmployeeid() != null, HhywImpnotics::getEmployeeid, bo.getEmployeeid());
        lqw.like(StringUtils.isNotBlank(bo.getRetchar1()), HhywImpnotics::getRetchar1, bo.getRetchar1());
        lqw.like(StringUtils.isNotBlank(bo.getCustdecno()), HhywImpnotics::getCustdecno, bo.getCustdecno());

        //日期

        // lqw.eq(bo.getInputdate() != null, HhywImpnotics::getInputdate, bo.getInputdate());
        applyBetweenStr(lqw, params, "begininputdate", "endinputdate", HhywImpnotics::getInputdate);
        applyBetweenStr(lqw, params, "beginPaydate", "endPaydate", HhywImpnotics::getPaydate);
        applyBetweenStr(lqw, params, "begstopdate", "endstopdate", HhywImpnotics::getStopdate);

        // 设置信用证开证日期区间
        bo.setBeginCriditDate(Convert.toStr(params.get("begincriditdate")));
        bo.setEndCriditDate(Convert.toStr(params.get("endcriditdate")));
        bo.setBeginExpireddate(Convert.toStr(params.get("beginexpireddate")));
        bo.setEndExpireddate(Convert.toStr(params.get("endexpireddate")));
        bo.setBeginAmount(Convert.toStr(params.get("beginamount")));
        bo.setEndAmount(Convert.toStr(params.get("endamount")));


        Object onlyApproved = bo.getParams().get("onlyApproved");
        if (onlyApproved instanceof Boolean bool && bool) {
            lqw.eq(HhywImpnotics::getAuditstatus, "Y");
        }

        Object objectno = params.get("objectno");
        if (StrUtil.isNotBlank(Convert.toStr(objectno))) {
            lqw.ne(HhywImpnotics::getObjectno, Convert.toStr(objectno));
        }
        return lqw;
    }
    /**
     * 新增进口信用证
     *
     * @param
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywImpnoticsVo insertByBo(JSONObject param) {

        HhywImpnotics main = BeanUtil.toBean(param, HhywImpnotics.class);
        if (main == null) throw new ServiceException("主表数据不能为空");

        if (StrUtil.isBlank(main.getAuditstatus())) {
            main.setAuditstatus("D");
        }
        if (StrUtil.isBlank(main.getCustno())) {
            throw new ServiceException("供货商编号不能为空");
        }
        if (StrUtil.isBlank(main.getConamee())) {
            throw new ServiceException("供货商名称不能为空");
        }
        if (StrUtil.isBlank(main.getShipvia())) {
            throw new ServiceException("运输方式不能为空");
        }

        // 设置主表模块标识
        main.setObjectno("LC04");    // 业务标识：信用证
        main.setControlb("I");       // 模块标识：信用证模块
        // 申请号
        if (StrUtil.isBlank(main.getImpNoticNo())) {
            // 没传——自动生成
            main.setImpNoticNo(generateImpNoticNo());
        } else {
            // 传了——做唯一校验
            long cnt = this.count(Wrappers.lambdaQuery(HhywImpnotics.class)
                .eq(HhywImpnotics::getImpNoticNo, main.getImpNoticNo()));
            if (cnt > 0) {
                throw new ServiceException("申请号已存在，不能重复插入：" + main.getImpNoticNo());
            }
        }

        // 2. 根据 orderno 补充主表字段
        if (StrUtil.isNotBlank(main.getOrderno())) {
            HhywImpcontracts contract = hhywImpcontractsMapper.selectOne(
                Wrappers.lambdaQuery(HhywImpcontracts.class)
                    .eq(HhywImpcontracts::getOrderno, main.getOrderno())
                    .eq(HhywImpcontracts::getAuditstatus, "Y") // 审批通过
//                    .eq(HhywImpcontracts::getKzFlag, 0)         // 未开证
                    .and(q -> q.like(HhywImpcontracts::getPayterm, "LC")
                        .or().like(HhywImpcontracts::getPayterm, "L/C"))
                    .last("LIMIT 1"));

            if (contract == null) {
                throw new ServiceException("进口订单不符合开证条件，请检查付款方式和状态：" + main.getOrderno());
            }

            // 自动补全字段（可根据需求增减）
            main.setEmployeeid(contract.getEmployeeid());
            main.setCustno(contract.getCustno());
            main.setConamee(contract.getConamee());
            main.setConamejc(contract.getConamejc());
            main.setCountrycode(contract.getCountrycode());
            main.setCurrencycode(contract.getCurrencycode());
            main.setDlvterm(contract.getDlvterm());
            main.setDlvport(contract.getDlvport());
            main.setPayterm(contract.getPayterm());
            main.setExpectdays(contract.getExpectdays());
            main.setDeptid(contract.getDeptid());
            main.setSaleperson(contract.getSaleperson());
            main.setImpordersid(contract.getImpordersid());
            main.setExchrate(Convert.toBigDecimal(param.getStr("exchrate")));
            main.setRmbexchrate(Convert.toBigDecimal(param.getStr("rmbexchrate")));




        }


        // 3. 插入主表
        this.save(main);

        //信用证新增时候回填合同主表kz_flag
        if (main.getImpordersid() != null) {
            hhywImpcontractsMapper.update(
                null,
                Wrappers.<HhywImpcontracts>lambdaUpdate()
                    .set(HhywImpcontracts::getKzFlag, 1)
                    .eq(HhywImpcontracts::getImpordersid, main.getImpordersid())
            );
        }
        // 🔥 补充：回填合同子表 kz_flag = 1
        hhywImpcontractmMapper.update(
            null,
            Wrappers.<HhywImpcontractm>lambdaUpdate()
                .set(HhywImpcontractm::getKzFlag, 1)
                .eq(HhywImpcontractm::getImpordersid, main.getImpordersid())
        );

        JSONObject creditJson = param.getJSONObject("creditList");
        if (creditJson != null && !creditJson.isEmpty()) {
            HhywCriditletter credit = creditJson.toBean(HhywCriditletter.class);


            if (credit.getAmount() == null) {
                throw new ServiceException("信用证金额不能为空");
            }
            if (StrUtil.isBlank(credit.getAppbank())) {
                throw new ServiceException("开证银行不能为空");
            }

            // 设置外键
            credit.setImpnoticsid(main.getImpNoticsId());

            // 默认状态
            if (StrUtil.isBlank(credit.getStatus())) {
                credit.setStatus("U");
            }

            hhywCriditletterMapper.insert(credit);
        }

//4. 插入子表
        JSONObject detailObj = param.getJSONObject("detailList");
        if (detailObj == null
            || CollUtil.isEmpty(detailObj.getJSONArray("insertRecords"))) {
            throw new ServiceException("保存失败：商品明细不能为空");
        }// 正确解析成对象
        JSONArray insertArr = detailObj.getJSONArray("insertRecords"); // 拿到插入的数组
        if (CollUtil.isNotEmpty(insertArr)) {
            List<HhywImpnoticm> list = insertArr.toList(HhywImpnoticm.class);
            for (HhywImpnoticm it : list) {
                it.setImpnoticsid(main.getImpNoticsId());
//                    fillUsdFields(it, main.getExchrate(), main.getCurrencycode());
                hhywImpnoticmMapper.insert(it);
            }
        }


        // 👉 回填主表的商品总数量
        BigDecimal totalQty = hhywImpnoticmMapper.selectList(
                Wrappers.lambdaQuery(HhywImpnoticm.class)
                    .eq(HhywImpnoticm::getImpnoticsid, main.getImpNoticsId())
            ).stream()
            .map(HhywImpnoticm::getQuantity)
            .filter(Objects::nonNull)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        main.setQuantity(totalQty);
        this.updateById(main);



        JSONObject infoJson = param.getJSONObject("infoList");
        if (infoJson != null) {
            JSONObject companyJson = infoJson.getJSONObject("B"); // 公司信息
            JSONObject supplierJson = infoJson.getJSONObject("C"); // 供应商信息

            if (companyJson != null) {
                HhywImpnoticinfo company = companyJson.toBean(HhywImpnoticinfo.class);
                company.setControla("B"); // B：公司
                company.setContinfoid(main.getImpNoticsId());
                hhywImpnoticinfoMapper.insert(company);
            }

            if (supplierJson != null) {
                HhywImpnoticinfo supplier = supplierJson.toBean(HhywImpnoticinfo.class);
                supplier.setControla("C"); // C：客户/供应商
                supplier.setContinfoid(main.getImpNoticsId());
                hhywImpnoticinfoMapper.insert(supplier);
            }
        }
        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(main.getImpNoticsId());
                obj.setObjno(main.getImpNoticNo());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        // 7) 返回主表 VO，并回填制单人姓名（仅回显，不入库）
        HhywImpnoticsVo vo = MapstructUtils.convert(main, HhywImpnoticsVo.class);

// 用 empid -> empname 回填显示名
        if (main.getEmpid() != null) {
            List<HrEmployeex> emps = baseMapper.selectEmpnamesByEmpids(
                java.util.Collections.singleton(main.getEmpid())
            );
            if (CollUtil.isNotEmpty(emps)) {
                vo.setEmpname(emps.get(0).getEmployeename());
                vo.setEmployeeNo(emps.get(0).getEmployeeno());
            } else {
                // 兜底：拿登录昵称回显，不落库
                vo.setEmpname(LoginHelper.getLoginUser().getNickname());
            }
        }
        // 7. 返回主表 VO
        return vo;

        // 7. 返回主表 VO
        //  return MapstructUtils.convert(main, HhywImpnoticsVo.class);


    }

    /**
     * 修改进口信用证
     *
     * @param
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywImpnoticsVo updateByBo(JSONObject param) {
        // 1. 主表
        HhywImpnotics main = BeanUtil.toBean(param, HhywImpnotics.class);

        if (main == null || main.getImpNoticsId() == null) {
            throw new ServiceException("主表数据不能为空，且必须包含主键 ID");
        }

        main.setEmpid(LoginHelper.getLoginUser().getEmployeeid());
        main.setControlb("LC04");

        if (StrUtil.isBlank(main.getImpNoticNo())) {
            throw new ServiceException("申请号不能为空");
        }
        if (StrUtil.isBlank(main.getCustno())) {
            throw new ServiceException("供货商编号不能为空");
        }
        if (StrUtil.isBlank(main.getConamee())) {
            throw new ServiceException("供货商名称不能为空");
        }
        if (StrUtil.isBlank(main.getShipvia())) {
            throw new ServiceException("运输方式不能为空");
        }

        // 校验申请号是否重复
        LambdaQueryWrapper<HhywImpnotics> wrapper = Wrappers.lambdaQuery(HhywImpnotics.class)
            .eq(HhywImpnotics::getImpNoticNo, main.getImpNoticNo())
            .ne(HhywImpnotics::getImpNoticsId, main.getImpNoticsId()); // 排除自己

        long count = this.count(wrapper);
        if (count > 0) {
            throw new ServiceException("申请号已存在，不能修改为重复编号：" + main.getImpNoticNo());
        }

        // 更新主表
        this.updateById(main);

        // 2. 更新信用证表（creditList）
//        JSONObject creditJson = param.getJSONObject("creditList");
//        if (creditJson != null && !creditJson.isEmpty()) {
//            HhywCriditletter credit = creditJson.toBean(HhywCriditletter.class);
//            if (credit.getAmount() == null) {
//                throw new ServiceException("信用证金额不能为空");
//            }
//            if (StrUtil.isBlank(credit.getAppbank())) {
//                throw new ServiceException("开证银行不能为空");
//            }
//            hhywCriditletterMapper.updateById(credit);
//        }
        // 2. 更新信用证表（creditList）

        JSONObject creditJson = param.getJSONObject("creditList");
        if (creditJson != null && !creditJson.isEmpty()) {
            HhywCriditletter credit = creditJson.toBean(HhywCriditletter.class);

            // 1. 校验字段（和你原来一样）
            if (credit.getAmount() == null) {
                throw new ServiceException("信用证金额不能为空");
            }
            if (StrUtil.isBlank(credit.getAppbank())) {
                throw new ServiceException("开证银行不能为空");
            }

            // 2. 设置外键
            credit.setImpnoticsid(main.getImpNoticsId());

            // 3. 默认状态设置（新增逻辑中也应加上）
            if (StrUtil.isBlank(credit.getStatus())) {
                credit.setStatus("U");
            }

            // 4. 判断主键是否存在，并在库中有记录
            if (credit.getPkid() != null && hhywCriditletterMapper.selectById(credit.getPkid()) != null) {

                hhywCriditletterMapper.updateById(credit);
            } else {

                hhywCriditletterMapper.insert(credit);
            }
        }

// ========== 4. 商品明细（detailList）处理 ==========
        JSONObject detailObj = param.getJSONObject("detailList");
//        if (detailObj == null
//            || CollUtil.isEmpty(detailObj.getJSONArray("insertRecords"))) {
//            throw new ServiceException("保存失败：商品明细不能为空");
//        }// 正确解析成对象

        // 4.1 插入记录
        JSONArray insertArr = detailObj.getJSONArray("insertRecords");
        if (CollUtil.isNotEmpty(insertArr)) {
            List<HhywImpnoticm> insertList = insertArr.toList(HhywImpnoticm.class);
            for (HhywImpnoticm it : insertList) {
                it.setImpnoticsid(main.getImpNoticsId());

//                    fillUsdFields(it, main.getExchrate(), main.getCurrencycode());
                hhywImpnoticmMapper.insert(it);
            }
        }


        // 4.2 修改记录
        JSONArray updateArr = detailObj.getJSONArray("updateRecords");
        if (CollUtil.isNotEmpty(updateArr)) {
            List<HhywImpnoticm> updateList = updateArr.toList(HhywImpnoticm.class);
            for (HhywImpnoticm it : updateList) {
                it.setImpnoticsid(main.getImpNoticsId()); // 保险起见重新设置一次外键
//                    fillUsdFields(it, main.getExchrate(), main.getCurrencycode());
                hhywImpnoticmMapper.updateById(it);
            }
        }

        // 4.3 删除记录
        JSONArray removeArr = detailObj.getJSONArray("removeRecords");
        if (CollUtil.isNotEmpty(removeArr)) {
            List<Long> delIds = new ArrayList<>();
            for (int i = 0; i < removeArr.size(); i++) {
                JSONObject obj = removeArr.getJSONObject(i);
                Long pkid = obj.getLong("pkid");
                if (pkid != null) {
                    delIds.add(pkid);
                }
            }
            if (CollUtil.isNotEmpty(delIds)) {
                hhywImpnoticmMapper.deleteBatchIds(delIds);
            }
        }

        // 获取所有商品明细计算
        BigDecimal totalQty = hhywImpnoticmMapper.selectList(
                Wrappers.lambdaQuery(HhywImpnoticm.class)
                    .eq(HhywImpnoticm::getImpnoticsid, main.getImpNoticsId())
            ).stream()
            .map(HhywImpnoticm::getQuantity)
            .filter(Objects::nonNull)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        main.setQuantity(totalQty);
        this.updateById(main);


        // 3. 更新联系人信息（infoList）
        JSONArray infoArr = param.getJSONArray("infoList");
        if (CollUtil.isNotEmpty(infoArr)) {
            JSONObject infoJson = new JSONObject();
            for (int i = 0; i < infoArr.size(); i++) {
                JSONObject item = infoArr.getJSONObject(i);
                String controla = item.getStr("controla");
                if (StrUtil.isNotBlank(controla)) {
                    infoJson.set(controla, item);
                }
            }
            param.set("infoList", infoJson);
        }

        JSONObject infoJson = param.getJSONObject("infoList");
        if (infoJson != null) {
            JSONObject companyJson = infoJson.getJSONObject("B");
            JSONObject supplierJson = infoJson.getJSONObject("C");

            if (companyJson != null && companyJson.get("pkid") != null) {
                HhywImpnoticinfo company = companyJson.toBean(HhywImpnoticinfo.class);
                company.setControla("B");
                company.setImpnoticsid(main.getImpNoticsId());
                hhywImpnoticinfoMapper.updateById(company);
            }

            if (supplierJson != null && supplierJson.get("pkid") != null) {
                HhywImpnoticinfo supplier = supplierJson.toBean(HhywImpnoticinfo.class);
                supplier.setControla("C");
                supplier.setImpnoticsid(main.getImpNoticsId());
                hhywImpnoticinfoMapper.updateById(supplier);
            }
        }



        // 4. 附件更新（IeFilesupload）
        JSONObject fileJson = param.getJSONObject("IeFilesupload");

        // 插入附件
        if (fileJson != null && fileJson.containsKey("insertRecords")) {
            JSONArray arr = fileJson.getJSONArray("insertRecords");
            List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(arr, IeFilesuploadBo.class);
            if (CollUtil.isNotEmpty(ieFilesuploads)) {
                CollUtil.map(ieFilesuploads, obj -> {
                    obj.setDocentry(main.getImpNoticsId());
                    obj.setObjno(main.getImpNoticNo());
                    obj.setObjectno("LC04");
                    return obj;
                }, false);
                ieFilesuploadService.addall(ieFilesuploads);
            }
        }

        // 删除附件
        if (fileJson != null && fileJson.containsKey("removeRecords")) {
            JSONArray delArr = fileJson.getJSONArray("removeRecords");
            List<IeFilesuploadBo> deleteList = BeanUtil.copyToList(delArr, IeFilesuploadBo.class);
            if (CollUtil.isNotEmpty(deleteList)) {
                ieFilesuploadService.delall(deleteList);
            }
        }

        // 5. 返回主表 VO
        return this.queryById(main.getImpNoticsId());
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpnotics entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进口信用证信息
     *
     *   待删除的主键集合
     *  是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public void deleteWithValidByIds(List<Long> impNoticsIds ) {
//        if(isValid){
//            //TODO 做一些业务上的校验,判断是否需要校验
//        }
//        return baseMapper.deleteByIds(ids) > 0;
        // 0. 删除主表（hhyw_Impnotics）
        if (CollUtil.isEmpty(impNoticsIds)) return;

        // 1. 删除联系人
        hhywImpnoticinfoMapper.delete(
            Wrappers.lambdaQuery(HhywImpnoticinfo.class)
                .in(HhywImpnoticinfo::getContinfoid, impNoticsIds)
        );

        // 2. 删除商品明细
        hhywImpnoticmMapper.delete(
            Wrappers.lambdaQuery(HhywImpnoticm.class)
                .in(HhywImpnoticm::getImpnoticsid, impNoticsIds)
        );

        // 3. 删除信用证
        hhywCriditletterMapper.delete(
            Wrappers.lambdaQuery(HhywCriditletter.class)
                .in(HhywCriditletter::getImpnoticsid, impNoticsIds)
        );
// 3.1 删除信用证后，判断是否需要回写合同 kz_flag = 0（仅限LC04模块）
        List<HhywImpnotics> willDeleteList = this.listByIds(impNoticsIds).stream()
            .filter(item -> "LC04".equalsIgnoreCase(item.getObjectno())) // 只处理 LC04
            .collect(Collectors.toList());

        List<Long> impordersIds = willDeleteList.stream()
            .map(HhywImpnotics::getImpordersid)
            .filter(Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());

        if (CollUtil.isNotEmpty(impordersIds)) {
            for (Long impordersid : impordersIds) {
                // 判断该合同下是否还存在其他“LC04”且“kz_flag=1”的到单
                Long remain = baseMapper.selectCount(
                    Wrappers.lambdaQuery(HhywImpnotics.class)
                        .eq(HhywImpnotics::getImpordersid, impordersid)
                        .eq(HhywImpnotics::getObjectno, "LC04")
                        .notIn(HhywImpnotics::getImpNoticsId, impNoticsIds) // 排除当前删除的

                );

                if (remain == 0) {
                    hhywImpcontractsMapper.update(
                        null,
                        Wrappers.<HhywImpcontracts>lambdaUpdate()
                            .set(HhywImpcontracts::getKzFlag, 0)
                            .eq(HhywImpcontracts::getImpordersid, impordersid)
                    );
                }
                // 同时回写合同子表（商品明细） kz_flag = 0
                hhywImpcontractmMapper.update(
                    null,
                    Wrappers.<HhywImpcontractm>lambdaUpdate()
                        .set(HhywImpcontractm::getKzFlag, 0)
                        .eq(HhywImpcontractm::getImpordersid, impordersid)
                );
            }
        }






        // 4. 最后删除主表
        this.removeByIds(impNoticsIds);
    }


    /**
     * 进口信用证 - 回填
     * @param param
     * @return
     */
    @Override
    public HhywImpnoticsVo backfill1(JSONObject param) {
        Long impNoticsId = param.getLong("impNoticsId");
        if (impNoticsId == null) {
            impNoticsId = param.getLong("ImpNoticsId");
        }
        if (impNoticsId == null) {
            impNoticsId = param.getLong("impnoticsid");
        }
        if (impNoticsId == null) {
            throw new ServiceException("回填失败：主键 impNoticsId 不能为空");
        }

        // 校验主表存在
        HhywImpnotics main = this.getById(impNoticsId);
        if (main == null) {
            throw new ServiceException("未找到对应的进口信用证");
        }

        // 如果 conform 已经是完成标识，禁止修改
        if ("P".equals(main.getConform())) {
            throw new ServiceException("该信用证已确认，不能再次修改");
        }

        // 获取信用证资料 JSON
        JSONObject creditJson = param.getJSONObject("creditList");
        if (creditJson == null || creditJson.isEmpty()) {
            throw new ServiceException("请填写信用证资料");
        }

        HhywCriditletter credit = creditJson.toBean(HhywCriditletter.class);

        // 设置外键
        credit.setImpnoticsid(impNoticsId);


        // conform 状态判定
        String conform = param.getStr("conform");
        if (StrUtil.isNotBlank(conform)) {
            main.setConform(conform);

            // conform = P 开出 → 回填信用证开证日期
            if ("P".equals(conform)) {
                if (credit.getCriditdate() == null) {
                    credit.setCriditdate(DateUtil.date());
                }
            }
        }

        if (credit.getPkid() == null) {
            throw new ServiceException("修改信用证资料时必须传入主键 pkid");
        }

        hhywCriditletterMapper.updateById(credit);
        this.updateById(main);

        // 查询最新资料
        List<HhywCriditletter> creditList = hhywCriditletterMapper.selectList(
            Wrappers.lambdaQuery(HhywCriditletter.class)
                .eq(HhywCriditletter::getImpnoticsid, impNoticsId)
        );

        HhywImpnoticsVo vo = new HhywImpnoticsVo();
        vo.setImpNoticsId(impNoticsId);
        vo.setCreditList(creditList.isEmpty() ? null : creditList.get(0));

        return vo;
    }

    /**
     * 进口信用证 - 回填修改
     * @param param
     * @return
     */
    @Override
    public HhywImpnoticsVo backfillUpdate1(JSONObject param) {
        // 1. 获取主键
        Long impNoticsId = param.getLong("impNoticsId");
        if (impNoticsId == null) {
            throw new ServiceException("回填失败：主键 impNoticsId 不能为空");
        }

        // 2. 校验主表是否存在
        HhywImpnotics main = this.getById(impNoticsId);
        if (main == null) {
            throw new ServiceException("未找到对应的进口信用证：" + impNoticsId);
        }

        // 3. 接收信用证资料 JSON
        JSONObject creditJson = param.getJSONObject("creditList");
        if (creditJson == null || creditJson.isEmpty()) {
            throw new ServiceException("请填写信用证资料");
        }

        // 4. 反序列化
        HhywCriditletter credit = creditJson.toBean(HhywCriditletter.class);

        // 5. 字段校验
//        if (credit.getAmount() == null) {
//            throw new ServiceException("信用证金额不能为空");
//        }
//        if (StrUtil.isBlank(credit.getAppbank())) {
//            throw new ServiceException("开证银行不能为空");
//        }

        // 6. 设置必要字段
        credit.setImpnoticsid(impNoticsId); // 外键
        if (credit.getIssuedate() == null) {
            credit.setIssuedate(DateUtil.date()); // 默认开证日期
        }

        // 8. 查询回填后的信用证资料
        List<HhywCriditletter> creditList = hhywCriditletterMapper.selectList(
            Wrappers.lambdaQuery(HhywCriditletter.class)
                .eq(HhywCriditletter::getImpnoticsid, impNoticsId)
        );

        // 9. 返回 VO
        HhywImpnoticsVo vo = new HhywImpnoticsVo();
        vo.setImpNoticsId(impNoticsId);
        vo.setCreditList(CollUtil.isNotEmpty(creditList) ? creditList.get(0) : null);

        return vo;
    }


    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywImpnoticsBos
     * @return
     */
    @Override
    public boolean insertBatch(List<HhywImpnoticsBo> HhywImpnoticsBos) {
        List<HhywImpnotics> HhywImpnoticss = BeanUtil.copyToList(HhywImpnoticsBos, HhywImpnotics.class);
        return baseMapper.saveBatchCom(HhywImpnoticss);
    }

//    /**
//     * 信用证  和 进口到单  提交审批
//     * @param spf
//     * @param userId
//     * @return
//     */
//    @Override
//    public boolean auditapply(spFileaudit spf, Long userId) {
//        spf.setApplytype(1);
//        spf.setAuditclass(1);
//
//        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
//        HashMap<String, Object> adg = hashMaps.get(0);
//        Integer flag = Convert.toInt(adg.get("flag"));
//        if (flag <= 0) {
//            throw new ServiceException(Convert.toStr(adg.get("memo")));
//        }
//
//        String auditstatus = "";
//        if (flag == 1 || flag == 2) {
//            auditstatus = "Y2"; // 同意无需审批
//
//            LambdaUpdateWrapper<HhywImpnotics> upw = Wrappers.lambdaUpdate(HhywImpnotics.class)
//                .eq(HhywImpnotics::getImpNoticNo, spf.getObjno())
//                .eq(HhywImpnotics::getImpNoticsId, spf.getObjid())
//                .set(HhywImpnotics::getAuditstatus, auditstatus);
//            return Db.update(upw);
//        } else if (flag == 3 || flag == 4 || flag == 5) {
//            auditstatus = "S"; // 审批中
//
//            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
//            if (ObjectUtil.isEmpty(auditgroupno)) {
//                throw new ServiceException("审批组为空");
//            }
//
//            spf.setAuditgroupno(auditgroupno);
//            ieFileprocessService.apply(spf, userId);
//
//            LambdaUpdateWrapper<HhywImpnotics> upw = Wrappers.lambdaUpdate(HhywImpnotics.class)
//                .eq(HhywImpnotics::getImpNoticNo, spf.getObjno())
//                .eq(HhywImpnotics::getImpNoticsId, spf.getObjid())
//                .set(HhywImpnotics::getAuditstatus, auditstatus);
//            return Db.update(upw);
//        }
//
//        return false;
//    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        HhywImpnoticsVo impnoticsVo = baseMapper.selectVoOne(
            new LambdaQueryWrapper<HhywImpnotics>()
                .eq(HhywImpnotics::getImpNoticNo, spf.getObjno())
        );


        return true;
    }


    private String generateImpNoticNo() {
        Object codeObj = commFuncServiceImpl.getNextObjno("LC04", "");
        String no = java.util.Objects.toString(codeObj, null);
        if (StrUtil.isBlank(no)) {
            throw new ServiceException("生成申请号失败");
        }
        return no;
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywImpnoticsVo insertByBo1(JSONObject param) {
        String orderno = param.getStr("orderno");
        // 1. 提取字符串并转 Integer
        String ddFlagStr = param.getStr("ddFlag");
        Integer ddFlag = null;
        if (StrUtil.isNotBlank(ddFlagStr)) {
            ddFlagStr = ddFlagStr.trim().toUpperCase();
            switch (ddFlagStr) {
                case "Y" -> ddFlag = 1;
                case "N" -> ddFlag = 0;
                case "1", "0" -> ddFlag = Integer.parseInt(ddFlagStr);
                default -> throw new ServiceException("字段 ddFlag 非法，必须是 'Y'、'N'、'1' 或 '0'");
            }
        }

        // 2. 直接转为实体类（避免 param → JSON → 再解析的问题）
        HhywImpnotics main = BeanUtil.toBean(param, HhywImpnotics.class);

        if (StrUtil.isBlank(orderno)) {
            throw new ServiceException("缺少关键字段：orderno");
        }
        String lockKey = "impnotics:insert:" + orderno;
        RLock lock = redissonClient.getLock(lockKey);
        try {
            if (!lock.tryLock(10, 20, TimeUnit.SECONDS)) {
                throw new ServiceException("系统繁忙，请稍后重试");
            }


            // 3. 再手动覆盖 ddFlag 字段，确保无异常
            main.setDdFlag(String.valueOf(ddFlag));

            // ========== 1.1 字段非空校验 ==========
            if (StrUtil.isBlank(main.getOrderno())) {
                throw new ServiceException("进口订单号不能为空");
            }
            if (main.getIssuedate() == null) {
                throw new ServiceException("到单日期不能为空");
            }
            if (main.getDdFlag() == null) {
                throw new ServiceException("全部到单不能为空");
            }
            if (main.getPayamount() == null) {
                throw new ServiceException("付汇金额不能为空");
            }
            if (main.getPaydate() == null) {
                throw new ServiceException("付汇日期不能为空");
            }
            if (StrUtil.isBlank(main.getRetchar1())) {
                throw new ServiceException("提单号不能为空");
            }
            // ========== 2. 校验 + 自动生成发票号 ==========
            String orderNo = main.getOrderno();
            String impNoticNo = main.getImpNoticNo();

// 已有的所有编号
            Set<String> existingNos = this.lambdaQuery()
                .likeRight(HhywImpnotics::getImpNoticNo, orderNo)
                .list()
                .stream()
                .map(HhywImpnotics::getImpNoticNo)
                .collect(Collectors.toSet());

            if (StrUtil.equals(impNoticNo, orderNo)) {
                // 默认情况：和订单号一致，需要后端保证唯一
                int suffix = 2;
                while (existingNos.contains(impNoticNo)) {
                    impNoticNo = orderNo + "-" + suffix++;
                }
            } else {
                long count = this.lambdaQuery()
                    .eq(HhywImpnotics::getImpNoticNo, impNoticNo)
                    .count();
                if (count > 0) {
                    throw new ServiceException("进口发票号已存在：" + impNoticNo);
                }
            }

            main.setImpNoticNo(impNoticNo);
            // ========== 3. 设置默认业务字段 ==========
            main.setObjectno("SM17");    // 业务标识：进口到单
            main.setControlb("N");       // 模块标识：到单模块
            main.setAuditstatus("D"); // 草稿
            main.setStatus("C");      // 新建
            main.setOrdertypeno("21"); // 默认贸易方式
            main.setImpordersid(Convert.toLong(param.get("impordersid")));
            main.setInputdate(DateUtil.date()); // 制单时间
            main.setSysdate(DateUtil.date());   // 系统生成时间
            main.setStatus(param.getStr("status"));
            main.setEmpid(LoginHelper.getLoginUser().getEmployeeid()); // 当前登录人
            main.setRkFlag(Long.valueOf("0"));
            main.setTotalpricea(param.getBigDecimal("totalpricea"));


            // ========== 4. 插入主表 ==========
            this.save(main);

            // ========== 5. 附件插入（IeFilesupload）==========
            JSONObject fileJson = param.getJSONObject("IeFilesupload");
            if (fileJson != null && fileJson.containsKey("insertRecords")) {
                List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(
                    fileJson.getJSONArray("insertRecords"), IeFilesuploadBo.class
                );
                if (CollUtil.isNotEmpty(ieFilesuploads)) {
                    CollUtil.map(ieFilesuploads, obj -> {
                        obj.setDocentry(main.getImpNoticsId());
                        obj.setObjno(main.getImpNoticNo());
                        return obj;
                    }, false);
                    ieFilesuploadService.addall(ieFilesuploads);
                }
            }

            // ========== 6. 插入子表一：到单辅助表 impnotics1 ==========
            JSONObject assistJson = param.getJSONObject("impnotics1");
            if (assistJson != null) {
                HhywImpnotics1 assist = assistJson.toBean(HhywImpnotics1.class);
                assist.setImpnoticsid(main.getImpNoticsId());
                hhywImpnotics1Mapper.insert(assist);
            }


            JSONObject detailJson = param.getJSONObject("detailList");

            if (detailJson == null
                || CollUtil.isEmpty(detailJson.getJSONArray("insertRecords"))) {
                throw new ServiceException("保存失败：商品明细不能为空");
            }
            Long impordersid = main.getImpordersid();
            if (impordersid == null) {
                throw new ServiceException("主表字段 impordersid 为空，无法写入子表");
            }
            // ========== 新增 ==========
            JSONArray insertArr = detailJson.getJSONArray("insertRecords");
            if (CollUtil.isNotEmpty(insertArr)) {
                List<HhywImpnoticm> insertList = insertArr.stream()
                    .map(obj -> JSONUtil.toBean((JSONObject) obj, HhywImpnoticm.class))
                    .collect(Collectors.toList());

                for (HhywImpnoticm item : insertList) {
                    item.setImpnoticsid(main.getImpNoticsId());
                    item.setObjectno("SM17");
                    item.setImpordersid(main.getImpordersid());
                    item.setSysdate(DateUtil.date());


                    // ====== 1. 查合同商品 ======
                    HhywImpcontractm contractm = hhywImpcontractmMapper.selectById(item.getOrdermid());
                    if (contractm == null) {
                        throw new ServiceException("合同商品明细不存在，orderno=" + main.getOrderno()
                            + ", pdtid=" + item.getPdtid());
                    }

                    // ====== 2. 溢装校验（只是校验，不参与 krkSl 计算）======
                    validateOverageLimit(item);

                    // 仅用于校验，不持久化
                    BigDecimal krkSl = computeKrkSlByContractInQtyOnly(
                        item.getOrdermid(),
                        item.getPdtid(),
                        String.valueOf(item.getImpnoticmid()) // 新增时通常为 null
                    );

// 校验本次录入数量
                    BigDecimal currentQty = item.getQuantity();
                    if (currentQty == null || currentQty.compareTo(BigDecimal.ZERO) <= 0) {
                        throw new ServiceException(StrUtil.format(
                            "商品 [{}] 数量不能为空或小于等于 0", item.getPdtnamec()));
                    }

                    // ====== 计算合同数量和溢装率 ======
                    BigDecimal contractQty = Optional.ofNullable(contractm.getQuantity()).orElse(BigDecimal.ZERO);
                    BigDecimal overRate = Optional.ofNullable(contractm.getOverage())
                        .orElse(BigDecimal.ZERO)
                        .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);

                    // 最大允许数量 = 合同数量 * (1 + 溢装率)
                    BigDecimal maxAllowedQty = contractQty.multiply(BigDecimal.ONE.add(overRate));
                    // 如果本次数量 > 可入库数量（合同剩余），但 <= 溢装上限，允许通过
                    if (currentQty.compareTo(krkSl) > 0) {
                        if (currentQty.compareTo(maxAllowedQty) > 0) {
                            // 超出溢装上限 → 报错
                            throw new ServiceException(StrUtil.format(
                                "商品 [{}] 本次录入数量 {} 超过合同允许的最大数量 {}（含溢装 {}%），请调整",
                                item.getPdtnamec(),
                                currentQty.stripTrailingZeros().toPlainString(),
                                maxAllowedQty.stripTrailingZeros().toPlainString(),
                                contractm.getOverage()
                            ));
                        } else {
                            // 在溢装范围内 → 放行，但可选打个警告日志
                            log.warn("【溢装提示】商品 [{}] 本次录入数量 [{}] 超过剩余可入库数量 [{}]，但在溢装范围内 → 允许放行",
                                item.getPdtnamec(), currentQty, krkSl);
                        }
                    }
//                    if (currentQty.compareTo(krkSl) > 0) {
//                        throw new ServiceException(StrUtil.format(
//                            "商品 [{}] 本次录入数量 {} 超过剩余可入库数量 {}，请调整",
//                            item.getPdtnamec(),
//                            currentQty.stripTrailingZeros().toPlainString(),
//                            krkSl.stripTrailingZeros().toPlainString()
//                        ));
//                    }

// 不设置 krkSl，仅插入其它字段
                    hhywImpnoticmMapper.insert(item);

                }

                // 插入后更新主表总数量
                BigDecimal totalQty = hhywImpnoticmMapper.selectList(
                        Wrappers.lambdaQuery(HhywImpnoticm.class)
                            .eq(HhywImpnoticm::getImpnoticsid, main.getImpNoticsId())
                    ).stream()
                    .map(HhywImpnoticm::getQuantity)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                main.setQuantity(totalQty);
                this.updateById(main);
            }




            // ========== 8. 返回插入后的主表VO ==========



        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ServiceException("系统处理中断", e);
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }

        return baseMapper.selectVoById(main.getImpNoticsId());
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywImpnoticsVo updateByBo1(JSONObject param) {

        // ========== 1. 获取主键 ==========
        Long impNoticsId = param.getLong("impNoticsId");
        if (impNoticsId == null) {
            impNoticsId = param.getLong("ImpNoticsId");
        }
        if (impNoticsId == null) {
            throw new ServiceException("缺少主表主键 impNoticsId");
        }

        String lockKey = "impnotics:update:" + impNoticsId;
        RLock lock = redissonClient.getLock(lockKey);

        try {
            if (!lock.tryLock(10, 20, TimeUnit.SECONDS)) {
                throw new ServiceException("系统繁忙，请稍后重试");
            }

            // ======= 下面是你原来的业务逻辑，全部保留 =======
            HhywImpnotics db = this.getById(impNoticsId);
            if (db == null) {
                throw new ServiceException("主表记录不存在");
            }

            // ========== 3. 主表字段处理 ==========

            // 3.1 JSON转对象
            param.remove("ImpNoticNo");
            String ddFlagStr = param.getStr("ddFlag");
            if (StrUtil.isNotBlank(ddFlagStr)) {
                ddFlagStr = ddFlagStr.trim().toUpperCase();
                switch (ddFlagStr) {
                    case "Y" -> param.set("ddFlag", "1");
                    case "N" -> param.set("ddFlag", "0");
                    case "1", "0" -> {} // 保留
                    default -> throw new ServiceException("字段 ddFlag 非法，必须是 'Y'、'N'、'1' 或 '0'");
                }
            }


            HhywImpnotics main = param.toBean(HhywImpnotics.class);
            // 3.2 做必要字段校验（只校验传了的）
            if (param.containsKey("orderno") && StrUtil.isBlank(main.getOrderno())) {
                throw new ServiceException("进口订单号不能为空");
            }
            if (param.containsKey("issuedate") && main.getIssuedate() == null) {
                throw new ServiceException("到单日期不能为空");
            }
            if (param.containsKey("ddFlag") && main.getDdFlag() == null) {
                throw new ServiceException("全部到单不能为空");
            }
            if (param.containsKey("payamount") && main.getPayamount() == null) {
                throw new ServiceException("付汇金额不能为空");
            }
            if (param.containsKey("paydate") && main.getPaydate() == null) {
                throw new ServiceException("付汇日期不能为空");
            }
            if (param.containsKey("retchar1") && StrUtil.isBlank(main.getRetchar1())) {
                throw new ServiceException("提单号不能为空");
            }


            // 3.3 自动将 main 非空字段 copy 到 db 上
            BeanUtil.copyProperties(main, db, CopyOptions.create().setIgnoreNullValue(true));
            if (param.containsKey("status")) {
                db.setStatus(param.getStr("status"));
            }
            if (param.containsKey("totalpricea")) {
                db.setTotalpricea(param.getBigDecimal("totalpricea"));
            }

            // 3.4 默认值处理（字段未传才设默认）
            if (StrUtil.isBlank(db.getObjectno())) db.setObjectno("SM17");
            if (StrUtil.isBlank(db.getControlb())) db.setControlb("N");
            if (StrUtil.isBlank(db.getOrdertypeno())) db.setOrdertypeno("21");
            if (db.getInputdate() == null) db.setInputdate(DateUtil.date());
            if (db.getEmpid() == null) db.setEmpid(LoginHelper.getLoginUser().getEmployeeid());
            if (db.getImpordersid() != null) {
                hhywImpnoticmMapper.update(
                    null,
                    Wrappers.<HhywImpnoticm>lambdaUpdate()
                        .set(HhywImpnoticm::getImpordersid, db.getImpordersid())
                        .eq(HhywImpnoticm::getImpnoticsid, db.getImpNoticsId())
                );
            }

            // 3.5 系统时间每次更新
            db.setSysdate(DateUtil.date());

            // 3.6 更新数据库
            // ========== 4. 附件 ==========
            JSONObject fileJson = param.getJSONObject("IeFilesupload");
            if (fileJson != null && fileJson.containsKey("insertRecords")) {
                List<IeFilesuploadBo> fileList = BeanUtil.copyToList(
                    fileJson.getJSONArray("insertRecords"), IeFilesuploadBo.class
                );
                if (CollUtil.isNotEmpty(fileList)) {
                    CollUtil.map(fileList, obj -> {
                        obj.setDocentry(db.getImpNoticsId());
                        obj.setObjno(db.getImpNoticNo());
                        obj.setObjectno("SM17");
                        return obj;
                    }, false);
                    ieFilesuploadService.addall(fileList);
                }
            }

            // ========== 5. 子表一（impnotics1）==========
            JSONObject detailObj = param.getJSONObject("detailList");
            JSONArray allRecords = Optional.ofNullable(param.getJSONObject("detailList"))
                .map(obj -> obj.getJSONArray("allRecords"))
                .orElse(new JSONArray());

            if (CollUtil.isEmpty(allRecords)) {
                throw new ServiceException("商品明细不能为空");
            }
            // ========= 1. 插入 insertRecords =========
            JSONArray insertArr = detailObj.getJSONArray("insertRecords");
            if (CollUtil.isNotEmpty(insertArr)) {
                List<HhywImpnoticm> insertList = insertArr.stream()
                    .map(obj -> JSONUtil.toBean((JSONObject) obj, HhywImpnoticm.class))
                    .collect(Collectors.toList());

                for (HhywImpnoticm item : insertList) {
                    item.setImpnoticsid(main.getImpNoticsId());
                    item.setObjectno("SM17");
                    item.setImpordersid(main.getImpordersid());
                    item.setSysdate(DateUtil.date());

                    // ====== 1. 查合同商品 ======
                    HhywImpcontractm contractm = hhywImpcontractmMapper.selectById(item.getOrdermid());
                    if (contractm == null) {
                        throw new ServiceException("合同商品明细不存在，orderno=" + main.getOrderno()
                            + ", pdtid=" + item.getPdtid());
                    }
                    // ====== 1.5. 溢装校验（必须加）======
                    validateOverageLimit(item);

                    // 仅用于校验，不持久化
                    BigDecimal krkSl = computeKrkSlByContractInQtyOnly(
                        item.getOrdermid(),
                        item.getPdtid(),
                        String.valueOf(item.getImpnoticmid()) // 新增时通常为 null
                    );

// 校验本次录入数量
                    BigDecimal currentQty = item.getQuantity();
                    if (currentQty == null || currentQty.compareTo(BigDecimal.ZERO) <= 0) {
                        throw new ServiceException(StrUtil.format(
                            "商品 [{}] 数量不能为空或小于等于 0", item.getPdtnamec()));
                    }

                    if (currentQty.compareTo(krkSl) > 0) {
                        throw new ServiceException(StrUtil.format(
                            "商品 [{}] 本次录入数量 {} 超过剩余可入库数量 {}，请调整",
                            item.getPdtnamec(),
                            currentQty.stripTrailingZeros().toPlainString(),
                            krkSl.stripTrailingZeros().toPlainString()
                        ));
                    }

                }

                // 插入后更新主表总数量
                BigDecimal totalQty = hhywImpnoticmMapper.selectList(
                        Wrappers.lambdaQuery(HhywImpnoticm.class)
                            .eq(HhywImpnoticm::getImpnoticsid, main.getImpNoticsId())
                    ).stream()
                    .map(HhywImpnoticm::getQuantity)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                main.setQuantity(totalQty);
                this.updateById(main);
            }


            // ========= 2. 更新 updateRecords =========
            JSONArray updateArr = detailObj.getJSONArray("updateRecords");
            if (CollUtil.isNotEmpty(updateArr)) {
                List<HhywImpnoticm> updateList = updateArr.stream()
                    .map(obj -> JSONUtil.toBean((JSONObject) obj, HhywImpnoticm.class))
                    .collect(Collectors.toList());
                for (HhywImpnoticm item : updateList) {
                    item.setSysdate(DateUtil.date());
                    item.setImpordersid(db.getImpordersid());
                    if (StrUtil.isBlank(item.getObjectno())) {
                        item.setObjectno("SM17");
                    }
                    item.setImpnoticsid(db.getImpNoticsId());

                    // 修改逻辑：必须有数量，不能为 0
                    if (item.getQuantity() == null || item.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {
                        throw new ServiceException(StrUtil.format("修改时商品 [{}] 数量不能为空或 0", item.getPdtnamec()));
                    }


                    // ====== 1. 溢装校验（不能超出合同+溢装上限）======
                    validateOverageLimit(item);

                    // ====== 2. 可入库校验（不能超过剩余未入库数量）======
                    BigDecimal krkSl = computeKrkSlByContractInQtyOnly(
                        item.getOrdermid(),
                        item.getPdtid(),
                        String.valueOf(item.getImpnoticmid())
                    );

// 校验本次数量不能超过可入库数量
                    if (item.getQuantity().compareTo(krkSl) > 0) {
                        throw new ServiceException(StrUtil.format(
                            "商品 [{}] 数量超出剩余可入库上限，可入库 {}，实际传入 {}",
                            item.getPdtnamec(),
                            krkSl.stripTrailingZeros().toPlainString(),
                            item.getQuantity().stripTrailingZeros().toPlainString()
                        ));
                    }
                    hhywImpnoticmMapper.updateById(item);
                }
            }
            // ========= 3. 删除 removeRecords =========
            JSONArray removeArr = detailObj.getJSONArray("removeRecords");
            if (CollUtil.isNotEmpty(removeArr)) {
                List<HhywImpnoticm> removeList = removeArr.toList(HhywImpnoticm.class);
                List<Long> removeIds = removeList.stream()
                    .map(HhywImpnoticm::getImpnoticmid)
                    .filter(Objects::nonNull)
                    .toList();
                if (CollUtil.isNotEmpty(removeIds)) {
                    hhywImpnoticmMapper.deleteBatchIds(removeIds);

//                        // ⭐ 删除后刷新 krk_sl、rk_flag 等状态
//                        this.refreshCheckinStatus(db.getImpNoticsId());
                }
            }


            // ========== 6. 子表二（impnotics1）处理 ==========
            JSONObject assistJson = param.getJSONObject("impnotics1");
            if (assistJson != null) {
                HhywImpnotics1 assist = assistJson.toBean(HhywImpnotics1.class);
                assist.setImpnoticsid(db.getImpNoticsId()); // 保证绑定主表主键

                int count = Math.toIntExact(hhywImpnotics1Mapper.selectCount(Wrappers.lambdaQuery(HhywImpnotics1.class)
                    .eq(HhywImpnotics1::getImpnoticsid, db.getImpNoticsId())));

                if (count > 0) {
                    hhywImpnotics1Mapper.update(assist, Wrappers.lambdaQuery(HhywImpnotics1.class)
                        .eq(HhywImpnotics1::getImpnoticsid, db.getImpNoticsId()));
                } else {
                    hhywImpnotics1Mapper.insert(assist);
                }
            }
            BigDecimal totalQty = hhywImpnoticmMapper.selectList(
                    Wrappers.lambdaQuery(HhywImpnoticm.class)
                        .eq(HhywImpnoticm::getImpnoticsid, db.getImpNoticsId())
                ).stream()
                .map(HhywImpnoticm::getQuantity)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            db.setQuantity(totalQty);
            this.updateById(db);

            return this.queryById(db.getImpNoticsId());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ServiceException("系统处理中断", e);
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }



    @Override
    public void deleteWithValidByIds1(JSONObject param) {

    JSONArray idsJson = param.getJSONArray("ImpNoticsIds");
    if (CollUtil.isEmpty(idsJson)) {
        throw new ServiceException("请至少选择一条数据删除");
    }

    List<Long> ids = idsJson.toList(Long.class);

    // ========== 2. 查询将被删除的记录，过滤出 SM17 到单 ==========
    List<HhywImpnotics> willDeleteList = this.listByIds(ids).stream()
        .filter(item -> "SM17".equalsIgnoreCase(item.getObjectno()))
        .collect(Collectors.toList());

    List<Long> impordersIds = willDeleteList.stream()
        .map(HhywImpnotics::getImpordersid)
        .filter(Objects::nonNull)
        .distinct()
        .collect(Collectors.toList());

    // ========== 3. 先删除所有记录 ==========
    for (Long impNoticsId : ids) {
        if (impNoticsId == null) continue;

        // 删除子表1：辅助
        hhywImpnotics1Mapper.delete(
            Wrappers.lambdaQuery(HhywImpnotics1.class)
                .eq(HhywImpnotics1::getImpnoticsid, impNoticsId)
        );

        // 删除子表2：商品明细
        hhywImpnoticmMapper.delete(
            Wrappers.lambdaQuery(HhywImpnoticm.class)
                .eq(HhywImpnoticm::getImpnoticsid, impNoticsId)
        );

        // 删除主表
        this.removeById(impNoticsId);
    }

    // ========== 4. 批量回写合同 dd_flag ==========
    for (Long impordersid : impordersIds) {
        // 查询该合同下是否还存在其他 SM17 到单记录（未被删的）
        Long remain = baseMapper.selectCount(
            Wrappers.lambdaQuery(HhywImpnotics.class)
                .eq(HhywImpnotics::getImpordersid, impordersid)
                .eq(HhywImpnotics::getObjectno, "SM17")
        );

        Integer finalDdFlag = remain == 0 ? 0 : 1;

        hhywImpcontractsMapper.update(
            null,
            Wrappers.<HhywImpcontracts>lambdaUpdate()
                .eq(HhywImpcontracts::getImpordersid, impordersid)
                .set(HhywImpcontracts::getDdFlag, finalDdFlag)
        );

        hhywImpcontractmMapper.update(
            null,
            Wrappers.<HhywImpcontractm>lambdaUpdate()
                .eq(HhywImpcontractm::getImpordersid, impordersid)
                .set(HhywImpcontractm::getDdFlag, finalDdFlag)
        );

        log.info("删除到单后回写合同 dd_flag={}, impordersid={}, 剩余记录={}", finalDdFlag, impordersid, remain);
    }
    }


    /**
     * 进口到单回填接口
     * @param param
     * @return
     */
    @Override
    public HhywImpnoticsVo backfill(JSONObject param) {
        //主键
        Long impNoticsId = param.getLong("ImpNoticsId");
        if (impNoticsId == null) {
            throw new ServiceException("回填失败：主键 impNoticsId 不能为空");
        }

        //查原数据
        HhywImpnotics db = this.getById(impNoticsId);
        if (db == null) {
            throw new ServiceException("未找到对应的进口到单记录：" + impNoticsId);
        }



        convertStrToIntCompatible(param,
            "taxcompleteflag", "payflag", "acceptflag", "conform", "ddFlag");

        //合并更新字段
        BeanUtil.copyProperties(param, db, CopyOptions.create().ignoreNullValue());

        //更新
        this.updateById(db);

        //返回
        return baseMapper.selectVoById(impNoticsId);
    }

    /**
     * 回填修改
     * @param param
     * @return
     */
    @Override
    public HhywImpnoticsVo backfillUpdate(JSONObject param) {
        {
            //主键
            Long impNoticsId = param.getLong("impNoticsId");
            if (impNoticsId == null) {
                throw new ServiceException("回填失败：主键 impNoticsId 不能为空");
            }

            //查原数据
            HhywImpnotics db = this.getById(impNoticsId);
            if (db == null) {
                throw new ServiceException("未找到对应的进口到单记录：" + impNoticsId);
            }

            convertStrToIntCompatible(param,
                "taxcompleteflag", "payflag", "acceptflag", "conform", "ddFlag");

            //合并更新字段
            BeanUtil.copyProperties(param, db, CopyOptions.create().ignoreNullValue());

            //更新
            this.updateById(db);

            //返回
            return baseMapper.selectVoById(impNoticsId);
        }
    }


    /**
     * 校验商品明细中是否有重复商品（基于 pdtid）
     */
    private void checkDetailListDuplicate(List<HhywImpnoticm> detailList) {
        Set<String> seen = new HashSet<>();
        for (HhywImpnoticm item : detailList) {
            String pdtid = item.getPdtid();
            if (!seen.add(pdtid)) {
                throw new ServiceException("商品【" + item.getPdtnamec() + "】重复，请勿重复选择");
            }
        }
    }

    /**
     * 权限控制
     */
    @Override
    public TableDataInfo<HhywImpnoticsVo> getImpnoticsList(int userid, HhywImpnoticsBo bo, PageQuery pageQuery) {
        String objectno = bo.getControlb(); // "LC04" or "SM17"
        String sd01 = commFuncServiceImpl.getDatashareSyntax(objectno, userid, "hhyw_impnotics.employeeid", "hhyw_impnotics.saleperson");//业务员
        String IniQuerySyntax1 = commFuncServiceImpl.getIniQuerySyntax1(objectno);

        String field = "";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<HhywImpnotics> impnoticsLambdaQueryWrapper = buildQueryWrapper(bo);

        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
//            sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());

        }

        //数据权限
        if (StrUtil.isNotBlank(impnoticsLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            //    whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
        } else {
            //没有查询条件  一般情况下

//           whereOr = StrUtil.replace(StrUtil.format("{} AND {} AND {}", "UPPER ( hhyw_impnotics.auditstatus ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(IniQuerySyntax1), sd01), "hhyw_impnotics", "hhyw_impnotics");
//            List<String> parts = new ArrayList<>();
//            parts.add("UPPER(h.auditstatus) NOT IN ('Y', 'Y1', 'Y2')");
//
//            if (StrUtil.isNotBlank(IniQuerySyntax1)) {
//                parts.add(IniQuerySyntax1.trim());
//            }
//            if (StrUtil.isNotBlank(sd01)) {
//                parts.add(sd01.trim());
//            }
//            whereOr = String.join(" AND ", parts);
//
//// 替换权限语句中表名为别名 h
//            whereOr = StrUtil.replace(whereOr, "hhyw_impnotics.", "h.");
        }

        Page<HhywImpnoticsVo> impnoticsVos = baseMapper.selectVoPageEx( field, whereOr, pageQuery.build(), bo, impnoticsLambdaQueryWrapper);
        CommTools.clearStrBlank(impnoticsVos.getRecords());

//        IPage<HhywImpcontractsVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        if (CollUtil.isEmpty(impnoticsVos.getRecords())) {
            return TableDataInfo.build();
        }
        return TableDataInfo.build(impnoticsVos);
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




    private BigDecimal computeKrkSlWithContractLimit(Long ordermid, Long pdtid, Long impNoticsId) {
        HhywImpcontractm contract = hhywImpcontractmMapper.selectById(ordermid);
        if (contract == null) {
            return BigDecimal.ZERO;
        }

        // 1. 合同数量 + 溢装率
        BigDecimal contractQty = contract.getQuantity();
        if (contractQty == null) contractQty = BigDecimal.ZERO;

        BigDecimal overRate = contract.getOverage() == null
            ? BigDecimal.ZERO
            : contract.getOverage().divide(BigDecimal.valueOf(100));

        BigDecimal maxQty = contractQty.multiply(BigDecimal.ONE.add(overRate));

        // 2. 历史累计到单数量（排除当前单据）
        BigDecimal arrivedQty = hhywImpnoticmMapper.sumArrivedQty(ordermid, impNoticsId);
        if (arrivedQty == null) arrivedQty = BigDecimal.ZERO;

        // 3. 已入库数量
        BigDecimal shouldInQty = baseMapper.sumInQnttyPiece(ordermid, String.valueOf(pdtid), String.valueOf(impNoticsId));
        if (shouldInQty == null) shouldInQty = BigDecimal.ZERO;

        // 4. 可入库数量 = 最大允许数量 - 已到单数量 - 已入库数量
        BigDecimal krkSl = maxQty.subtract(arrivedQty).subtract(shouldInQty);

        return krkSl.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : krkSl;
    }

    private BigDecimal computeKrkSlWithContractLimit(HhywImpnoticm detail) {
        if (detail == null || detail.getOrdermid() == null || detail.getPdtid() == null || detail.getImpnoticsid() == null) {
            return BigDecimal.ZERO;
        }
        return computeKrkSlWithContractLimit(
            detail.getOrdermid(),
            Long.valueOf(detail.getPdtid()),
            detail.getImpnoticsid()
        );
    }


    /**
     * 将 "Y"/"N"/"1"/"0" 字符串统一转为 "1"/"0"，避免转 Integer 报错
     */
    private void convertStrToIntCompatible(JSONObject param, String... fieldNames) {
        for (String field : fieldNames) {
            String val = param.getStr(field);
            if (StrUtil.isBlank(val)) continue;
            val = val.trim().toUpperCase();
            switch (val) {
                case "Y", "1" -> param.set(field, "1");  // 注意是字符串 "1"
                case "N", "0" -> param.set(field, "0");  // 字符串 "0"
                default -> throw new ServiceException("字段 [" + field + "] 的值非法，应为 Y/N 或 1/0");
            }
        }
    }

    @Override
    public TableDataInfo<HhywImpnoticsVo> querySimplePageList(HhywImpnoticsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
        // 只查信用证
        lqw.eq(HhywImpnotics::getObjectno, "LC04");

        Page<HhywImpnoticsVo> result = baseMapper.selectVoPageEx(null, null, pageQuery.build(), bo, lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 审批通过后回填方法， 付款单回填
     * @param detail
     */
    @Override
    public void paymentsBackfill(ErpIePaymentFo detail) {
        if (detail == null || CollUtil.isEmpty(detail.getItems())) {
            return;
        }

        List<HhywImpnotics> updateList = new ArrayList<>();
        for (IePaymentm item : detail.getItems()) {
            // 1. 过滤掉非货款
            if (!"货款".equals(item.getPayItem())) {
                continue;
            }

            // 2. 根据 invoicNo 找主表
            HhywImpnotics main = this.getOne(
                Wrappers.<HhywImpnotics>lambdaQuery()
                    .eq(HhywImpnotics::getImpNoticNo, item.getInvoicNo())
            );
            if (main == null) {
                continue;
            }

            // 3. 回填金额
            main.setActualpayamount(item.getDueSum());

            // 4. 回填日期（这里我用 modDate）
            if (item.getModDate() != null) {
                main.setActualpaydate(item.getModDate());
            }

            updateList.add(main);
        }
    }

    /**
     * 计算可入库数量 krk_sl = 到单数量 - 已入库数量（审核中和已审核）
     */
    private BigDecimal computeKrkSl(Long impordersid, String pdtid, BigDecimal arrivedQty) {
        if (impordersid == null || StrUtil.isBlank(pdtid)) return BigDecimal.ZERO;

        // 1. 查入库数量（状态为 Y 和 D 的都扣除）
        BigDecimal inQtyY = hhywImpnoticmMapper.sumInQuantityByStatus(impordersid, pdtid, "Y");
        BigDecimal inQtyD = hhywImpnoticmMapper.sumInQuantityByStatus(impordersid, pdtid, "D");

        BigDecimal totalInQty = (inQtyY == null ? BigDecimal.ZERO : inQtyY)
            .add(inQtyD == null ? BigDecimal.ZERO : inQtyD);

        // 2. 计算可入库
        BigDecimal krkSl = arrivedQty.subtract(totalInQty);
        return krkSl.max(BigDecimal.ZERO); // 防止为负数
    }


    /**
     *
     * 查询未入库商品
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<HhywImpnoticsVo> queryUnfinishedItemsPage( HhywImpnoticsBo bo,PageQuery pageQuery) {
//        bo.setAuditstatus("Y");
//        Map<String, Object> paramMap = new HashMap<>();
//        paramMap.put("auditstatus", "Y");
//        paramMap.put("objectno", "LC04");
//        bo.setParams(paramMap);
//
//        // 2. 获取主表和子表
//        TableDataInfo<HhywImpnoticsVo> masterPageInfo = this.queryPageList(bo, pageQuery);
//        List<HhywImpnoticsVo> masterList = masterPageInfo.getRows();
//
//        if (CollUtil.isNotEmpty(masterList)) {
//            // 新增：查询已入库完成的到单ID
//            List<Long> finishedImpnoticsIds = hhywWarehousesMapper.selectList(
//                    Wrappers.lambdaQuery(HhywWarehouses.class)
//                        .eq(HhywWarehouses::getRkFlag, 1)
//                        .select(HhywWarehouses::getExpNoticsId)
//                ).stream()
//                .map(HhywWarehouses::getExpNoticsId)
//                .filter(Objects::nonNull)
//                .distinct()
//                .collect(Collectors.toList());
//
//            // 移除这些已入库完成的主表记录
//            masterList = masterList.stream()
//                .filter(vo -> !finishedImpnoticsIds.contains(vo.getImpNoticsId()))
//                .collect(Collectors.toList());
//        }
//
//        if (CollUtil.isNotEmpty(masterList)) {
//            List<Long> ids = masterList.stream()
//                .map(HhywImpnoticsVo::getImpNoticsId)
//                .filter(Objects::nonNull)
//                .toList();
//
//            // 批量查询子表
//            List<HhywImpnoticm> allDetails = hhywImpnoticmMapper.selectList(
//                Wrappers.lambdaQuery(HhywImpnoticm.class).in(HhywImpnoticm::getImpnoticsid, ids)
//            );
//
//            // 分组设置子表
//            Map<Long, List<HhywImpnoticm>> detailMap = allDetails.stream()
//                .collect(Collectors.groupingBy(HhywImpnoticm::getImpnoticsid));
//
//            // 设置回主表
//            masterList.forEach(master -> {
//                List<HhywImpnoticm> detailList = detailMap.get(master.getImpNoticsId());
//                master.setDetailList(detailList);
//            });
//        }
//
//
//        // 3. 过滤子表 krkSl > 0，同时剔除没有任何未完成子表的主表
//        if (CollUtil.isNotEmpty(masterList)) {
//            masterList = masterList.stream()
//                .map(masterVo -> {
//                    List<HhywImpnoticm> originalDetailList = Optional.ofNullable(masterVo.getDetailList())
//                        .orElse(Collections.emptyList());
//                    // 只保留 krkSl > 0 的子表
//                    List<HhywImpnoticm> unfinishedDetailList = originalDetailList.stream()
//                        .filter(detail -> detail.getKrkSl() != null
//                            && detail.getKrkSl().compareTo(BigDecimal.ZERO) > 0)
//                        .collect(Collectors.toList());
//                    masterVo.setDetailList(unfinishedDetailList);
//                    return masterVo;
//                })
//                // 主表必须至少有一个未完成子表
//                .filter(masterVo -> CollUtil.isNotEmpty(masterVo.getDetailList()))
//                .collect(Collectors.toList());
//        }
//
//
//        int pageNum = pageQuery.getPageNum();
//        int pageSize = pageQuery.getPageSize();
//        int total = masterList.size();
//
//// 计算分页起止下标（防止越界）
//        int fromIndex = Math.min((pageNum - 1) * pageSize, total);
//        int toIndex = Math.min(fromIndex + pageSize, total);
//
//// 截取当前页数据
//        List<HhywImpnoticsVo> pagedList = total > 0 ? masterList.subList(fromIndex, toIndex) : Collections.emptyList();
//
//// 构造分页对象
//        Page<HhywImpnoticsVo> resultPage = new Page<>(pageNum, pageSize, total);
//        resultPage.setRecords(pagedList);
//
//        return TableDataInfo.build(masterList);
        bo.setAuditstatus("Y");
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("auditstatus", "Y");
        paramMap.put("objectno", "LC04"); // 只是传参，不代表 SQL 会用
        bo.setParams(paramMap);

// 改这里：调用一个“查询所有符合条件”的方法（不要分页）
        List<HhywImpnoticsVo> masterList = this.queryList(bo); // 你需要实现或调用这个不分页查询方法

// 过滤：排除已入库完成的
        if (CollUtil.isNotEmpty(masterList)) {
            List<Long> finishedImpnoticsIds = hhywWarehousesMapper.selectList(
                    Wrappers.lambdaQuery(HhywWarehouses.class)
                        .eq(HhywWarehouses::getRkFlag, 1)
                        .select(HhywWarehouses::getExpNoticsId)
                ).stream()
                .map(HhywWarehouses::getExpNoticsId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

            masterList = masterList.stream()
                .filter(vo -> !finishedImpnoticsIds.contains(vo.getImpNoticsId()))
                .collect(Collectors.toList());
        }

// 查询子表、绑定
        if (CollUtil.isNotEmpty(masterList)) {
            List<Long> ids = masterList.stream()
                .map(HhywImpnoticsVo::getImpNoticsId)
                .filter(Objects::nonNull)
                .toList();

            List<HhywImpnoticm> allDetails = hhywImpnoticmMapper.selectList(
                Wrappers.lambdaQuery(HhywImpnoticm.class).in(HhywImpnoticm::getImpnoticsid, ids)
            );

            Map<Long, List<HhywImpnoticm>> detailMap = allDetails.stream()
                .collect(Collectors.groupingBy(HhywImpnoticm::getImpnoticsid));

            masterList.forEach(master -> {
                List<HhywImpnoticm> detailList = detailMap.get(master.getImpNoticsId());
                master.setDetailList(detailList);
            });
        }

// krk_sl 过滤
        if (CollUtil.isNotEmpty(masterList)) {
            masterList = masterList.stream()
                .map(masterVo -> {
                    List<HhywImpnoticm> originalDetailList = Optional.ofNullable(masterVo.getDetailList())
                        .orElse(Collections.emptyList());

                    List<HhywImpnoticm> unfinishedDetailList = originalDetailList.stream()
                        .filter(detail -> detail.getKrkSl() != null && detail.getKrkSl().compareTo(BigDecimal.ZERO) > 0)
                        .collect(Collectors.toList());

                    masterVo.setDetailList(unfinishedDetailList);
                    return masterVo;
                })
                .filter(masterVo -> CollUtil.isNotEmpty(masterVo.getDetailList()))
                .collect(Collectors.toList());
        }

//  真正分页从这里开始（用 total 控制）
        int pageNum = pageQuery.getPageNum();
        int pageSize = pageQuery.getPageSize();
        int total = masterList.size();

        int fromIndex = Math.min((pageNum - 1) * pageSize, total);
        int toIndex = Math.min(fromIndex + pageSize, total);

        List<HhywImpnoticsVo> pagedList = total > 0 ? masterList.subList(fromIndex, toIndex) : Collections.emptyList();

        Page<HhywImpnoticsVo> resultPage = new Page<>(pageNum, pageSize, total);
        resultPage.setRecords(pagedList);

//  正确返回分页结果
        return TableDataInfo.build(resultPage);

    }


    /**
     * 更新某条进口到单的入库状态（rk_flag）
     * 判断逻辑：
     * 1. 从 hhyw_impnotics 主表读取应到总量 quantity
     * 2. 获取该到单下所有商品明细（hhyw_impnoticm）
     * 3. 每个明细根据 ordermid + impordersid 查询入库单明细表中累计 srk_sl
     * 4. 累计所有明细的实际入库数量，与主表 quantity 比较
     * 5. 回写 rk_flag（0：未入库，1：部分入库，2：全部入库）
     **/
    @Transactional(rollbackFor = Exception.class)
    public void refreshCheckinStatus(Long impnoticsId) {
        // 1. 查询该主表下所有商品明细
        List<HhywImpnoticm> detailList = hhywImpnoticmMapper.selectList(
            Wrappers.<HhywImpnoticm>lambdaQuery()
                .eq(HhywImpnoticm::getImpnoticsid, impnoticsId)
        );

        if (CollUtil.isEmpty(detailList)) return;

        boolean allNotIn = true;
        boolean allIn = true;

        for (HhywImpnoticm detail : detailList) {
            Long mid = detail.getImpnoticmid();

            // 2. 查询入库累计
            BigDecimal rkSl = baseMapper.sumInByDetailId(mid);
            BigDecimal rkSl1 = baseMapper.sumUnconfirmByDetailId(mid);

            if (rkSl == null) rkSl = BigDecimal.ZERO;
            if (rkSl1 == null) rkSl1 = BigDecimal.ZERO;

            detail.setRkSl(BigDecimal.valueOf(rkSl.longValue()));
            detail.setRkSl1(BigDecimal.valueOf(rkSl1.longValue()));

            // ========== 可入库数量 krk_sl ==========
            BigDecimal krkSl = computeKrkSlWithContractLimit(detail);
            detail.setKrkSl(krkSl);

            // 3. 计算子表入库标志
            BigDecimal qty = detail.getQuantity() == null ? BigDecimal.ZERO : detail.getQuantity();
            int flag;
            if (rkSl.compareTo(BigDecimal.ZERO) == 0) {
                flag = 0;
            } else if (rkSl.compareTo(qty) >= 0) {
                flag = 2;
            } else {
                flag = 1;
            }
            detail.setRkFlag(String.valueOf(flag));
            hhywImpnoticmMapper.updateById(detail);


            // 主表标志判断用
            if (flag != 0) allNotIn = false;
            if (flag != 2) allIn = false;
        }

        // 4. 更新主表入库标志
        HhywImpnotics main = this.getById(impnoticsId);
        if (main != null) {
            int mainFlag;
            if (allNotIn) {
                mainFlag = 0;
            } else if (allIn) {
                mainFlag = 2;
            } else {
                mainFlag = 1;
            }
            main.setRkFlag((long) mainFlag);
            this.updateById(main);
        }
    }

    /**
     *  审批通过后回填
     * @param spf
     */
    @Override
    public void AuditPassHandle(spFileaudit spf) {

        // 2. 获取业务主键 ID（objid）和业务模块号（objectno）
          Integer objid = spf.getObjid();         // 这里是主表 ID
        String objectno = spf.getObjectno();    // 模块标识，比如 LC04、SM17
        String auditstatus = spf.getAuditstatus();

        if (objid == null || StrUtil.isBlank(objectno)) {
            return;
        }
        boolean approved = "Y".equalsIgnoreCase(auditstatus)
            || "Y1".equalsIgnoreCase(auditstatus)
            || "Y2".equalsIgnoreCase(auditstatus);

        boolean revoke = "UN".equalsIgnoreCase(auditstatus)
            || "UA".equalsIgnoreCase(auditstatus);
        Date now = DateUtil.date(); // hutool 当前时间

        // 3. 判断模块类型，回填对应子表字段
        if ("LC04".equalsIgnoreCase(objectno)) {
            // 信用证模块：设置 kz_flag = 1
            hhywImpnoticmMapper.update(
                null,
                Wrappers.<HhywImpnoticm>lambdaUpdate()
                    .set(HhywImpnoticm::getKzFlag, 1)

                    .eq(HhywImpnoticm::getImpnoticsid, objid)
            );

//            hhywCriditletterMapper.update(
//                null,
//                Wrappers.<HhywCriditletter>lambdaUpdate()
//                    .set(HhywCriditletter::getCriditdate, DateUtil.date())  // 使用 hutool 的当前时间
//                    .eq(HhywCriditletter::getImpnoticsid, objid)
//            );


        } else if ("SM17".equalsIgnoreCase(objectno)) {
            // ========== 到单模块 ==========
            // 1. 设置子表 dd_flag = 1
            hhywImpnoticmMapper.update(
                null,
                Wrappers.<HhywImpnoticm>lambdaUpdate()
                    .set(HhywImpnoticm::getDdFlag, 1)
                    .eq(HhywImpnoticm::getImpnoticsid, objid)
            );

            // ========= 回填合同主表 dd_flag =========
            // 2. 查该到单的 impordersid
            HhywImpnotics impnotics = baseMapper.selectOne(
                Wrappers.lambdaQuery(HhywImpnotics.class)
                    .select(HhywImpnotics::getImpordersid)
                    .eq(HhywImpnotics::getImpNoticsId, objid)
            );

            if (impnotics != null && impnotics.getImpordersid() != null) {
                Long impordersid = impnotics.getImpordersid();

                // 3. 查该合同下的所有 SM17 到单记录的 dd_flag
                List<String> ddFlags = baseMapper.selectList(
                        Wrappers.lambdaQuery(HhywImpnotics.class)
                            .select(HhywImpnotics::getDdFlag)
                            .eq(HhywImpnotics::getImpordersid, impordersid)
                            .eq(HhywImpnotics::getObjectno, "SM17")
                    ).stream()
                    .map(HhywImpnotics::getDdFlag)
                    .filter(StrUtil::isNotBlank)
                    .map(String::trim) // 去除空格
                    .toList();

                // 字符串判断逻辑
                String finalDdFlagStr = null;
                if (ddFlags.contains("1")) {
                    finalDdFlagStr = "2";
                } else if (ddFlags.contains("0")) {
                    finalDdFlagStr = "1";
                }

// 转换为 Integer
                Integer finalDdFlag = finalDdFlagStr != null ? Integer.valueOf(finalDdFlagStr) : null;

                // 5. 更新合同主表
                if (finalDdFlag != null) {
                    hhywImpcontractsMapper.update(
                        null,
                        Wrappers.lambdaUpdate(HhywImpcontracts.class)
                            .eq(HhywImpcontracts::getImpordersid, impordersid)
                            .set(HhywImpcontracts::getDdFlag, finalDdFlag)
                    );
                }
                // ========== 每个商品判断是否到单，然后回填合同子表 dd_flag ==========
                List<HhywImpcontractm> contractItems = hhywImpcontractmMapper.selectList(
                    Wrappers.lambdaQuery(HhywImpcontractm.class)
                        .eq(HhywImpcontractm::getImpordersid, impordersid)
                );

                for (HhywImpcontractm item : contractItems) {
                    String ordermid = String.valueOf(item.getOrdermid()); // 合同商品识别码
                    String pdtid = String.valueOf(item.getPdtid());       // 商品ID

                    // 判断是否做过到单（查 SM17 的子表）
                    Long count = hhywImpnoticmMapper.selectCount(
                        Wrappers.lambdaQuery(HhywImpnoticm.class)
                            .eq(HhywImpnoticm::getImpordersid, impordersid)
                            .eq(HhywImpnoticm::getOrdermid, ordermid)
                            .eq(HhywImpnoticm::getPdtid, pdtid)
                            .ne(HhywImpnoticm::getQuantity, BigDecimal.ZERO)  // 有数量才算
                    );

                    // 设置 dd_flag：0=未到单，2=部分或全部到单
                    Integer ddFlag = (count != null && count > 0) ? 2 : 0;

                    // 更新每条商品的 dd_flag
                    hhywImpcontractmMapper.update(
                        null,
                        Wrappers.lambdaUpdate(HhywImpcontractm.class)
                            .eq(HhywImpcontractm::getImpordersid, impordersid)
                            .eq(HhywImpcontractm::getOrdermid, ordermid)
                            .eq(HhywImpcontractm::getPdtid, pdtid)
                            .set(HhywImpcontractm::getDdFlag, ddFlag)
                    );
                }
            }
        }
        // ========== krk_sl 处理 ==========
        List<HhywImpnoticm> itemList = hhywImpnoticmMapper.selectList(
            Wrappers.<HhywImpnoticm>lambdaQuery()
                .eq(HhywImpnoticm::getImpnoticsid, objid)
        );

        for (HhywImpnoticm item : itemList) {
            HhywImpnoticm updateEntity = new HhywImpnoticm();
            updateEntity.setImpnoticmid(item.getImpnoticmid());


            if (approved) {
                // 初次审批通过：初始化为到单数量（后续入库流程会逐步扣减）
                updateEntity.setKrkSl(item.getQuantity());
            } else if (revoke) {
                // 撤销审批：清空可入库数量
                updateEntity.setKrkSl(BigDecimal.ZERO);
            }

            hhywImpnoticmMapper.updateById(updateEntity);
        }

        Long impnoticsId = Long.valueOf(objid);
        Long auditorid = Convert.toLong(spf.getAuditman());

        // ========== 审批时间回填 ==========
        if (approved) {
            baseMapper.update(
                null,
                Wrappers.<HhywImpnotics>lambdaUpdate()
                    .set(HhywImpnotics::getAuditdate, now)
                    .set(HhywImpnotics::getAuditorid, auditorid)
                    .eq(HhywImpnotics::getImpNoticsId, impnoticsId)
            );
        } else if (revoke) {
            baseMapper.update(
                null,
                Wrappers.<HhywImpnotics>lambdaUpdate()
                    .set(HhywImpnotics::getAuditdate, null)
                    .set(HhywImpnotics::getAuditorid, null)
                    .eq(HhywImpnotics::getImpNoticsId, impnoticsId)
            );
        }


    }



    @Override
    public TableDataInfo<HhywImpnoticsVo> queryPageListEx(HhywImpnoticsBo bo, PageQuery pageQuery) {
//
//        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
//        // 只查信用证
//        lqw.eq(HhywImpnotics::getObjectno, "SM17");
//
//
//        Page<HhywImpnoticsVo> result = baseMapper.selectVoPageEx(null, null, pageQuery.build(), bo, lqw);
//        return TableDataInfo.build(result);
        // ========== 1. 自动识别模块 ==========
        String objectno = StrUtil.blankToDefault(bo.getObjectno(), "LC04");

        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        Long userid = loginUser.getEmployeeid();


        // ========== 3. 构建权限语法 ==========
        String sd01 = commFuncServiceImpl.getDatashareSyntax(
            objectno,
            Math.toIntExact(userid), // 改成 Long 类型更稳
            "hhyw_impnotics.employeeid",
            "hhyw_impnotics.saleperson"
        );
        String iniQuerySyntax1 = commFuncServiceImpl.getIniQuerySyntax1(objectno);

        // ========== 4. 查询条件 ==========
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
        lqw.eq(HhywImpnotics::getObjectno, objectno);
        if (!LoginHelper.isSuperAdmin()) {
            lqw.eq(HhywImpnotics::getEmployeeid, userid); // 强制隔离
        }
        // ========== 5. where 条件拼接 ==========
        String whereOr = "";
        Map<String, Object> params = bo.getParams();
        boolean hasCondition = StrUtil.isNotBlank(lqw.getSqlSegment())
            || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")));

        if (!LoginHelper.isSuperAdmin() && !hasCondition) {
            // 如果后面要启用权限过滤，可以解开注释：

            List<String> parts = new ArrayList<>();
            // parts.add("UPPER(h.auditstatus) NOT IN ('Y','Y1','Y2')");
            if (StrUtil.isNotBlank(iniQuerySyntax1)) parts.add(iniQuerySyntax1.trim());
            if (StrUtil.isNotBlank(sd01)) parts.add(sd01.trim());
            whereOr = String.join(" AND ", parts);
            whereOr = StrUtil.replace(whereOr, "hhyw_impnotics.", "h.");

        }

        // ========== 6. 分页查询 ==========
        Page<HhywImpnoticsVo> page = baseMapper.selectVoPageEx(null, whereOr, pageQuery.build(), bo, lqw);
        CommTools.clearStrBlank(page.getRecords());

        // ========== 7. 返回结果 ==========
        return CollUtil.isEmpty(page.getRecords())
            ? TableDataInfo.build()
            : TableDataInfo.build(page);

    }

    @Override
    public TableDataInfo<HhywImpnoticsVo> queryPageListEx1(HhywImpnoticsBo bo, PageQuery pageQuery) {
        // ========== 1. 自动识别模块 ==========
        String objectno = StrUtil.blankToDefault(bo.getObjectno(), "SM17");

        // ========== 2. 登录用户处理 ==========
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        Long userid = loginUser.getEmployeeid();

        // ========== 3. 构建权限语法 ==========
        String sd01 = commFuncServiceImpl.getDatashareSyntax(
            objectno,
            Math.toIntExact(userid), // 改成 Long 类型更稳
            "hhyw_impnotics.employeeid",
            "hhyw_impnotics.saleperson"
        );
        String iniQuerySyntax1 = commFuncServiceImpl.getIniQuerySyntax1(objectno);

        // ========== 4. 查询条件 ==========
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
        lqw.eq(HhywImpnotics::getObjectno, objectno);
        if (!LoginHelper.isSuperAdmin()) {
            lqw.eq(HhywImpnotics::getEmployeeid, userid);
        }
        // ========== 5. where 条件拼接 ==========
        String whereOr = "";
        Map<String, Object> params = bo.getParams();
        boolean hasCondition = StrUtil.isNotBlank(lqw.getSqlSegment())
            || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")));

        if (!LoginHelper.isSuperAdmin() && !hasCondition) {
            // 如果后面要启用权限过滤，可以解开注释：

            List<String> parts = new ArrayList<>();
            // parts.add("UPPER(h.auditstatus) NOT IN ('Y','Y1','Y2')");
            if (StrUtil.isNotBlank(iniQuerySyntax1)) parts.add(iniQuerySyntax1.trim());
            if (StrUtil.isNotBlank(sd01)) parts.add(sd01.trim());
            whereOr = String.join(" AND ", parts);
            whereOr = StrUtil.replace(whereOr, "hhyw_impnotics.", "h.");

        }

        // ========== 6. 分页查询 ==========
        Page<HhywImpnoticsVo> page = baseMapper.selectVoPageEx(null, whereOr, pageQuery.build(), bo, lqw);
        CommTools.clearStrBlank(page.getRecords());

        // ========== 7. 返回结果 ==========
        return CollUtil.isEmpty(page.getRecords())
            ? TableDataInfo.build()
            : TableDataInfo.build(page);

    }

    /**
     * 获取第一个信用证
     * @return
     */
    @Override
    public HhywCriditletterVo getFirstCriditByOrderId(JSONObject param) {
        // 1. 从 JSON 参数中取出 impordersid
        Long impordersid = param.getLong("impordersid");
        if (impordersid == null) {
            throw new ServiceException("缺少关键参数：impordersid");
        }

        // 2. 调用 Mapper 查询第一条信用证信息
        HhywCriditletterVo vo = hhywCriditletterMapper.selectFirstCriditByImpordersid(impordersid);


        // 4. 返回结果
        return vo;
    }

    /**
     * 到单
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, String> map) {


        String ImpNoticsId = Convert.toStr(map.get("ImpNoticsId"));
        if (ObjectUtil.isNull(ImpNoticsId)){
            throw new ServiceException("请输入正确的发票号");
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywImpnoticsBo bo = new HhywImpnoticsBo();
        bo.setImpNoticsId(Convert.toLong(ImpNoticsId));

        TableDataInfo<HhywImpnoticsVo> res = this.queryPageListEx1(bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    /**
     * 信用证
     * @param map
     * @return
     */
    @Override
    public boolean checkUserLC(Map<String, String> map) {


        String ImpNoticsId = Convert.toStr(map.get("ImpNoticsId"));
        if (ObjectUtil.isNull(ImpNoticsId)){
            throw new ServiceException("请输入正确的发票号");
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywImpnoticsBo bo = new HhywImpnoticsBo();
        bo.setImpNoticsId(Convert.toLong(ImpNoticsId));

        TableDataInfo<HhywImpnoticsVo> res = this.queryPageListEx(bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    @Override
    public TableDataInfo<HhywImpnoticsVo> queryPageListApply(HhywImpnoticsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
        // 只查信用证
        lqw.eq(HhywImpnotics::getObjectno, "LC04");
        lqw.eq(HhywImpnotics::getAuditstatus, "Y");

        Page<HhywImpnoticsVo> result = baseMapper.selectVoPageEx(null, null, pageQuery.build(), bo, lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<HhywImpnoticsVo> queryPageListApply1(HhywImpnoticsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpnotics> lqw = buildQueryWrapper(bo);
        // 只查信用证
        lqw.eq(HhywImpnotics::getObjectno, "SM17");
        lqw.eq(HhywImpnotics::getAuditstatus, "Y");

        Page<HhywImpnoticsVo> result = baseMapper.selectVoPageEx(null, null, pageQuery.build(), bo, lqw);
        return TableDataInfo.build(result);
    }




    /**
     * 获取进口订单商品明细详细信息
     * @param impordersid
     * @return
     */
    @Override
    public TableDataInfo<HhywImpcontractmVo> getDetailByImpordersid(Long impordersid, PageQuery pageQuery) {

        Page<HhywImpcontractmVo> page = hhywImpcontractmMapper.getDetailByImpordersid(
            pageQuery.build(), impordersid
        );
        List<HhywImpcontractmVo> contractList = page.getRecords();

// 2. 查询历史到单数量：pdtid -> sum(quantity)
        List<HhywImpnoticmVo> arrivedList = baseMapper.getPdtInfoByImpordersid(impordersid);
        Map<Long, BigDecimal> arrivedMap = arrivedList.stream()
            .collect(Collectors.toMap(
                v -> Long.valueOf(v.getOrdermid()),  // 显式转为 Long 类型
                HhywImpnoticmVo::getSumquantity
            ));
// 3. 对每个合同商品计算剩余数量
        for (HhywImpcontractmVo item : contractList) {
            BigDecimal contractQty = item.getQuantity();
            BigDecimal arrivedQty = arrivedMap.getOrDefault(item.getOrdermid(), BigDecimal.ZERO);
            BigDecimal remain = contractQty.subtract(arrivedQty);
            item.setBalanceQuantity(remain);
        }
        //  过滤掉剩余数量为 0 或小于 0 的商品
        contractList = contractList.stream()
            .filter(item -> item.getBalanceQuantity() != null && item.getBalanceQuantity().compareTo(BigDecimal.ZERO) > 0)
            .collect(Collectors.toList());
        page.setRecords(contractList);
        CommTools.clearStrBlank(contractList);

        return TableDataInfo.build(page);
    }


    /**
     * 入库状态
     * @param impNoticsId 主表ID
     */
    public void updateDetailOpenStatus(Long impNoticsId, String status,List<HhywCheckinStockBo> list) {
        list.forEach(detail -> {
            HhywImpnoticm impnoticm = new HhywImpnoticm();
            impnoticm.setPdtid(detail.getPdtid()+ "");
            impnoticm.setRkFlag(detail.getRkFlag()+"");
            impnoticm.setRkSl(detail.getYrkSl());
            impnoticm.setImpnoticmid(detail.getImpnoticmid());
            hhywImpnoticmMapper.updateById(impnoticm);
        });
        this.deductKrkSlByCheckin(list);

        if (impNoticsId == null) return;

        // 只根据子表 rkFlag 判断主表入库状态
        List<HhywImpnoticm> itemList = hhywImpnoticmMapper.selectList(
            Wrappers.<HhywImpnoticm>lambdaQuery()
                .eq(HhywImpnoticm::getImpnoticsid, impNoticsId)
                .select(HhywImpnoticm::getRkFlag)
        );

        if (CollUtil.isEmpty(itemList)) return;

        int total = itemList.size();
        int allIn = 0;
        int allUnIn = 0;

        for (HhywImpnoticm item : itemList) {
            String rkFlag = item.getRkFlag();
            if ("2".equals(rkFlag)) {
                allIn++;
            } else if ("0".equals(rkFlag) || StrUtil.isBlank(rkFlag)) {
                allUnIn++;
            }
        }

        int rkFlagVal;
        if (allIn == total) {
            rkFlagVal = 2; // 全部入库
        } else if (allUnIn == total) {
            rkFlagVal = 0; // 全部未入库
        } else {
            rkFlagVal = 1; // 部分入库
        }

        HhywImpnotics main = new HhywImpnotics();
        main.setImpNoticsId(impNoticsId);
        main.setRkFlag((long) rkFlagVal); // 主表字段是 Long
        baseMapper.updateById(main);


    }




    /**
     * 可入库数量 = 合同数量 - 历史已入库数量
     */
    private BigDecimal computeKrkSlByContractInQtyOnly(Long ordermid, String pdtid, String impnoticmid) {
        HhywImpcontractm contract = hhywImpcontractmMapper.selectById(ordermid);
        if (contract == null) return BigDecimal.ZERO;

        BigDecimal contractQty = Optional.ofNullable(contract.getQuantity()).orElse(BigDecimal.ZERO);
        BigDecimal inQty = Optional.ofNullable(baseMapper.sumInQnttyPiece(ordermid, pdtid, impnoticmid)).orElse(BigDecimal.ZERO);

        return contractQty.subtract(inQty).max(BigDecimal.ZERO);
    }


    /**
     * 根据验收单明细，扣减 krk_sl（可入库数量）
     * 用于每次入库后，实时扣减剩余可入库数量
     */
    public void deductKrkSlByCheckin(List<HhywCheckinStockBo> list) {
        if (CollUtil.isEmpty(list)) return;

        for (HhywCheckinStockBo detail : list) {
            Long impnoticmid = detail.getImpnoticmid();
            if (impnoticmid == null) continue;

            BigDecimal rkSl = detail.getYrkSl(); // 本次入库数量
            if (rkSl == null) rkSl = BigDecimal.ZERO;

            HhywImpnoticm item = hhywImpnoticmMapper.selectById(impnoticmid);
            if (item == null) continue;

            BigDecimal oldKrkSl = item.getKrkSl() == null ? BigDecimal.ZERO : item.getKrkSl();
            BigDecimal newKrkSl = oldKrkSl.subtract(rkSl);
            if (newKrkSl.compareTo(BigDecimal.ZERO) < 0) newKrkSl = BigDecimal.ZERO; // 防止为负

            HhywImpnoticm update = new HhywImpnoticm();
            update.setImpnoticmid(impnoticmid);
            update.setKrkSl(newKrkSl);
            hhywImpnoticmMapper.updateById(update);
        }
    }



    /**
     * 校验到单数量是否超出合同允许的溢装范围
     * @param item 当前明细
     */
    private void validateOverageLimit(HhywImpnoticm item) {
        Long ordermid = item.getOrdermid();
        String pdtid = item.getPdtid();
        BigDecimal inputQty = Optional.ofNullable(item.getQuantity()).orElse(BigDecimal.ZERO);

        // 查合同商品
        HhywImpcontractm contract = hhywImpcontractmMapper.selectById(ordermid);
        if (contract == null) throw new ServiceException("未找到对应合同商品");

        BigDecimal contractQty = Optional.ofNullable(contract.getQuantity()).orElse(BigDecimal.ZERO);
        BigDecimal overRate = Optional.ofNullable(contract.getOverage()).orElse(BigDecimal.ZERO)
            .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        BigDecimal maxAllowed = contractQty.multiply(BigDecimal.ONE.add(overRate));

        // 历史到单数量（不含当前记录）
        BigDecimal historyQty = hhywImpnoticmMapper.sumArrivedQty(ordermid, item.getImpnoticsid());
        if (historyQty == null) historyQty = BigDecimal.ZERO;

        // 判断是否超出
        BigDecimal total = historyQty.add(inputQty);
        if (total.compareTo(maxAllowed) > 0) {
            throw new ServiceException(StrUtil.format(
                "商品 [{}] 到单数量超出合同溢装范围！最多允许 {}，当前已到单 {}，本次到单 {}",
                item.getPdtnamec(),
                maxAllowed.stripTrailingZeros().toPlainString(),
                historyQty.stripTrailingZeros().toPlainString(),
                inputQty.stripTrailingZeros().toPlainString()
            ));
        }
    }

    private BigDecimal formatDecimal(BigDecimal val) {
        if (val == null) return null;
        BigDecimal scaled = val.setScale(2, RoundingMode.HALF_UP);
        // 如果为 0.00，则返回 null（前端就不会显示）
        return scaled.compareTo(BigDecimal.ZERO) == 0 ? null : scaled;
    }


}







