package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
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
import org.dromara.system.mapper.*;
import org.dromara.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.vo.HhywEmpcontractsacceptVo;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 进口订单受理申请受理Service业务层处理
 *
 * @author Xsx
 * @date 2025-11-11
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywEmpcontractsacceptServiceImpl extends ServiceImpl<HhywEmpcontractsacceptMapper, HhywEmpcontractsaccept> implements IHhywEmpcontractsacceptService {
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final HhywEmpcontractsacceptMapper baseMapper;
    private final IHhywEmpcontactinfoService iHhywEmpcontactinfoService;
    private final IHhywEmpcontractmService iHhywEmpcontractmService;
    private final HhywImpcontractmServiceImpl hhywImpcontractmService;
    private final HhywImpcontactinfoServiceImpl hhywImpcontactinfoService;
    @Autowired
    CommFuncServiceImpl commFuncServicebean;
    @Autowired
    private HhywImpcontractsMapper hhywImpcontractsMapper;
    private final HhywImpcontractmMapper hhywImpcontractmMapper;
    private final HhywImpcontactinfoMapper hhywImpcontactinfoMapper;
    private final HhywEmpcontractmMapper hhywEmpcontractmMapper;
    private final HhywEmpcontactinfoMapper hhywEmpcontactinfoMapper;


    /**
     * 查询进口订单受理申请受理
     *
     * @param empOrderSid 主键
     * @return 进口订单受理申请受理
     */
    @Override
    public HhywEmpcontractsacceptVo queryById(Long empOrderSid){
        return baseMapper.selectVoById(empOrderSid);
    }

    /**
     * 分页查询进口订单受理申请受理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口订单受理申请受理分页列表
     */
    @Override
    public TableDataInfo<HhywEmpcontractsacceptVo> queryPageList(HhywEmpcontractsacceptBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywEmpcontractsaccept> lqw = buildQueryWrapper(bo);
        Page<HhywEmpcontractsacceptVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywEmpcontractsacceptVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进口订单受理申请受理列表
     *
     * @param bo 查询条件
     * @return 进口订单受理申请受理列表
     */
    @Override
    public List<HhywEmpcontractsacceptVo> queryList(HhywEmpcontractsacceptBo bo) {
        LambdaQueryWrapper<HhywEmpcontractsaccept> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywEmpcontractsaccept> buildQueryWrapper(HhywEmpcontractsacceptBo bo) {
        Map<String, Object> params = bo.getParams();
        LoginUser loginUser = LoginHelper.getLoginUser();
        String tenantId = loginUser.getTenantId();
        LambdaQueryWrapper<HhywEmpcontractsaccept> lqw = Wrappers.lambdaQuery(HhywEmpcontractsaccept.class)
            .eq(StringUtils.isNotBlank(tenantId), HhywEmpcontractsaccept::getTenantId, tenantId);

        lqw.eq(tenantId != null, HhywEmpcontractsaccept::getTenantId, tenantId);
        lqw.like(StringUtils.isNotBlank(bo.getSerialNo()), HhywEmpcontractsaccept::getSerialNo, bo.getSerialNo());
        lqw.like(StringUtils.isNotBlank(bo.getEmpOrderNo()), HhywEmpcontractsaccept::getEmpOrderNo, bo.getEmpOrderNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCustrefNo()), HhywEmpcontractsaccept::getCustrefNo, bo.getCustrefNo());
        lqw.eq(bo.getEmployeeId() != null, HhywEmpcontractsaccept::getEmployeeId, bo.getEmployeeId());
        lqw.eq(StringUtils.isNotBlank(bo.getCustNo()), HhywEmpcontractsaccept::getCustNo, bo.getCustNo());
        lqw.like(StringUtils.isNotBlank(bo.getCoNamee()), HhywEmpcontractsaccept::getCoNamee, bo.getCoNamee());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryCode()), HhywEmpcontractsaccept::getCountryCode, bo.getCountryCode());
        lqw.like(StringUtils.isNotBlank(bo.getCountryName()), HhywEmpcontractsaccept::getCountryName, bo.getCountryName());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolNo()), HhywEmpcontractsaccept::getProtocolNo, bo.getProtocolNo());
        lqw.eq(bo.getDeptId() != null, HhywEmpcontractsaccept::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywEmpcontractsaccept::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getPartnerLevel()), HhywEmpcontractsaccept::getPartnerLevel, bo.getPartnerLevel());
//        lqw.eq(bo.getSignDate() != null, HhywEmpcontractsaccept::getSignDate, bo.getSignDate());
        lqw.between(bo.getBeginSignDate() != null && bo.getEndSignDate() != null, HhywEmpcontractsaccept::getSignDate, bo.getBeginSignDate(), bo.getEndSignDate());

        lqw.eq(StringUtils.isNotBlank(bo.getSignsite()), HhywEmpcontractsaccept::getSignsite, bo.getSignsite());
       // lqw.eq(StringUtils.isNotBlank(bo.getPayTerm()), HhywEmpcontractsaccept::getPayTerm, bo.getPayTerm());

        lqw.eq(StringUtils.isNotBlank(bo.getExpectDays()), HhywEmpcontractsaccept::getExpectDays, bo.getExpectDays());
        lqw.eq(bo.getLcDate() != null, HhywEmpcontractsaccept::getLcDate, bo.getLcDate());
        lqw.eq(bo.getLastShipdate() != null, HhywEmpcontractsaccept::getLastShipdate, bo.getLastShipdate());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvTerm()), HhywEmpcontractsaccept::getDlvTerm, bo.getDlvTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvPort()), HhywEmpcontractsaccept::getDlvPort, bo.getDlvPort());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), HhywEmpcontractsaccept::getContractType, bo.getContractType());
        lqw.eq(bo.getRcvordDate() != null, HhywEmpcontractsaccept::getRcvordDate, bo.getRcvordDate());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), HhywEmpcontractsaccept::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchRate() != null, HhywEmpcontractsaccept::getExchRate, bo.getExchRate());
//        lqw.eq(bo.getTotalPrice() != null, HhywEmpcontractsaccept::getTotalPrice, bo.getTotalPrice());
        lqw.between(bo.getBeginTotalprice() != null && bo.getEndTotalprice() != null, HhywEmpcontractsaccept::getTotalPrice, bo.getBeginTotalprice(), bo.getEndTotalprice());
        lqw.eq(bo.getTotalPricea() != null, HhywEmpcontractsaccept::getTotalPricea, bo.getTotalPricea());
        lqw.eq(bo.getTotalQuantity() != null, HhywEmpcontractsaccept::getTotalQuantity, bo.getTotalQuantity());
        lqw.eq(bo.getFeeType() != null, HhywEmpcontractsaccept::getFeeType, bo.getFeeType());
//        lqw.eq(bo.getFeeRate() != null, HhywEmpcontractsaccept::getFeeRate, bo.getFeeRate());
        lqw.between(bo.getBeginFeerate() != null && bo.getEndFeerate() != null, HhywEmpcontractsaccept::getFeeRate, bo.getBeginFeerate(), bo.getEndFeerate());
        lqw.eq(bo.getFee() != null, HhywEmpcontractsaccept::getFee, bo.getFee());
//        lqw.eq(bo.getBzRate() != null, HhywEmpcontractsaccept::getBzRate, bo.getBzRate());
        lqw.between(bo.getBeginBzrate() != null && bo.getEndBzrate() != null, HhywEmpcontractsaccept::getBzRate, bo.getBeginBzrate(), bo.getEndBzrate());

        lqw.eq(bo.getSaleperSon() != null, HhywEmpcontractsaccept::getSaleperSon, bo.getSaleperSon());
        lqw.eq(bo.getEmpId() != null, HhywEmpcontractsaccept::getEmpId, bo.getEmpId());
      //  lqw.eq(bo.getOrderDate() != null, HhywEmpcontractsaccept::getOrderDate, bo.getOrderDate());
//        lqw.between(bo.getBeginOrderDate() != null && bo.getEndOrderDate() != null, HhywEmpcontractsaccept::getOrderDate, bo.getBeginOrderDate(), bo.getEndOrderDate());
        Object beginOrderDateObj = params.get("beginOrderDate");
        Object endOrderDateObj = params.get("endOrderDate");

        if (beginOrderDateObj != null && endOrderDateObj != null) {
            Date beginOrderDate = DateUtil.parse(beginOrderDateObj.toString(), "yyyy-MM-dd HH:mm:ss");
            Date endOrderDate = DateUtil.parse(endOrderDateObj.toString(), "yyyy-MM-dd HH:mm:ss");

            lqw.between(HhywEmpcontractsaccept::getOrderDate, beginOrderDate, endOrderDate);
        }
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), HhywEmpcontractsaccept::getStatus, bo.getStatus());
        lqw.eq(bo.getKzFlag() != null, HhywEmpcontractsaccept::getKzFlag, bo.getKzFlag());
        lqw.eq(bo.getDdFlag() != null, HhywEmpcontractsaccept::getDdFlag, bo.getDdFlag());
        lqw.eq(bo.getRkFlag() != null, HhywEmpcontractsaccept::getRkFlag, bo.getRkFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getReMark()), HhywEmpcontractsaccept::getReMark, bo.getReMark());
        lqw.eq(bo.getRkQuantity() != null, HhywEmpcontractsaccept::getRkQuantity, bo.getRkQuantity());
        lqw.eq(bo.getRkAmount() != null, HhywEmpcontractsaccept::getRkAmount, bo.getRkAmount());
        lqw.eq(bo.getSysDate() != null, HhywEmpcontractsaccept::getSysDate, bo.getSysDate());
        lqw.eq(StringUtils.isNotBlank(bo.getPartialshipMent()), HhywEmpcontractsaccept::getPartialshipMent, bo.getPartialshipMent());
        lqw.eq(StringUtils.isNotBlank(bo.getTranshipMent()), HhywEmpcontractsaccept::getTranshipMent, bo.getTranshipMent());
        lqw.eq(bo.getSubmitFlag() != null, HhywEmpcontractsaccept::getSubmitFlag, bo.getSubmitFlag());
//        lqw.eq(bo.getSubmitTime() != null, HhywEmpcontractsaccept::getSubmitTime, bo.getSubmitTime());

        // 受理 vs 申请 视图逻辑判断
        String viewType = Convert.toStr(params.get("viewType"));

        if ("accept".equals(viewType)) {
            // 受理视图：仅查提交状态为 1
            lqw.eq(HhywEmpcontractsaccept::getSubmitFlag, 1);

            // 只在明确传了 begin + end 提交时间时，才添加 submitTime 条件
            Object beginSubmitTimeObj = params.get("beginSubmitTime");
            Object endSubmitTimeObj = params.get("endSubmitTime");

            if (beginSubmitTimeObj != null && endSubmitTimeObj != null) {
                Date beginSubmit = DateUtil.parse(beginSubmitTimeObj.toString(), "yyyy-MM-dd HH:mm:ss");
                Date endSubmit = DateUtil.parse(endSubmitTimeObj.toString(), "yyyy-MM-dd HH:mm:ss");
                lqw.between(HhywEmpcontractsaccept::getSubmitTime, beginSubmit, endSubmit);
            } else if (bo.getSubmitTime() != null) {
                lqw.eq(HhywEmpcontractsaccept::getSubmitTime, bo.getSubmitTime());
            }
        } else {
            Object beginSubmitTimeObj = params.get("beginSubmitTime");
            Object endSubmitTimeObj = params.get("endSubmitTime");

            boolean hasSubmitTimeRange = beginSubmitTimeObj != null && endSubmitTimeObj != null;
            boolean hasSubmitFlag = bo.getSubmitFlag() != null;

            if (hasSubmitFlag) {
                lqw.eq(HhywEmpcontractsaccept::getSubmitFlag, bo.getSubmitFlag());
            }

            if (hasSubmitTimeRange) {
                Date beginSubmit = DateUtil.parse(beginSubmitTimeObj.toString(), "yyyy-MM-dd HH:mm:ss");
                Date endSubmit = DateUtil.parse(endSubmitTimeObj.toString(), "yyyy-MM-dd HH:mm:ss");
                lqw.between(HhywEmpcontractsaccept::getSubmitTime, beginSubmit, endSubmit);
            } else if (!hasSubmitFlag) {
                //  用户未传 submitFlag/submitTime，默认查 “未提交 + 近一月提交”
                Date now = new Date();
                Date oneMonthAgo = DateUtil.offsetMonth(now, -1);


                lqw.and(wrapper -> wrapper
                    .between(HhywEmpcontractsaccept::getSubmitTime, oneMonthAgo, now)
                    .or()
                    .isNull(HhywEmpcontractsaccept::getSubmitTime)
                );
            } else if (bo.getSubmitTime() != null) {
                lqw.eq(HhywEmpcontractsaccept::getSubmitTime, bo.getSubmitTime());
            }
        }
        // 处理 受理状态
        String acceptStatus = convertAcceptStatus(bo.getAcceptStatusCode());
        if (acceptStatus != null) {
            lqw.eq(HhywEmpcontractsaccept::getAcceptStatus, acceptStatus);
        }
//        lqw.apply("tenant_id = {0}", tenantId);
        return lqw;
    }

    /**
     * 新增进口订单受理申请受理
     *
     * @param bo 进口订单受理申请受理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywEmpcontractsacceptBo bo) {
        HhywEmpcontractsaccept add = MapstructUtils.convert(bo, HhywEmpcontractsaccept.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEmpOrderSid(add.getEmpOrderSid());
        }
        return flag;
    }

    /**
     * 修改进口订单受理申请受理
     *
     * @param bo 进口订单受理申请受理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywEmpcontractsacceptBo bo) {
        HhywEmpcontractsaccept update = MapstructUtils.convert(bo, HhywEmpcontractsaccept.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywEmpcontractsaccept entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进口订单受理申请受理信息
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
     * @param HhywEmpcontractsacceptBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywEmpcontractsacceptBo> HhywEmpcontractsacceptBos) {
        List<HhywEmpcontractsaccept> HhywEmpcontractsaccepts = BeanUtil.copyToList(HhywEmpcontractsacceptBos, HhywEmpcontractsaccept.class);
        return baseMapper.saveBatchCom(HhywEmpcontractsaccepts);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywEmpcontractsacceptBo add(JSONObject param, boolean b) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 保存时候判断 订单号是否重 Orderno
        HhywEmpcontractsacceptBo contractsacceptBo = BeanUtil.toBean(param.get("Impcontracts"), HhywEmpcontractsacceptBo.class);
        //调用获取返回编号
//        impcontractsBo.setOrderno(genOrderNo());
        if (StrUtil.isNotBlank(contractsacceptBo.getEmpOrderNo())) {
            LambdaQueryWrapper<HhywEmpcontractsaccept> lqwcheck = Wrappers.lambdaQuery(HhywEmpcontractsaccept.class);
            lqwcheck.eq(HhywEmpcontractsaccept::getEmpOrderNo, contractsacceptBo.getEmpOrderNo());
            long count = Db.count(lqwcheck);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复订单号");
            }
        }
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        // ===============================
        String employeeNo = baseMapper.selectEmpNoByEmployeeId(contractsacceptBo.getEmployeeId());
        if (StrUtil.isBlank(employeeNo)) {
            throw new ServiceException("未查询到合作方编码 employeeNo");
        }
        // ===============================
        String today = DateUtil.format(DateUtil.date(), "yyyyMMdd");
        String serialPrefix = employeeNo + today;

        LambdaQueryWrapper<HhywEmpcontractsaccept> serialLqw =
            Wrappers.lambdaQuery(HhywEmpcontractsaccept.class)
                .likeRight(HhywEmpcontractsaccept::getSerialNo, serialPrefix);

        long serialCount = baseMapper.selectCount(serialLqw);
        String serialSuffix = String.format("%02d", serialCount + 1);

        contractsacceptBo.setSerialNo(serialPrefix + serialSuffix);
        String serialNo = serialPrefix + serialSuffix;
        contractsacceptBo.setSerialNo(serialNo);
        //添加主表数据
        contractsacceptBo.setEmpId(loginUser.getEmployeeid());
        this.insertByBo(contractsacceptBo);

        LambdaQueryWrapper<HhywEmpcontractsaccept> wrapper = Wrappers.lambdaQuery(HhywEmpcontractsaccept.class)
            .eq(HhywEmpcontractsaccept::getSerialNo, contractsacceptBo.getSerialNo()); // 保证唯一
        HhywEmpcontractsaccept inserted = baseMapper.selectOne(wrapper);
        if (inserted != null) {
            contractsacceptBo.setEmpOrderSid(inserted.getEmpOrderSid());
        } else {
            throw new ServiceException("主表插入成功但未获取主键");
        }
        Long empOrderSid = inserted.getEmpOrderSid();

        List<HhywEmpcontractmBo> Empcontractms = BeanUtil.copyToList(param.getJSONObject("Impcontractm").getJSONArray("insertRecords"), HhywEmpcontractmBo.class);
        for (HhywEmpcontractmBo item : Empcontractms) {
            item.setSerialNo(serialNo);
            item.setEmpOrdersId(empOrderSid);
        }
        //        if (CollUtil.isNotEmpty(impcontractmBos)) {
//            ieInvoicemService.computeTotal(ieInvoicembos, Convert.toDouble(ieInvoicesBo.getExchRate()));
//        }



        HhywEmpcontactinfoBo gongsi = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("B"), HhywEmpcontactinfoBo.class);
        gongsi.setControla("B");
        gongsi.setTenantId(loginUser.getTenantId());

        HhywEmpcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("C"), HhywEmpcontactinfoBo.class);
        kehu.setControla("C");
        kehu.setTenantId(loginUser.getTenantId());
        gongsi.setEmpOrderSid(empOrderSid);
        kehu.setEmpOrderSid(empOrderSid);
//        List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("insertRecords"), IeInvoiceAttach1Bo.class);


//        // TODO 判断内外部用户 内部用户要添加单据号
//        kehu.setOrderno(impcontractsBo.getOrderno());
//        gongsi.setOrderno(impcontractsBo.getOrderno());

//        CollUtil.map(impcontractmBos, obj -> {
//            obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
//            return obj;
//        }, false);


//        Long i = Convert.toLong(contractsacceptBo.getEmpOrderSid());
//        kehu.setEmpOrderSid(Long.valueOf(i));
//        kehu.setContinfoid(1L);
//        gongsi.setEmpOrderSid(Long.valueOf(i));
//        gongsi.setContinfoid(1L);

        //添加联系方式
        ArrayList<HhywEmpcontactinfoBo> EmpcontactinfoBos = CollUtil.newArrayList(kehu, gongsi);
        iHhywEmpcontactinfoService.insertBatch(EmpcontactinfoBos);

        //添加扩展数据
//        BigDecimal insuramount = NumberUtil.mul(ieInvoicesBo.getTotalPrice(), NumberUtil.add(1.00, NumberUtil.div(ieInvoices1.getInsurPlus(), 100.00)));
//        ieInvoices1.setInsurAmount(insuramount);
//        ieInvoices1.setUniqueid(intInvsid);

        //添加商品明细
        if (CollUtil.isNotEmpty(Empcontractms)) {
            for (HhywEmpcontractmBo item : Empcontractms) {
                item.setEmpOrdersId(empOrderSid); // 关键
                item.setTenantId(loginUser.getTenantId());
                item.setSerialNo(serialNo); // 可选：序列号
            }

            // 3. 批量插入子表
            iHhywEmpcontractmService.insertBatch(Empcontractms);
        } else {
            throw new ServiceException("商品明细不能为空，不允许添加");
        }


        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(contractsacceptBo.getEmpOrderSid());
                obj.setObjno(contractsacceptBo.getEmpOrderNo());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        return contractsacceptBo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int edit(JSONObject param) {
        HhywEmpcontractsacceptBo EmpcontractsacceptBo = BeanUtil.toBean(param.get("Impcontracts"), HhywEmpcontractsacceptBo.class);
//        this.checkBfSave(param);
        //验证审批状态是否可以进行编辑 分为当前单据状态和对应结算单的状态

//        // 在此处添加商品明细非空校验
//        JSONObject EmpcontractmJson = param.getJSONObject("Impcontractm");
//        List<HhywEmpcontractmBo> insertRecords = new ArrayList<>();
//        List<HhywEmpcontractmBo> updateRecords = new ArrayList<>();
//
//        if (EmpcontractmJson != null) {
//            if (EmpcontractmJson.getJSONArray("insertRecords") != null) {
//                insertRecords = BeanUtil.copyToList(
//                    EmpcontractmJson.getJSONArray("insertRecords"),
//                    HhywEmpcontractmBo.class);
//            }
//            if (EmpcontractmJson.getJSONArray("updateRecords") != null) {
//                updateRecords = BeanUtil.copyToList(
//                    EmpcontractmJson.getJSONArray("updateRecords"),
//                    HhywEmpcontractmBo.class);
//            }
//        }
//
//        //  修复逻辑：只有当三者都为空时才报错
//        if (CollUtil.isEmpty(insertRecords) && CollUtil.isEmpty(updateRecords)) {
//            JSONArray allRecords = EmpcontractmJson != null ? EmpcontractmJson.getJSONArray("allRecords") : null;
//            if (CollUtil.isNotEmpty(allRecords)) {
//                // 直接用 allRecords 作为更新集合
//                updateRecords = BeanUtil.copyToList(allRecords, HhywEmpcontractmBo.class);
//            } else {
//                throw new ServiceException("商品明细不能为空，不允许修改");
//            }
//        }
//
////  把 updateRecords 写回 param，保证后续 updateItemData 能拿到
//        if (EmpcontractmJson != null) {
//            EmpcontractmJson.put("updateRecords", updateRecords);
//            param.put("Impcontractm", EmpcontractmJson);
//        }

        HhywEmpcontractsaccept oldEmpcontracts = baseMapper.selectOne(
            new LambdaQueryWrapper<HhywEmpcontractsaccept>()
                .eq(HhywEmpcontractsaccept::getEmpOrderSid, EmpcontractsacceptBo.getEmpOrderSid())
        );
        if ("已受理".equals(oldEmpcontracts.getAcceptStatus())) {
            throw new ServiceException("该申请已受理成功，不允许修改");
        }
        // 商品明细处理
        JSONObject EmpcontractmJson = param.getJSONObject("Impcontractm");
        List<HhywEmpcontractmBo> insertRecords = new ArrayList<>();
        List<HhywEmpcontractmBo> updateRecords = new ArrayList<>();

// 如果前端没有传 Impcontractm，说明不改商品，直接写空的 updateRecords 回去
        if (EmpcontractmJson == null) {
            param.put("Impcontractm", new JSONObject().set("updateRecords", updateRecords));
        } else {
            // insertRecords
            JSONArray insertArr = EmpcontractmJson.getJSONArray("insertRecords");
            if (CollUtil.isNotEmpty(insertArr)) {
                insertRecords = BeanUtil.copyToList(insertArr, HhywEmpcontractmBo.class);
            }

            // updateRecords
            JSONArray updateArr = EmpcontractmJson.getJSONArray("updateRecords");
            if (CollUtil.isNotEmpty(updateArr)) {
                updateRecords = BeanUtil.copyToList(updateArr, HhywEmpcontractmBo.class);
            }

            // fallback: allRecords
            if (CollUtil.isEmpty(insertRecords) && CollUtil.isEmpty(updateRecords)) {
                JSONArray allArr = EmpcontractmJson.getJSONArray("allRecords");
                if (CollUtil.isNotEmpty(allArr)) {
                    updateRecords = BeanUtil.copyToList(allArr, HhywEmpcontractmBo.class);
                } else {
                    // 明确不改商品明细，允许继续执行
                    updateRecords = new ArrayList<>();
                }
            }

            // 写回 updateRecords（即便是空的也要写回，避免后面取不到）
            EmpcontractmJson.put("updateRecords", updateRecords);
            param.put("Impcontractm", EmpcontractmJson);
        }

//        // 查询原始主表记录
//        HhywEmpcontractsaccept oldEmpcontracts = baseMapper.selectOne(
//            new LambdaQueryWrapper<HhywEmpcontractsaccept>()
//                .eq(HhywEmpcontractsaccept::getEmpOrderSid, EmpcontractsacceptBo.getEmpOrderSid())
//        );
        //HhywEmpcontractsaccept oldEmpcontracts = baseMapper.selectOne(new LambdaQueryWrapper<>(HhywEmpcontractsaccept.class).eq(HhywEmpcontractsaccept::getEmpOrderSid,EmpcontractsacceptBo.getEmpOrderSid()));
        /*CommTools.clearStrBlankone(oldImpcontracts);
        commFuncService.checkEditByAuditstatus(oldImpcontracts.getAuditstatus());
        this.checkJiesuanauditstatus(oldieInvoices.getInvoiceNo());*/

        //更新联系信息
        HhywEmpcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("C"), HhywEmpcontactinfoBo.class);
        HhywEmpcontactinfoBo gongsi = BeanUtil.toBean(param.getJSONObject("Impcontactinfo").getJSONObject("B"), HhywEmpcontactinfoBo.class);

        ArrayList<HhywEmpcontactinfoBo> EmpcontactinfoBos = CollUtil.newArrayList(BeanUtil.toBean(kehu, HhywEmpcontactinfoBo.class), BeanUtil.toBean(gongsi, HhywEmpcontactinfoBo.class));

        iHhywEmpcontactinfoService.updateList(EmpcontactinfoBos);
        iHhywEmpcontractmService.updateItemData(param, EmpcontractsacceptBo, oldEmpcontracts);
        //附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(EmpcontractsacceptBo.getEmpOrderSid());
                obj.setObjno(EmpcontractsacceptBo.getEmpOrderNo());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }

        HhywEmpcontractsaccept ieInvoices = BeanUtil.toBean(EmpcontractsacceptBo, HhywEmpcontractsaccept.class);
        ieInvoices.setSubmitFlag(0);
        ieInvoices.setAcceptStatus("未受理");
        this.update(ieInvoices);

        return 1;
    }

    @Override
    public int update(HhywEmpcontractsaccept bo) {
        UpdateWrapper<HhywEmpcontractsaccept> qw = new UpdateWrapper<>();
        qw.eq("empOrderSid", bo.getEmpOrderSid());
        return baseMapper.update(bo, qw);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(Long[] empOrderSids, Long employeeid) {
        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<HhywEmpcontractsaccept> lqw = Wrappers.lambdaQuery(HhywEmpcontractsaccept.class);
        lqw.in(HhywEmpcontractsaccept::getEmpOrderSid, empOrderSids);
        List<HhywEmpcontractsaccept> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                HhywEmpcontractsaccept Empcontracts = list.get(i);
                CommTools.clearStrBlankone(Empcontracts);
                if (ObjectUtil.notEqual(Empcontracts.getEmpId(),employeeid)) {//制单人
                    throw new ServiceException("不能删除他人的单据");
                }
//                if (ObjectUtil.notEqual(impcontracts.getAuditstatus(),"D")){
//                    throw new ServiceException(impcontracts.getOrderno()+"该出口单证不可删除");
//                }
            }


        }else{
            throw new ServiceException("没有找到对应的单据");
        }

        iHhywEmpcontractmService.removeallByEmpordersids(empOrderSids);
        iHhywEmpcontactinfoService.removeallByEmpordersids(empOrderSids);
        String[] invoiceNos = Arrays.stream(empOrderSids)
            .map(String::valueOf)
            .toArray(String[]::new);
        ieFilesuploadService.removeallByinvoiceNos(invoiceNos);
        this.removeallByImpordersids(empOrderSids);
    }



    @Override
    public int removeallByImpordersids(Long[] empOrderSids) {
        QueryWrapper<HhywEmpcontractsaccept> qw = new QueryWrapper<>();
        qw.in("empOrderSid", Convert.toList(empOrderSids));
        return baseMapper.delete(qw);
    }

    @Override
    public TableDataInfo<HhywEmpcontractsacceptVo> getEmpcontractsList(int userid, HhywEmpcontractsacceptBo bo, PageQuery pageQuery) {
        String objectno = HhywConstant.SM14;
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "hhyw_empcontractsaccept.employeeid", "hhyw_empcontractsaccept.empid");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();




        LambdaQueryWrapper<HhywEmpcontractsaccept> EmpcontractsLambdaQueryWrapper = buildQueryWrapper(bo);


        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
           // sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());
            EmpcontractsLambdaQueryWrapper.eq(HhywEmpcontractsaccept::getEmployeeId, loginUser.getEmployeeid());
        }

        if (StrUtil.isNotBlank(EmpcontractsLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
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
        Page<Long> idPageResult = baseMapper.selectEmpordersidPage(idPage, whereOr, EmpcontractsLambdaQueryWrapper);

        List<Long> idList = idPageResult.getRecords();

        if (CollUtil.isEmpty(idList)) {
            return TableDataInfo.build();
        }


        List<HhywEmpcontractsacceptVo> voList = baseMapper.selectVoListByIds(idList,EmpcontractsLambdaQueryWrapper);

        Page<HhywEmpcontractsacceptVo> voPage = new Page<>();
        voPage.setTotal(idPageResult.getTotal());
        voPage.setSize(idPageResult.getSize());
        voPage.setCurrent(idPageResult.getCurrent());
        voPage.setRecords(voList);

        CommTools.clearStrBlank(voPage.getRecords());

        return TableDataInfo.build(voPage);
    }

    @Override
    public HhywEmpcontractsacceptVo selectDetail(Long empOrderSid) {
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        return baseMapper.selectDetail(empOrderSid, tenantId);
    }

    /**
     * 提交
     * @param empOrderSid
     * @param employeeid
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitApply(Long empOrderSid, Long employeeid) {
        LambdaUpdateWrapper<HhywEmpcontractsaccept> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(HhywEmpcontractsaccept::getEmpOrderSid, empOrderSid)
            .set(HhywEmpcontractsaccept::getSubmitTime, new Date())
            .set(HhywEmpcontractsaccept::getSubmitFlag, 1);
        this.update(updateWrapper);
    }

    /**
     * 取消提交
     * @param empOrderSid
     * @param employeeid
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelSubmit(Long empOrderSid, Long employeeid) {
        LambdaUpdateWrapper<HhywEmpcontractsaccept> updateWrapper = Wrappers.<HhywEmpcontractsaccept>lambdaUpdate()
            .eq(HhywEmpcontractsaccept::getEmpOrderSid, empOrderSid)
            .set(HhywEmpcontractsaccept::getSubmitFlag, 0)
            .set(HhywEmpcontractsaccept::getSubmitTime, null);
        this.update(updateWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void returnApply(Long empOrderSid, String returnReason, Long employeeId) {
        // 1. 查询受理申请
        HhywEmpcontractsaccept accept = this.getById(empOrderSid);
        if (accept == null) {
            throw new ServiceException("受理申请不存在");
        }

        // 2. 状态校验
        if ("已受理".equals(accept.getAcceptStatus())) {
            throw new ServiceException("该申请已受理，不能重复操作");
        }
        if ("退回".equals(accept.getAcceptStatus()) || "不予受理".equals(accept.getAcceptStatus())) {
            throw new ServiceException("该申请已被退回或不予受理");
        }
        LambdaUpdateWrapper<HhywEmpcontractsaccept> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(HhywEmpcontractsaccept::getEmpOrderSid, empOrderSid)
            .set(HhywEmpcontractsaccept::getAcceptStatus, "退回")
            .set(HhywEmpcontractsaccept::getAcceptDate, DateUtil.date())
            .set(HhywEmpcontractsaccept::getRejectReason, returnReason);
        this.update(updateWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void rejectApply(Long empOrderSid, String rejectReason, Long employeeId) {
        // 1. 查询受理申请
        HhywEmpcontractsaccept accept = this.getById(empOrderSid);
        if (accept == null) {
            throw new ServiceException("受理申请不存在");
        }

        // 2. 状态校验
        if ("已受理".equals(accept.getAcceptStatus())) {
            throw new ServiceException("该申请已受理，不能重复操作");
        }
        if ("退回".equals(accept.getAcceptStatus()) || "不予受理".equals(accept.getAcceptStatus())) {
            throw new ServiceException("该申请已被退回或不予受理");
        }
        LambdaUpdateWrapper<HhywEmpcontractsaccept> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(HhywEmpcontractsaccept::getEmpOrderSid, empOrderSid)
            .set(HhywEmpcontractsaccept::getAcceptStatus, "不予受理")
            .set(HhywEmpcontractsaccept::getAcceptDate, DateUtil.date())
            .set(HhywEmpcontractsaccept::getRejectReason, rejectReason);
        this.update(updateWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> acceptApply(Long empOrderSid, Long employeeid) {
        // 1. 查询受理申请
        HhywEmpcontractsaccept accept = this.getById(empOrderSid);
        if (accept == null) {
            throw new ServiceException("受理申请不存在");
        }

        // 2. 状态校验
        if ("已受理".equals(accept.getAcceptStatus())) {
            throw new ServiceException("该申请已受理，不能重复操作");
        }
        if ("退回".equals(accept.getAcceptStatus()) || "不予受理".equals(accept.getAcceptStatus())) {
            throw new ServiceException("该申请已被退回或不予受理");
        }

        // 3. 更新状态
        this.lambdaUpdate()
            .eq(HhywEmpcontractsaccept::getEmpOrderSid, empOrderSid)
            .set(HhywEmpcontractsaccept::getAcceptStatus, "已受理")
            .set(HhywEmpcontractsaccept::getAcceptDate, DateUtil.date())
            .update();

        // 4. 返回受理成功
        Map<String, Object> result = new HashMap<>();
        result.put("status", "success");
        result.put("message", "受理成功");
        result.put("empOrderSid", empOrderSid);

        return result;
    }



    private String convertAcceptStatus(Integer code) {
        if (code == null) return null;
        return switch (code) {
            case 1 -> "待受理";
            case 2 -> "已受理";
            case 3 -> "退回";
            case 4 -> "不予受理";
            default -> null; // 0表示“所有”，等同于不筛选
        };
    }


    /**
     * 检查当前用户是否可以获取信息
     *
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, String> map) {


        String empordersid = Convert.toStr(map.get("empordersid"));
        if (ObjectUtil.isNull(empordersid)) {
            throw new ServiceException("请输入正确的发票号");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywEmpcontractsacceptBo bo = new HhywEmpcontractsacceptBo();
        bo.setEmpOrderSid(Convert.toLong(empordersid));

        TableDataInfo<HhywEmpcontractsacceptVo> res = this.getEmpcontractsList(Convert.toInt(loginUser.getEmployeeid()), bo, pageQuery);

        if (res.getTotal() != 1) {
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    @Override
    public HhywEmpcontractsaccept getById(Long empOrderSid) {
        HhywEmpcontractsaccept accept = baseMapper.selectById(empOrderSid);
        if (accept == null) {
            throw new ServiceException("未找到受理申请记录");
        }
        return accept;
    }

}
