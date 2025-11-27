package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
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
import org.dromara.system.constant.HhywConstant;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.HhywImpnoticsVo;
import org.dromara.system.service.IHhywImpcontactinfoService;
import org.dromara.system.service.IHhywImpcontractmService;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.system.mapper.HhywImpcontractsMapper;
import org.dromara.system.service.IHhywImpcontractsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 进口订单主Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-22
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpcontractsServiceImpl extends ServiceImpl<HhywImpcontractsMapper, HhywImpcontracts> implements IHhywImpcontractsService {

    private final HhywImpcontractsMapper baseMapper;
    @Autowired
    CommFuncServiceImpl commFuncServicebean;
    @Autowired
    private IHhywImpcontactinfoService iHhywImpcontactinfoService;
    @Autowired
    private IHhywImpcontractmService iHhywImpcontractmService;
    @Autowired
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final IIeFileprocessService ieFileprocessService;
    private final CommFuncServiceImpl commFuncServiceImpl;

    /**
     * 查询进口订单主
     *
     * @param impordersid 主键
     * @return 进口订单主
     */
    @Override
    public HhywImpcontractsVo queryById(Long impordersid){
        return baseMapper.selectVoById(impordersid);
    }

    /**
     * 分页查询进口订单主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口订单主分页列表
     */
    @Override
    public TableDataInfo<HhywImpcontractsVo> queryPageList(HhywImpcontractsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpcontracts> lqw = buildQueryWrapper(bo);
        Page<HhywImpcontractsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpcontractsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进口订单主列表
     *
     * @param bo 查询条件
     * @return 进口订单主列表
     */
    @Override
    public List<HhywImpcontractsVo> queryList(HhywImpcontractsBo bo) {
        LambdaQueryWrapper<HhywImpcontracts> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpcontracts> buildQueryWrapper(HhywImpcontractsBo bo) {
        Map<String, Object> params = bo.getParams();
        LoginUser loginUser = LoginHelper.getLoginUser();
        String tenantId = loginUser.getTenantId();
        LambdaQueryWrapper<HhywImpcontracts> lqw = Wrappers.lambdaQuery(HhywImpcontracts.class)
            .eq(StringUtils.isNotBlank(tenantId), HhywImpcontracts::getTenantId, tenantId);
        lqw.eq(tenantId != null, HhywImpcontracts::getTenantId, tenantId);
        lqw.like(StringUtils.isNotBlank(bo.getOrderno()), HhywImpcontracts::getOrderno, bo.getOrderno());
        lqw.like(StringUtils.isNotBlank(bo.getCustrefno()), HhywImpcontracts::getCustrefno, bo.getCustrefno());
        lqw.eq(bo.getEmployeeid() != null, HhywImpcontracts::getEmployeeid, bo.getEmployeeid());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), HhywImpcontracts::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getConamee()), HhywImpcontracts::getConamee, bo.getConamee());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrycode()), HhywImpcontracts::getCountrycode, bo.getCountrycode());
        lqw.like(StringUtils.isNotBlank(bo.getCountryname()), HhywImpcontracts::getCountryname, bo.getCountryname());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolno()), HhywImpcontracts::getProtocolno, bo.getProtocolno());
        lqw.eq(bo.getDeptid() != null, HhywImpcontracts::getDeptid, bo.getDeptid());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywImpcontracts::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getPartnerlevel()), HhywImpcontracts::getPartnerlevel, bo.getPartnerlevel());
        lqw.between(bo.getBeginBzrate() != null && bo.getEndBzrate() != null, HhywImpcontracts::getBzrate, bo.getBeginBzrate(), bo.getEndBzrate());
        lqw.between(bo.getBeginFeerate() != null && bo.getEndFeerate() != null, HhywImpcontracts::getFeerate, bo.getBeginFeerate(), bo.getEndFeerate());
        lqw.between(bo.getBeginTotalprice() != null && bo.getEndTotalprice() != null, HhywImpcontracts::getTotalprice, bo.getBeginTotalprice(), bo.getEndTotalprice());
        lqw.between(bo.getBeginOrderdate() != null && bo.getEndOrderdate() != null, HhywImpcontracts::getOrderdate, bo.getBeginOrderdate(), bo.getEndOrderdate());
        lqw.between(bo.getBeginSigndate() != null && bo.getEndSigndate() != null, HhywImpcontracts::getSigndate, bo.getBeginSigndate(), bo.getEndSigndate());
//        lqw.eq(bo.getSigndate() != null, HhywImpcontracts::getSigndate, bo.getSigndate());
        lqw.eq(StringUtils.isNotBlank(bo.getSignsite()), HhywImpcontracts::getSignsite, bo.getSignsite());
        lqw.eq(StringUtils.isNotBlank(bo.getPayterm()), HhywImpcontracts::getPayterm, bo.getPayterm());
        lqw.in(ObjectUtil.isNotEmpty(params.get("payterm")), HhywImpcontracts::getPayterm, Convert.toStrArray(params.get("payterm")));
        lqw.eq(StringUtils.isNotBlank(bo.getExpectdays()), HhywImpcontracts::getExpectdays, bo.getExpectdays());
        lqw.eq(bo.getLcdate() != null, HhywImpcontracts::getLcdate, bo.getLcdate());
        lqw.eq(bo.getLastshipdate() != null, HhywImpcontracts::getLastshipdate, bo.getLastshipdate());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvterm()), HhywImpcontracts::getDlvterm, bo.getDlvterm());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvport()), HhywImpcontracts::getDlvport, bo.getDlvport());
        lqw.eq(StringUtils.isNotBlank(bo.getContracttype()), HhywImpcontracts::getContracttype, bo.getContracttype());
        lqw.eq(bo.getRcvorddate() != null, HhywImpcontracts::getRcvorddate, bo.getRcvorddate());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywImpcontracts::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate() != null, HhywImpcontracts::getExchrate, bo.getExchrate());
//        lqw.eq(bo.getTotalprice() != null, HhywImpcontracts::getTotalprice, bo.getTotalprice());
        lqw.eq(bo.getTotalpricea() != null, HhywImpcontracts::getTotalpricea, bo.getTotalpricea());
        lqw.eq(bo.getTotalquantity() != null, HhywImpcontracts::getTotalquantity, bo.getTotalquantity());
        lqw.eq(bo.getFeetype() != null, HhywImpcontracts::getFeetype, bo.getFeetype());
//        lqw.eq(bo.getFeerate() != null, HhywImpcontracts::getFeerate, bo.getFeerate());
        lqw.eq(bo.getFee() != null, HhywImpcontracts::getFee, bo.getFee());

//        lqw.eq(bo.getBzrate() != null, HhywImpcontracts::getBzrate, bo.getBzrate());
        lqw.eq(bo.getSaleperson() != null, HhywImpcontracts::getSaleperson, bo.getSaleperson());
        lqw.eq(bo.getEmpid() != null, HhywImpcontracts::getEmpid, bo.getEmpid());
//        lqw.eq(bo.getOrderdate() != null, HhywImpcontracts::getOrderdate, bo.getOrderdate());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), HhywImpcontracts::getStatus, bo.getStatus());
        lqw.eq(bo.getKzFlag() != null, HhywImpcontracts::getKzFlag, bo.getKzFlag());
   //     lqw.eq(bo.getDdFlag() != null, HhywImpcontracts::getDdFlag, bo.getDdFlag());
        lqw.eq(bo.getRkFlag() != null, HhywImpcontracts::getRkFlag, bo.getRkFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpcontracts::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditstatus()), HhywImpcontracts::getAuditstatus, bo.getAuditstatus());
        lqw.eq(bo.getImpordersid() != null, HhywImpcontracts::getImpordersid, bo.getImpordersid());
        lqw.eq(bo.getAuditorid() != null, HhywImpcontracts::getAuditorid, bo.getAuditorid());
        lqw.eq(bo.getAuditdate() != null, HhywImpcontracts::getAuditdate, bo.getAuditdate());
        lqw.eq(bo.getRkquantity() != null, HhywImpcontracts::getRkquantity, bo.getRkquantity());
        lqw.eq(bo.getRkAmount() != null, HhywImpcontracts::getRkAmount, bo.getRkAmount());
        lqw.eq(bo.getSysdate() != null, HhywImpcontracts::getSysdate, bo.getSysdate());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), HhywImpcontracts::getAuditstatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));

        return lqw;
    }

    /**
     * 新增进口订单主
     *
     * @param bo 进口订单主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpcontractsBo bo) {
        HhywImpcontracts add = MapstructUtils.convert(bo, HhywImpcontracts.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setImpordersid(add.getImpordersid());
        }
        System.out.println("bo.getEmpOrderSid() = " + bo.getEmpOrderSid());
        System.out.println("add.getEmpOrderSid() = " + add.getEmpOrderSid());
        return flag;
    }

    /**
     * 修改进口订单主
     *
     * @param bo 进口订单主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpcontractsBo bo) {
        HhywImpcontracts update = MapstructUtils.convert(bo, HhywImpcontracts.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpcontracts entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进口订单主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywImpcontractsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpcontractsBo> HhywImpcontractsBos) {
        List<HhywImpcontracts> HhywImpcontractss = BeanUtil.copyToList(HhywImpcontractsBos, HhywImpcontracts.class);
        return baseMapper.saveBatchCom(HhywImpcontractss);
    }

    @Override
    public TableDataInfo<HhywImpcontractsVo> getImpcontractsList(int userid, HhywImpcontractsBo bo, PageQuery pageQuery) {
        String objectno = HhywConstant.SM14;
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "hhyw_impcontracts.employeeid", "hhyw_impcontracts.empid");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        Object ddFlagParam = params.get("ddflag");
        boolean ignorePayterm = "1".equals(ddFlagParam);
        String objectnoLC = Convert.toStr(params.get("objectno"));
        if ("LC04".equals(objectnoLC)) {
            whereOr = """
                  EXISTS (
            SELECT 1
            FROM hhyw_impcontractm m
            LEFT JOIN hhyw_impnoticm im
                ON m.ordermid = im.ordermid
               AND m.pdtid = im.pdtid
            LEFT JOIN hhyw_impnotics n
                ON im.impnoticsid = n.impnoticsid
               AND n.objectno = 'LC04'
            WHERE m.impordersid = h.impordersid
            GROUP BY m.ordermid, m.pdtid, m.quantity
            HAVING COALESCE(SUM(im.quantity), 0) < m.quantity
        )
    """;
        } else if ("1".equals(Convert.toStr(ddFlagParam))) {

            // 可选是否设置 bo 字段 ，排除
            whereOr = StrUtil.format(
                "NOT EXISTS (SELECT 1 FROM hhyw_impnotics c WHERE c.impordersid = h.impordersid AND c.dd_flag = 1 AND c.objectno = 'SM17')"
            );
            bo.setPayterm(null);
            if (bo.getParams() != null) {
                bo.getParams().remove("payterm");
            }



        }

        LambdaQueryWrapper<HhywImpcontracts> impcontractsLambdaQueryWrapper = buildQueryWrapper(bo);


        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
        //    sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());
            impcontractsLambdaQueryWrapper.eq(HhywImpcontracts::getEmployeeid, loginUser.getEmployeeid());
        }

        if (StrUtil.isNotBlank(impcontractsLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
//            whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
        } else {
            //没有查询条件  一般情况下

//            whereOr = StrUtil.replace(StrUtil.format("{} AND {} AND {}", "UPPER ( hhyw_impcontracts.AUDITSTATU ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(IniQuerySyntax1), sd01), "hhyw_impcontracts", "hhyw_impcontracts");
        }

//        Page<HhywImpcontractsVo> impcontractsVos = baseMapper.getImpcontractsList(field, whereOr, pageQuery.build(), impcontractsLambdaQueryWrapper);
//        CommTools.clearStrBlank(impcontractsVos.getRecords());
//
////        IPage<HhywImpcontractsVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
//        if (CollUtil.isEmpty(impcontractsVos.getRecords())) {
//            return TableDataInfo.build();
//        }
//        return TableDataInfo.build(impcontractsVos);
        Page<Long> idPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<Long> idPageResult = baseMapper.selectImpordersidPage(idPage, whereOr, impcontractsLambdaQueryWrapper);

        List<Long> idList = idPageResult.getRecords();

        if (CollUtil.isEmpty(idList)) {
            return TableDataInfo.build();
        }


        List<HhywImpcontractsVo> voList = baseMapper.selectVoListByIds(idList);

        Page<HhywImpcontractsVo> voPage = new Page<>();
        voPage.setTotal(idPageResult.getTotal());
        voPage.setSize(idPageResult.getSize());
        voPage.setCurrent(idPageResult.getCurrent());
        voPage.setRecords(voList);

        CommTools.clearStrBlank(voPage.getRecords());

        return TableDataInfo.build(voPage);
    }

    @Override
    public HhywImpcontractsVo selectDetail(Long impordersid) {
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        return baseMapper.selectDetail(impordersid, tenantId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public HhywImpcontractsBo add(JSONObject param, boolean b) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 保存时候判断 订单号是否重 Orderno
        HhywImpcontractsBo impcontractsBo = BeanUtil.toBean(param.get("Impcontracts"), HhywImpcontractsBo.class);
        //调用获取返回编号
//        impcontractsBo.setOrderno(genOrderNo());
        if (StrUtil.isNotBlank(impcontractsBo.getOrderno())) {
            LambdaQueryWrapper<HhywImpcontracts> lqwcheck = Wrappers.lambdaQuery(HhywImpcontracts.class);
            lqwcheck.eq(HhywImpcontracts::getOrderno, impcontractsBo.getOrderno());
            long count = Db.count(lqwcheck);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复订单号");
            }
        }
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }

        //添加主表数据
        impcontractsBo.setEmpid(loginUser.getEmployeeid());
        this.insertByBo(impcontractsBo);

        List<HhywImpcontractmBo> impcontractmBos = BeanUtil.copyToList(param.getJSONObject("Impcontractm").getJSONArray("insertRecords"), HhywImpcontractmBo.class);
//        if (CollUtil.isNotEmpty(impcontractmBos)) {
//            ieInvoicemService.computeTotal(ieInvoicembos, Convert.toDouble(ieInvoicesBo.getExchRate()));
//        }


        HhywImpcontactinfoBo gongsi = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("B"), HhywImpcontactinfoBo.class);
        gongsi.setControla("B");
        HhywImpcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("C"), HhywImpcontactinfoBo.class);
        kehu.setControla("C");

//        List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("insertRecords"), IeInvoiceAttach1Bo.class);


//        // TODO 判断内外部用户 内部用户要添加单据号
//        kehu.setOrderno(impcontractsBo.getOrderno());
//        gongsi.setOrderno(impcontractsBo.getOrderno());

//        CollUtil.map(impcontractmBos, obj -> {
//            obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
//            return obj;
//        }, false);


        Long i = Convert.toLong(impcontractsBo.getImpordersid());
        kehu.setImpordersid(Long.valueOf(i));
//        kehu.setContinfoid(1L);
        gongsi.setImpordersid(Long.valueOf(i));
//        gongsi.setContinfoid(1L);

        //添加联系方式
        ArrayList<HhywImpcontactinfoBo> impcontactinfoBos = CollUtil.newArrayList(kehu, gongsi);
        iHhywImpcontactinfoService.insertBatch(impcontactinfoBos);

        //添加扩展数据
//        BigDecimal insuramount = NumberUtil.mul(ieInvoicesBo.getTotalPrice(), NumberUtil.add(1.00, NumberUtil.div(ieInvoices1.getInsurPlus(), 100.00)));
//        ieInvoices1.setInsurAmount(insuramount);
//        ieInvoices1.setUniqueid(intInvsid);

        //添加商品明细
        if (CollUtil.isNotEmpty(impcontractmBos)) {
            CollUtil.map(impcontractmBos, obj -> {
                obj.setImpordersid(impcontractsBo.getImpordersid());
                return obj;
            }, false);
            iHhywImpcontractmService.insertBatch(impcontractmBos);
        }


        if (CollUtil.isEmpty(impcontractmBos)) {
            throw new ServiceException("商品明细不能为空，不允许添加");
        }

        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(impcontractsBo.getImpordersid());
                obj.setObjno(impcontractsBo.getOrderno());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        return impcontractsBo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {
        HhywImpcontractsBo impcontractsBo = BeanUtil.toBean(param.get("Impcontracts"), HhywImpcontractsBo.class);
//        this.checkBfSave(param);
        //验证审批状态是否可以进行编辑 分为当前单据状态和对应结算单的状态

        // 在此处添加商品明细非空校验
        JSONObject impcontractmJson = param.getJSONObject("Impcontractm");
        List<HhywImpcontractmBo> insertRecords = new ArrayList<>();
        List<HhywImpcontractmBo> updateRecords = new ArrayList<>();

        if (impcontractmJson != null) {
            if (impcontractmJson.getJSONArray("insertRecords") != null) {
                insertRecords = BeanUtil.copyToList(
                    impcontractmJson.getJSONArray("insertRecords"),
                    HhywImpcontractmBo.class);
            }
            if (impcontractmJson.getJSONArray("updateRecords") != null) {
                updateRecords = BeanUtil.copyToList(
                    impcontractmJson.getJSONArray("updateRecords"),
                    HhywImpcontractmBo.class);
            }
        }

        //  修复逻辑：只有当三者都为空时才报错
        if (CollUtil.isEmpty(insertRecords) && CollUtil.isEmpty(updateRecords)) {
            JSONArray allRecords = impcontractmJson != null ? impcontractmJson.getJSONArray("allRecords") : null;
            if (CollUtil.isNotEmpty(allRecords)) {
                // 直接用 allRecords 作为更新集合
                updateRecords = BeanUtil.copyToList(allRecords, HhywImpcontractmBo.class);
            } else {
                throw new ServiceException("商品明细不能为空，不允许修改");
            }
        }

//  把 updateRecords 写回 param，保证后续 updateItemData 能拿到
        if (impcontractmJson != null) {
            impcontractmJson.put("updateRecords", updateRecords);
            param.put("Impcontractm", impcontractmJson);
        }

        HhywImpcontracts oldImpcontracts = baseMapper.selectOne(new LambdaQueryWrapper<>(HhywImpcontracts.class).eq(HhywImpcontracts::getImpordersid, impcontractsBo.getImpordersid()));
        /*CommTools.clearStrBlankone(oldImpcontracts);
        commFuncService.checkEditByAuditstatus(oldImpcontracts.getAuditstatus());
        this.checkJiesuanauditstatus(oldieInvoices.getInvoiceNo());*/

        //更新联系信息
        HhywImpcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("C"), HhywImpcontactinfoBo.class);
        HhywImpcontactinfoBo gongsi = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("B"), HhywImpcontactinfoBo.class);

        ArrayList<HhywImpcontactinfoBo> impcontactinfoBos = CollUtil.newArrayList(BeanUtil.toBean(kehu, HhywImpcontactinfoBo.class), BeanUtil.toBean(gongsi, HhywImpcontactinfoBo.class));

        iHhywImpcontactinfoService.updateList(impcontactinfoBos);
        iHhywImpcontractmService.updateItemData(param, impcontractsBo, oldImpcontracts);
        //附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(impcontractsBo.getImpordersid());
                obj.setObjno(impcontractsBo.getOrderno());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }

        HhywImpcontracts ieInvoices = BeanUtil.toBean(impcontractsBo, HhywImpcontracts.class);
        this.update(ieInvoices);

        return 1;
    }

    @Override
    public int update(HhywImpcontracts bo) {
        UpdateWrapper<HhywImpcontracts> qw = new UpdateWrapper<>();
        qw.eq("impordersid", bo.getImpordersid());
        return baseMapper.update(bo, qw);
    }

    /**
     * 提交审批
     *
     * @param spf
     * @param userId
     * @return
     */
    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {
        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg =hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0){
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2){
            //更新ie_invoices表 直接更新ie_invoices表
            auditstatus = "Y2";

            LambdaUpdateWrapper<HhywImpcontracts> upw = Wrappers.lambdaUpdate(HhywImpcontracts.class);
            upw.eq(HhywImpcontracts::getOrderno, spf.getObjno());
            upw.eq(HhywImpcontracts::getImpordersid, spf.getObjid());
            upw.set(HhywImpcontracts::getAuditstatus, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<HhywImpcontracts> upw = Wrappers.lambdaUpdate(HhywImpcontracts.class);
            upw.eq(HhywImpcontracts::getOrderno, spf.getObjno());
            upw.eq(HhywImpcontracts::getImpordersid, spf.getObjid());
            upw.set(HhywImpcontracts::getAuditstatus, auditstatus);
            return Db.update(upw);
        }

        return false;

    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        HhywImpcontractsVo impcontractsVo = baseMapper.selectVoOne(new LambdaQueryWrapper<HhywImpcontracts>().eq(HhywImpcontracts::getOrderno, spf.getObjno()));

        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(impcontractsVo.getAuditstatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }
        return true;
    }

    @Override
    public void remove(String[] impordersids, Long userId) {
        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<HhywImpcontracts> lqw = Wrappers.lambdaQuery(HhywImpcontracts.class);
        lqw.in(HhywImpcontracts::getImpordersid, impordersids);
        List<HhywImpcontracts> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                HhywImpcontracts impcontracts = list.get(i);
                CommTools.clearStrBlankone(impcontracts);
                if (ObjectUtil.notEqual(impcontracts.getEmpid(),userId)) {//制单人
                    throw new ServiceException("不能删除他人的单据");
                }
//                if (ObjectUtil.notEqual(impcontracts.getAuditstatus(),"D")){
//                    throw new ServiceException(impcontracts.getOrderno()+"该出口单证不可删除");
//                }
            }


        }else{
            throw new ServiceException("没有找到对应的单据");
        }

        iHhywImpcontractmService.removeallByImpordersids(impordersids);
        iHhywImpcontactinfoService.removeallByImpordersids(impordersids);
        ieFilesuploadService.removeallByinvoiceNos(impordersids);
        this.removeallByImpordersids(impordersids);
    }

    @Override
    public int removeallByImpordersids(String[] impordersids) {
        QueryWrapper<HhywImpcontracts> qw = new QueryWrapper<>();
        qw.in("impordersid", Convert.toList(impordersids));
        return baseMapper.delete(qw);
    }

    /**
     * 生成订单号
     * @return
     */
    public String genOrderNo() {
        Object sm14 = commFuncServiceImpl.getNextObjno(HhywConstant.SM14, "");
        if (Objects.isNull(sm14)) {
            throw new ServiceException("生成订单号失败!");
        }
        return sm14.toString();
    }

    @Override
    public TableDataInfo<HhywImpcontractsVo> getValidImpcontractsList(int userid, HhywImpcontractsBo bo, PageQuery pageQuery) {
        String objectno = HhywConstant.SM14;
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "hhyw_impcontracts.employeeid", "hhyw_impcontracts.empid");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "";
        String whereOr = "";

        Map<String, Object> params = bo.getParams();
        Object ddFlagParam = params.get("ddflag");
        if ("1".equals(Convert.toStr(ddFlagParam))) {
            whereOr = StrUtil.format("NOT EXISTS (SELECT 1 FROM hhyw_impnotics c WHERE c.impordersid = hhyw_impcontracts.impordersid AND c.dd_flag = 1)");
        }

        LambdaQueryWrapper<HhywImpcontracts> wrapper = buildQueryWrapper(bo);
        Page<HhywImpcontractsVo> page = baseMapper.getValidImpcontractsList(field, whereOr, pageQuery.build(), wrapper);
        CommTools.clearStrBlank(page.getRecords());
        return TableDataInfo.build(page);
    }

    @Override
    public void AuditPassHandle(spFileaudit spf) {
        Integer objid = spf.getObjid();         // 主表 ID
        String objectno = spf.getObjectno();    // 模块编号，应为 JS02
        String auditstatus = spf.getAuditstatus();

        if (objid == null || !StrUtil.equalsIgnoreCase(objectno, "SM14")) {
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
            Wrappers.<HhywImpcontracts>lambdaUpdate()
                .set(approved, HhywImpcontracts::getAuditdate, now)
                .set(approved, HhywImpcontracts::getAuditorid, auditorid)
                .set(HhywImpcontracts::getAuditstatus, auditstatus)
                .eq(HhywImpcontracts::getImpordersid, Long.valueOf(objid))
        );
    }


    @Override
    public boolean checkUser(Map<String, String> map) {


        String impordersid = Convert.toStr(map.get("impordersid"));
        if (ObjectUtil.isNull(impordersid)){
            throw new ServiceException("请输入正确的发票号");
        }

        LoginUser loginUser = LoginHelper.getLoginUser();
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywImpcontractsBo bo = new HhywImpcontractsBo();
        bo.setImpordersid(Convert.toLong(impordersid));

        TableDataInfo<HhywImpcontractsVo> res = this.getImpcontractsList(Convert.toInt(loginUser.getEmployeeid()), bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    @Override
    public HhywImpcontracts getById(Long empOrderSid) {
        HhywImpcontracts contracts = baseMapper.selectById(empOrderSid);

        return contracts;
    }

    @Override
    public HhywImpcontracts getOne(LambdaQueryWrapper<HhywImpcontracts> query) {
        return baseMapper.selectOne(query);
    }

}
