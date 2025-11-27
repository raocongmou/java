package org.dromara.system.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.validation.constraints.NotNull;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.*;
import org.dromara.system.domain.condition.IePoInvNetCondition;
import org.dromara.system.domain.form.ErpIePoInvFo;
import org.dromara.system.domain.form.ErpIePoInvm2Vo;
import org.dromara.system.domain.form.IePoInvNetClaimDto;
import org.dromara.system.domain.vo.IePoInvNetClaimVo;
import org.dromara.system.domain.vo.IePoInvNetVo;
import org.dromara.system.enums.ErpIePoInvNetConstant;
import org.dromara.system.service.impl.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class ErpIePoInvNetService {

    private final static Logger logger = LoggerFactory.getLogger(ErpIePoInvNetService.class);

    private final static String OBJECT_NO = "PI03";
    private final IePoInvNetServiceImpl mainServiceImpl;
    private final IePoInvmNetServiceImpl detailServiceImpl;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final IeVendorsServiceImpl ieVendorsServiceImpl;
    private final HrDepartmentxServiceImpl hrDepartmentxServiceImpl;
    private final HrEmployeexServiceImpl employeexServiceImpl;
    private final ErpEnumDataService erpEnumDataService;

    public ErpIePoInvNetService(IePoInvNetServiceImpl mainServiceImpl, IePoInvmNetServiceImpl detailServiceImpl, CommFuncServiceImpl commFuncServiceImpl, IeVendorsServiceImpl ieVendorsServiceImpl, HrDepartmentxServiceImpl hrDepartmentxServiceImpl, HrEmployeexServiceImpl employeexServiceImpl, ErpEnumDataService erpEnumDataService) {
        this.mainServiceImpl = mainServiceImpl;
        this.detailServiceImpl = detailServiceImpl;
        this.commFuncServiceImpl = commFuncServiceImpl;
        this.ieVendorsServiceImpl = ieVendorsServiceImpl;
        this.hrDepartmentxServiceImpl = hrDepartmentxServiceImpl;
        this.employeexServiceImpl = employeexServiceImpl;
        this.erpEnumDataService = erpEnumDataService;
    }

    public TableDataInfo<IePoInvNetVo> queryPageList(IePoInvNetCondition iePoInvNetCondition) {
        String dataShareSql = getDataShareSql(iePoInvNetCondition.getUserId());
        iePoInvNetCondition.setDataShareStr(dataShareSql);
        String initStr = commFuncServiceImpl.getIniQuerySyntax1(OBJECT_NO, "Q");
        if (iePoInvNetCondition.querySql()) {
            initStr = "";
        }
        iePoInvNetCondition.convertParam();
        iePoInvNetCondition.setSqlInitStr(initStr);
        logger.info("查询进项发票的条件参数={}", iePoInvNetCondition);
        Page<IePoInvNetVo> page = mainServiceImpl.selectPageList(iePoInvNetCondition);
        return TableDataInfo.build(page);
    }

    /**
     * 获取 数据权限分享sql
     *
     * @param userId
     * @return
     */
    private String getDataShareSql(Long userId) {
        int i = userId.intValue();
        String dataShareSql = commFuncServiceImpl.getDatashareSyntax(OBJECT_NO, i, "ie_po_inv_net.empno", "ie_po_inv_net.empno");
        logger.info("进项发票列表获取，数据权限分享Sql={}", dataShareSql);
        return dataShareSql;
    }

    public ErpIePoInvFo detail(@NotNull(message = "主键不能为空") Long pkid, Long userId) {
        String dataShareSql = getDataShareSql(userId);
        IePoInvNet iePoInvNet = mainServiceImpl.selectByPkId(pkid, dataShareSql);
        if (Objects.isNull(iePoInvNet)) {
            throw new ServiceException("当前用户不可查看对应的进项发票!");
        }
        String poInvoiceCode = iePoInvNet.getPoInvoiceCode();
        String poInvoiceNo = iePoInvNet.getPoInvoiceNo();
        List<IePoInvmNet> iePoInvmNets = detailServiceImpl.selectByCodeNo(poInvoiceCode, poInvoiceNo);

        ErpIePoInvFo bean = BeanUtil.toBean(iePoInvNet, ErpIePoInvFo.class);
        bean.setItems(iePoInvmNets);
        if (StringUtils.isNotEmpty(iePoInvNet.getEmployeeNo())) {
            HrDepartmentx byId = hrDepartmentxServiceImpl.getById(bean.getOrgNo());
            bean.setOrgNo(byId.getDeptname());
            HrEmployeex hrEmployeex = employeexServiceImpl.getById(bean.getEmpNo());
            bean.setEmpNo(hrEmployeex.getEmployeename());
            hrEmployeex = employeexServiceImpl.getById(bean.getEmployeeNo());
            bean.setEmployeeNo(hrEmployeex.getEmployeename());
        }
        bean.setWsJe(bean.getAmount().subtract(bean.getAmountTax()));
        bean.setAmountHx(bean.getAmtSeGx().add(bean.getAmtWsGx()));
        Long rzFlag = bean.getRzFlag();
        if (Objects.isNull(rzFlag)) {
            rzFlag = 0L;
        }
        bean.setRzFlagName(erpEnumDataService.getPoInvType(String.valueOf(rzFlag)));

        List<ErpIePoInvm2Vo> item2List = mainServiceImpl.selectItem2ByCodeNo(poInvoiceCode, poInvoiceNo);
        if (!CollectionUtils.isEmpty(item2List)){
            for (ErpIePoInvm2Vo erpIePoInvm2Vo : item2List) {

            }
        }
        bean.setItems2(item2List);
        return bean;
    }

    public List<IePoInvNetClaimVo> queryClaimPageList(IePoInvNetCondition iePoInvNetCondition) {
        String poInvoiceNo = iePoInvNetCondition.getPoInvoiceNo();
        if (StringUtils.isEmpty(poInvoiceNo) || poInvoiceNo.length() < 4) {
            throw new ServiceException("输入的发票号不得少于4位!");
        }
        String salerName = iePoInvNetCondition.getSalerName();
        String querySql = String.format("poinvno=%s;salername=%s", poInvoiceNo, salerName);
        return mainServiceImpl.queryClaimPageList(querySql);
    }

    public Map<String, String> querySalerName(IePoInvNetCondition iePoInvNetCondition) {
        String salerName = iePoInvNetCondition.getSalerName();
        if (StringUtils.isEmpty(salerName)) {
            throw new ServiceException("销售方的名称不可是空！");
        }
        String salerTaxNo = iePoInvNetCondition.getSalerTaxNo();
        if (StringUtils.isEmpty(salerTaxNo)) {
            throw new ServiceException("销售方的税号不可是空！");
        }
        return mainServiceImpl.selectSalerVendorInfo(salerName, salerTaxNo);
    }

    /***
     *  执行具体的核销
     * @param iePoInvNetCondition
     */
    public void doClaim(IePoInvNetClaimDto iePoInvNetCondition) {
        beforeDoClaimCheck(iePoInvNetCondition);
        doHandleClaim(iePoInvNetCondition);
    }

    private void doHandleClaim(IePoInvNetClaimDto iePoInvNetCondition) {
        IePoInvNet iePoInvNet = new ErpIePoInvFo();
        iePoInvNet.setOrgNo(String.valueOf(iePoInvNetCondition.getDeptId()));
        iePoInvNet.setEmployeeNo(String.valueOf(iePoInvNetCondition.getEmployeeId()));
        iePoInvNet.setEmpNo(String.valueOf(iePoInvNetCondition.getEmpId()));
        iePoInvNet.setFlagLy("0");
        iePoInvNet.setRlType(iePoInvNetCondition.getRlType());
        iePoInvNet.setErpInvClass(iePoInvNetCondition.getErpInvClass());
        iePoInvNet.setErpInvType(iePoInvNetCondition.getErpInvType());
        iePoInvNet.setSalerName1(iePoInvNetCondition.getSalerName());
        iePoInvNet.setSalerTaxNo(iePoInvNetCondition.getRlSalerTaxNo());
        iePoInvNet.setSalerVendorNo(iePoInvNetCondition.getVendorNo());
        iePoInvNet.setRlDatetime(DateUtils.getNowDate());

        for (Long invPkId : iePoInvNetCondition.getInvPkIdList()) {
            iePoInvNet.setPkId(invPkId);
            mainServiceImpl.updateClaimInfo(iePoInvNet);
//            update ie_po_inv_net set orgno =:ll_deptid,
//                rl_datetime = getdate(),
//                flag_ly =0,
//                salername1 = :ls_salername,
//                salertaxno = :ls_salertaxno,
//
//                saler_vendorno=:ls_vendorno,
//                empno =:gi_employeeid,
//                employeeno =:ll_employeeid,
//                rl_type = :ls_msg,
//                erpInvClass = :ls_erpInvClass,
//                erpInvType =:ls_erpInvType
//            where pkid = :ll_pkid;
        }

    }

    /**
     * 认领动作之前需要 的参数校验
     *
     * @param iePoInvNetClaimDto
     */
    private void beforeDoClaimCheck(IePoInvNetClaimDto iePoInvNetClaimDto) {
        List<Long> invPkIdList = iePoInvNetClaimDto.getInvPkIdList();
        if (CollectionUtils.isEmpty(invPkIdList)) {
            throw new ServiceException("认领进项发票，缺少发票主键列表的参数!请检查!");
        }
        Long deptId = iePoInvNetClaimDto.getDeptId();
        if (deptId <= 0L) {
            throw new ServiceException("部门ID不可是空！");
        }
        Long employeeId = iePoInvNetClaimDto.getEmployeeId();
        if (employeeId <= 0L) {
            throw new ServiceException("业务员ID不可是空！");
        }
        String erpInvType = iePoInvNetClaimDto.getErpInvType();
        if (!ErpIePoInvNetConstant.getPoErpInvType().contains(erpInvType)) {
            throw new ServiceException("错误的货物发票分类!");
        }
        String erpInvClass = iePoInvNetClaimDto.getErpInvClass();
        if (!ErpIePoInvNetConstant.getPoErpInvClass().contains(erpInvClass)) {
            throw new ServiceException("错误的货物发票分类!");
        }
        String vendorNo = iePoInvNetClaimDto.getVendorNo();
        if (StringUtils.isEmpty(vendorNo)) {
            throw new ServiceException("销售方的往来单位编号不可是空!");
        }
        String salerName = iePoInvNetClaimDto.getSalerName();
        if (StringUtils.isEmpty(salerName)) {
            throw new ServiceException("销售方的名称不可是空!");
        }
        IeVendors ieVendors = ieVendorsServiceImpl.selectByNameNo(vendorNo, salerName);
        if (Objects.isNull(ieVendors)) {
            throw new ServiceException(String.format("往来单位编号=【%s】,名称=【%s】的记录不存在!", vendorNo, salerName));
        }
        iePoInvNetClaimDto.setRlSalerTaxNo(ieVendors.getTaxno());
        for (int i = 0; i < invPkIdList.size(); i++) {
            Long pkId = invPkIdList.get(i);
            IePoInvNet iePoInvNet = mainServiceImpl.getById(pkId);
            if (iePoInvNet == null) {
                throw new ServiceException("主键为=" + pkId + "的进项发票不存在！");
            }
            String employeeNo = iePoInvNet.getEmployeeNo();
            String empNo = iePoInvNet.getEmpNo();
            if (!StringUtils.isAllEmpty(employeeNo, empNo)) {
                throw new ServiceException("主键为=" + pkId + "的进项发票已经认领!不可重复认领");
            }
        }

    }

    public void cancelClaim(IePoInvNetClaimDto iePoInvNetCondition) {
        List<Long> invPkIdList = iePoInvNetCondition.getInvPkIdList();
        if (CollectionUtils.isEmpty(invPkIdList)) {
            throw new ServiceException("未指定任何的进项发票，无法撤销!");
        }
        List<IePoInvNet> iePoInvNets = mainServiceImpl.selectByPkIdList(invPkIdList);
        if (invPkIdList.size() != iePoInvNets.size()) {
            throw new ServiceException("存在错误的进项发票ID,无法撤销!");
        }
        String userNo = String.valueOf(iePoInvNetCondition.getEmpId());
        for (IePoInvNet iePoInvNet : iePoInvNets) {
            String empNo = StringUtils.trimToEmpty(iePoInvNet.getEmpNo());
            if (!userNo.equals(empNo)) {
                throw new ServiceException("ID=" + iePoInvNet.getPkId() + "的进项记录，不是当前用户认领，无法撤销！");
            }
            String flagLy = StringUtils.trimToEmpty(iePoInvNet.getFlagLy());
            if (!"0".equals(flagLy) && !"".equals(flagLy)) {
                throw new ServiceException("ID=" + iePoInvNet.getPkId() + "的进项发票已经被核销,请先取消核销关系");
            }
        }
        mainServiceImpl.updateCancelClaimInfo(invPkIdList);


    }
}
