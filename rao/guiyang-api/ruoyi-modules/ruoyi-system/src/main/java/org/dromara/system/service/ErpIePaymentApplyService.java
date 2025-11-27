package org.dromara.system.service;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.condition.IePaymentCondition;
import org.dromara.system.domain.form.BaseDataEnum;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.proc.OrderNoStatusVo;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.enums.AuditStatusUtil;
import org.dromara.system.mapper.*;
import org.dromara.system.service.impl.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class ErpIePaymentApplyService {

    private final static Logger logger = LoggerFactory.getLogger(ErpIePaymentService.class);

    private final static String OBJECT_NO = "PM09";

    private final IIeFileprocessService ieFileprocessService;
    private final ErpEnumDataService erpEnumDataService;
    private final IePaymentsServiceImpl mainServiceImpl;
    private final IePaymentmServiceImpl detailServiceImpl;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final CommFuncMapper commFuncMapper;
    private final IeVendorsServiceImpl ieVendorsServiceImpl;
    private final IeInsurCoTServiceImpl ieInsurCoTServiceImpl;
    private final IeTable3xMapper ieTable3xMapper;
    private final IeTransportcotServiceImpl ieTransportcotServiceImpl;
    private final IeInvoicesMapper ieInvoicesMapper;
    private final HhywImpnoticsMapper hhywImpnoticsMapper;
    private final HhywFinancesummaryMapper hhywFinancesummaryMapper;
    private final ErpIeDocFilesService erpIeDocFilesService;
    private final HrDepartmentxServiceImpl hrDepartmentxServiceImpl;
    private final HrEmployeexServiceImpl hrEmployeexServiceImpl;
    private final IePaymentmMapper iePaymentmMapper;
    private final IePaymentsMapper iePaymentsMapper;

    public ErpIePaymentApplyService(IIeFileprocessService ieFileprocessService, ErpEnumDataService erpEnumDataService, IePaymentsServiceImpl mainServiceImpl, IePaymentmServiceImpl detailServiceImpl, CommFuncServiceImpl commFuncServiceImpl, CommFuncMapper commFuncMapper, IeVendorsServiceImpl ieVendorsServiceImpl, IeInsurCoTServiceImpl ieInsurCoTServiceImpl, IeTable3xMapper ieTable3xMapper, IeTransportcotServiceImpl ieTransportcotServiceImpl, IeInvoicesMapper ieInvoicesMapper, HhywImpnoticsMapper hhywImpnoticsMapper, HhywFinancesummaryMapper hhywFinancesummaryMapper, ErpIeDocFilesService erpIeDocFilesService, HrDepartmentxServiceImpl hrDepartmentxServiceImpl, HrEmployeexServiceImpl hrEmployeexServiceImpl, IePaymentmMapper iePaymentmMapper, IePaymentsMapper iePaymentsMapper) {
        this.ieFileprocessService = ieFileprocessService;
        this.erpEnumDataService = erpEnumDataService;
        this.mainServiceImpl = mainServiceImpl;
        this.detailServiceImpl = detailServiceImpl;
        this.commFuncServiceImpl = commFuncServiceImpl;
        this.commFuncMapper = commFuncMapper;
        this.ieVendorsServiceImpl = ieVendorsServiceImpl;
        this.ieInsurCoTServiceImpl = ieInsurCoTServiceImpl;
        this.ieTable3xMapper = ieTable3xMapper;
        this.ieTransportcotServiceImpl = ieTransportcotServiceImpl;
        this.ieInvoicesMapper = ieInvoicesMapper;
        this.hhywImpnoticsMapper = hhywImpnoticsMapper;
        this.hhywFinancesummaryMapper = hhywFinancesummaryMapper;
        this.erpIeDocFilesService = erpIeDocFilesService;
        this.hrDepartmentxServiceImpl = hrDepartmentxServiceImpl;
        this.hrEmployeexServiceImpl = hrEmployeexServiceImpl;
        this.iePaymentmMapper = iePaymentmMapper;
        this.iePaymentsMapper = iePaymentsMapper;
    }

    public TableDataInfo<IePaymentsVo> listPage(IePaymentCondition iePaymentCondition) {
        String dataShareSql = getDataShareSql(iePaymentCondition.getUserId());
        iePaymentCondition.setDataShareStr(dataShareSql);
        iePaymentCondition.setDataShareStr("1=1");
        Page<IePaymentsVo> pages = mainServiceImpl.selectPageList(iePaymentCondition);
        return TableDataInfo.build(pages);
    }

    /**
     * 详情
     *
     * @param payNo
     * @return
     */
    public ErpIePaymentFo detail(@NotNull(message = "付款单号不可为空!") String payNo, Integer userId) {

        String dataShareSql = "";
        if (!StpUtil.hasPermission("system:fileprocess:audit")) {
            dataShareSql = getDataShareSql(userId);
        }
        IePayments iePayments = mainServiceImpl.selectPay(payNo, dataShareSql);
        if (Objects.isNull(iePayments)) {
            throw new ServiceException("当前用户不可查询对应的付款单!");
        }
        List<IePaymentm> payItems = detailServiceImpl.selectByPayNo(payNo);
        ErpIePaymentFo bean = BeanUtil.toBean(iePayments, ErpIePaymentFo.class);
        convertMainDto(bean);
        for (IePaymentm payItem : payItems) {
            Long paymentMid = payItem.getPaymentMid();
            payItem.setvRowKey(paymentMid.toString());

            Long employeeId = payItem.getEmployeeId();
            HrEmployeex hrEmployeex = hrEmployeexServiceImpl.getById(employeeId);
            if (Objects.nonNull(hrEmployeex)) {
                payItem.setEmployeeName(hrEmployeex.getEmployeename());
            }

            Long deptId = payItem.getDeptId();
            HrDepartmentx hrDepartmentx = hrDepartmentxServiceImpl.getById(deptId);
            if (Objects.nonNull(hrDepartmentx)) {
                payItem.setDeptName(hrDepartmentx.getDeptname());
            }

        }
        bean.setItems(payItems);

        List<IeDocFiles> fileItems = erpIeDocFilesService.getFileItems(OBJECT_NO, payNo, 0L);
//        bean.getFile().setUpdateRecords(fileItems);
        bean.setFileItems(fileItems);
        return bean;
    }

    private void convertMainDto(ErpIePaymentFo bean) {
        Long employeeId = bean.getEmployeeId();
        HrEmployeex hrEmployeex = hrEmployeexServiceImpl.getById(employeeId);
        if (Objects.nonNull(hrEmployeex)) {
            bean.setEmployeeName(hrEmployeex.getEmployeename());
        }
        Long personId = bean.getPersonId();
        hrEmployeex = hrEmployeexServiceImpl.getById(personId);
        if (Objects.nonNull(hrEmployeex)) {
            bean.setPersonName(hrEmployeex.getEmployeename());
        }

        Long empid1 = bean.getEmpid1();
        hrEmployeex = hrEmployeexServiceImpl.getById(empid1);
        if (Objects.nonNull(hrEmployeex)) {
            bean.setEmpId1Name(hrEmployeex.getEmployeename());
        }
        Long deptId = bean.getDeptId();
        HrDepartmentx hrDepartmentx = hrDepartmentxServiceImpl.getById(deptId);
        if (Objects.nonNull(hrDepartmentx)) {
            bean.setDeptName(hrDepartmentx.getDeptname());
        }
        Long teamId = bean.getTeamId();
        QueryWrapper<IeTable3x> quer = new QueryWrapper<>();
        quer.eq("RefID", teamId).eq("RefObj", "TeamSet");
        IeTable3x ieTable3x = ieTable3xMapper.selectOne(quer);
        if (Objects.nonNull(ieTable3x)) {
            bean.setTeamName(ieTable3x.getRefValue());
        }


    }


    /**
     * 删除
     *
     * @param payNo
     * @return
     */
    public int delete(@NotEmpty(message = "主键不能为空") String payNo) {
        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        IePayments mainEntity = getMainEntity(payNo, userId);
        if (Objects.isNull(mainEntity)) {
            throw new ServiceException("当前用户没有权限删除对应的付款申请!");
        }
        Integer paymentType = mainEntity.getPaymentType();
        if (1 != paymentType) {

        }
//        String auditStatus = mainEntity.getAuditStatus();
//        if (!AuditStatusUtil.canDeleteOrder(auditStatus)) {
//            throw new ServiceException("该付款单曾经审批过或者正在发送过程中不能删除!!");
//        }
//        Integer accountant = mainEntity.getAccountant();
//        if (1 == accountant) {
//            throw new ServiceException("该付款通知单已经财务制证,不能删除!");
//        }
//        Integer accmen = mainEntity.getAccMen();
//        if (Objects.isNull(accmen) && accmen != 0) {
//            throw new ServiceException("该付款通知单已经财务开票,不能删除!");
//        }
//        String accStaut = mainEntity.getAccStaut();
//        if ("Y".equals(accStaut) || "D".equals(accStaut)) {
//            throw new ServiceException("该付款通知单财务审核同意,不能删除!");
//        }
//
//        List<OrderNoStatusVo> orderNoStatusVos = detailServiceImpl.selectItemJieSuanInvoice(payNo);
//        if (!CollectionUtils.isEmpty(orderNoStatusVos)) {
//            for (OrderNoStatusVo orderNoStatusVo : orderNoStatusVos) {
//                auditStatus = orderNoStatusVo.getAuditStatus();
//                if (auditStatus.contains("Y")) {
//                    throw new ServiceException("该付款通知单中的出口发票已结算，不能删除！");
//                }
//            }
//        }
//        orderNoStatusVos = mainServiceImpl.selectJieSuanByPayNo(payNo);
//        if (!CollectionUtils.isEmpty(orderNoStatusVos)) {
//            throw new ServiceException("结算单与该付款通知单有关联，不能删除！");
//        }
//        mainServiceImpl.removeById(payNo);
        return 1;
    }

    private IePayments getMainEntity(@NotEmpty(message = "主键不能为空") String payNo, Long userId) {
        String dataShareSql = getDataShareSql(userId.intValue());
        return mainServiceImpl.selectPay(payNo, dataShareSql);
    }

    /**
     * 新增一个付款单
     *
     * @param erpIePaymentFo
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public ErpIePaymentFo save(ErpIePaymentFo erpIePaymentFo) {
        checkBaseInfo(erpIePaymentFo);
        checkBaseItem(erpIePaymentFo, false);
        IePayments iePayments = mainServiceImpl.selectPayByPayNo(erpIePaymentFo.getPayNo());
        if (Objects.nonNull(iePayments)) {
            throw new ServiceException("当前付款单号已经存在,不可重复新增!");
        }
        iePayments = BeanUtil.copyProperties(erpIePaymentFo, IePayments.class);
        mainServiceImpl.save(iePayments);
        for (IePaymentm insertRecord : erpIePaymentFo.getPayment().getAllRecords()) {
            insertRecord.setModDate(DateUtils.getNowDate());
            insertRecord.setEmpId(erpIePaymentFo.getPersonId());
            insertRecord.setPaymentMid(null);
            insertRecord.setPayNo(iePayments.getPayNo());
            detailServiceImpl.save(insertRecord);
        }
        doSavePaymentFile(erpIePaymentFo);
        return erpIePaymentFo;
    }

    /**
     * 修改一个付款单
     *
     * @param fo
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public ErpIePaymentFo edit(ErpIePaymentFo fo) {
        String payNo = fo.getPayNo();
        Long personId = fo.getPersonId();
        IePayments mainEntity = getMainEntity(payNo, personId);
        if (Objects.isNull(mainEntity)) {
            throw new ServiceException("当前用户不可修改对应的业务单据!");
        }
        String auditStatus = mainEntity.getAuditStatus();
        boolean b = AuditStatusUtil.canEditOrder(auditStatus);
        if (!b) {
            throw new ServiceException("当前单据不可修改，审批状态=【" + AuditStatusUtil.getAuditStatuName(auditStatus) + "】");
        }
        checkBaseInfo(fo);
        checkBaseItem(fo, true);
        mainEntity = BeanUtil.copyProperties(fo, IePayments.class);
        mainServiceImpl.updateById(mainEntity);
        for (IePaymentm item : fo.getPayment().getAllRecords()) {
            Long paymentMid = item.getPaymentMid();
            item.setModDate(DateUtils.getNowDate());
            item.setEmpId(fo.getPersonId());
            if (Objects.isNull(paymentMid) || paymentMid <= 0) {
                item.setPaymentMid(null);
                item.setPayNo(fo.getPayNo());
                detailServiceImpl.save(item);
            } else {
                item.setPayNo(fo.getPayNo());
                detailServiceImpl.updateById(item);
            }
        }

        if (!CollectionUtils.isEmpty(fo.getPayment().getRemoveRecords())) {
            List<Long> collect = fo.getPayment().getRemoveRecords().stream().map(IePaymentm::getPaymentMid).collect(Collectors.toList());
            detailServiceImpl.removeBatchByIds(collect);
        }
        doSavePaymentFile(fo);
        return fo;
    }

    @Autowired
    private IeFilesuploadServiceImpl ieFilesuploadService;

    /**
     * 处理附件
     *
     * @param erpIePaymentFo
     */
    private void doSavePaymentFile(ErpIePaymentFo erpIePaymentFo) {
        String payNo = erpIePaymentFo.getPayNo();

        //修改为 贵阳的ftp模式，XSX  20250724
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(erpIePaymentFo.getFileftp().getJSONArray("insertRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(0L);
                obj.setObjno(payNo);
                obj.setObjectno(OBJECT_NO);
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(erpIePaymentFo.getFileftp().getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }

//        List<IeDocFiles> tepDocList = erpIePaymentFo.getFile().getInsertRecords();
//
//        if (!CollectionUtils.isEmpty(tepDocList)) {
//            for (IeDocFiles insertRecord : tepDocList) {
//                insertRecord.setObjid(0);
//                insertRecord.setObjectno(OBJECT_NO);
//                insertRecord.setObjno(payNo);
//                insertRecord.setInputdate(DateUtils.getNowDate());
//                erpIeDocFilesService.insertFile(insertRecord);
//            }
//        }
//        tepDocList = erpIePaymentFo.getFile().getUpdateRecords();
//        if (!CollectionUtils.isEmpty(tepDocList)) {
//            for (IeDocFiles insertRecord : tepDocList) {
//                insertRecord.setObjid(0);
//                insertRecord.setObjectno(OBJECT_NO);
//                insertRecord.setObjno(payNo);
//                insertRecord.setInputdate(DateUtils.getNowDate());
//                erpIeDocFilesService.updateFile(insertRecord);
//            }
//        }
//        tepDocList = erpIePaymentFo.getFile().getRemoveRecords();
//        if (!CollectionUtils.isEmpty(tepDocList)) {
//            List<Integer> collect = tepDocList.stream().map(IeDocFiles::getPkid).collect(Collectors.toList());
//            erpIeDocFilesService.deleteFileList(collect);
//        }

    }


    /**
     * 获取 数据权限分享sql
     *
     * @param userId
     * @return
     */
    private String getDataShareSql(Integer userId) {
        String dataShareSql = commFuncServiceImpl.getDatashareSyntax(OBJECT_NO, userId, "ie_payments.personid", "ie_payments.EmployeeId");
        logger.info("付款单列表获取，数据权限分享Sql={}", dataShareSql);
        return dataShareSql;
    }


    private void checkBaseInfo(ErpIePaymentFo erpIePaymentFo) {
        setMainDefault(erpIePaymentFo);
        // 校验基本的数据
        String payNo = erpIePaymentFo.getPayNo();
        if (StringUtils.isEmpty(payNo)) {
            throw new ServiceException("付款单号不可是空!");
        }
        Pattern pattern = Pattern.compile("[\"“”'‘’]");
        Matcher matcher = pattern.matcher(payNo);
        if (matcher.find()) {
            throw new ServiceException("付款单中不可包含引号！");
        }
        String coType = erpIePaymentFo.getCoType();
        if (StringUtils.isEmpty(coType)) {
            throw new ServiceException("往来公司类型不可是空!");
        }
        List<BaseDataEnum> payCoTypeList = erpEnumDataService.getPayCoTypeList();
        Set<String> collect = payCoTypeList.stream().map(BaseDataEnum::getCode).collect(Collectors.toSet());
        if (!collect.contains(coType)) {
            throw new ServiceException(String.format("错误的往来公司类型,范围值=【】", collect.toArray()));
        }
        String rcvCoName = erpIePaymentFo.getRcvCoName();
        if (StringUtils.isEmpty(rcvCoName)) {
            throw new ServiceException("往来公司号不可是空!");
        }
        String companyNo = erpIePaymentFo.getCompanyNo();
        // 其他
        if (coType.equals("O")) {
            if (!StringUtils.isEmpty(companyNo)) {
                throw new ServiceException("往来公司类型为其他公司,不可录入往来公司号!");
            }
        } else {
            checkMainCompanyInfo(erpIePaymentFo);
        }
        String currencyCode = erpIePaymentFo.getCurrencyCode();
        if (StringUtils.isEmpty(currencyCode)) {
            throw new ServiceException("币种不可是空!");
        }
        BigDecimal dueAmount = erpIePaymentFo.getDueAmount();
        BigDecimal exchRate = erpIePaymentFo.getExchRate();
        if (Objects.isNull(exchRate) || exchRate.compareTo(BigDecimal.ZERO) == 0) {
            throw new ServiceException("汇率不可为0！");
        }
        BigDecimal bigDecimal = dueAmount.multiply(exchRate).setScale(2, BigDecimal.ROUND_HALF_UP);
        erpIePaymentFo.setDueAmountS(bigDecimal);

        List<OrderNoStatusVo> orderNoStatusVos = mainServiceImpl.selectRiskManagement(erpIePaymentFo.getRcvCoName());
        if (!CollectionUtils.isEmpty(orderNoStatusVos)) {
            throw new ServiceException(String.format("收款单位(%s)存在未审核通过的风控单(%s)，请先处理!", rcvCoName, orderNoStatusVos.get(0).getOrderNo()));
        }
        orderNoStatusVos = mainServiceImpl.selectFactoryBlacklist(erpIePaymentFo.getRcvCoName());
        if (!CollectionUtils.isEmpty(orderNoStatusVos)) {
            throw new ServiceException(String.format("收款单位(%s)存在于工厂黑名单中,请先处理!", rcvCoName));
        }
        Long deptId = erpIePaymentFo.getDeptId();
        if (deptId == null || deptId == 0L) {
            throw new ServiceException("错误的部门ID,主表中的部门ID不可是空!");
        }
        Long teamId = erpIePaymentFo.getTeamId();
        if (teamId == null || teamId == 0L) {
            // throw new ServiceException("付款单的团队ID不可是空!");
            HrDepartmentx hrDepartmentx = hrDepartmentxServiceImpl.getById(deptId);
            if (Objects.isNull(hrDepartmentx)) {
                throw new ServiceException("错误的部门ID,没有对应的部门!");
            }
            Integer headerid = hrDepartmentx.getHeaderid();
            erpIePaymentFo.setTeamId(Long.valueOf(headerid));
        }
        Long employeeId = erpIePaymentFo.getEmployeeId();
        if (employeeId == null || employeeId == 0L) {
            throw new ServiceException("主表的业务员不可是空！");
        }
        HrEmployeex hrEmployeex = hrEmployeexServiceImpl.getById(employeeId);
        if (Objects.isNull(hrEmployeex)) {
            throw new ServiceException("错误的合作方ID,没有对应的记录");
        }
        String bankListNo = erpIePaymentFo.getBankListNo();
        if (StringUtils.isEmpty(bankListNo)) {
            erpIePaymentFo.setBankListNo(StringUtils.trim(hrEmployeex.getFirstname()));
        }
        if (StringUtils.isEmpty(erpIePaymentFo.getEmployeeNo())) {
            erpIePaymentFo.setEmployeeNo(StringUtils.trim(hrEmployeex.getEmployeeno()));
        }
        Long empid1 = erpIePaymentFo.getEmpid1();
        if (empid1 == null || empid1 == 0L) {
            String strength = StringUtils.trimToEmpty(hrEmployeex.getStrength());
            if (!StringUtils.isEmpty(strength)) {
                erpIePaymentFo.setEmpid1(Long.valueOf(strength));
            }
        }


    }

    /**
     * 设置主表的默认值
     *
     * @param erpIePaymentFo
     */
    private void setMainDefault(ErpIePaymentFo erpIePaymentFo) {
        erpIePaymentFo.setBillDate(DateUtils.getNowDate());
        erpIePaymentFo.setObjectNo("PM02");
        erpIePaymentFo.setAccPayDate(null);
        if (StringUtils.isEmpty(erpIePaymentFo.getAuditStatus())) {
            erpIePaymentFo.setAuditStatus("D");
        }
    }

    /**
     * 校验 往来单位信息
     *
     * @param erpIePaymentFo
     */
    private void checkMainCompanyInfo(ErpIePaymentFo erpIePaymentFo) {
        String coType = erpIePaymentFo.getCoType();
        String companyNo = erpIePaymentFo.getCompanyNo();
        String rcvCoName = erpIePaymentFo.getRcvCoName();
        if ("V".equals(coType)) {
            IeVendors ieVendors = ieVendorsServiceImpl.selectByNameNo(companyNo, rcvCoName);
            if (Objects.isNull(ieVendors)) {
                throw new ServiceException(String.format("往来单位编号=【%s】,名称=【%s】的记录不存在!", companyNo, rcvCoName));
            }
        } else if ("I".equals(coType)) {
            IeInsurCoT ieInsurCoT = ieInsurCoTServiceImpl.selectByNameNo(companyNo, rcvCoName);
            if (Objects.isNull(ieInsurCoT)) {
                throw new ServiceException(String.format("保险公司编号=【%s】,名称=【%s】的记录不存在!", companyNo, rcvCoName));
            }
        } else if ("T".equals(coType)) {
            IeTransportcot ieTransportcot = ieTransportcotServiceImpl.selectByNameNo(companyNo, rcvCoName);
            if (Objects.isNull(ieTransportcot)) {
                throw new ServiceException(String.format("运输公司编号=【%s】,名称=【%s】的记录不存在!", companyNo, rcvCoName));
            }
        }
    }

    /**
     * @param erpIePaymentFo
     * @param updateOrder
     */
    private void checkBaseItem(ErpIePaymentFo erpIePaymentFo, boolean updateOrder) {
        ErpIePaymentFo.PayItemObject payment = erpIePaymentFo.getPayment();
        if (Objects.isNull(payment)) {
            throw new ServiceException("付款单明细不可是空!");
        }
        BigDecimal dueAmount = erpIePaymentFo.getDueAmount().setScale(2, BigDecimal.ROUND_HALF_UP);
        List<IePaymentm> allRecords = erpIePaymentFo.getPayment().getAllRecords();
        if (CollectionUtils.isEmpty(allRecords)) {
            throw new ServiceException("付款单得分录不可是空!");
        }
        BigDecimal itemSumAmt = BigDecimal.ZERO;
        for (IePaymentm item : allRecords) {
//            if (updateOrder) {
//                Long paymentMid = item.getPaymentMid();
//                if (paymentMid == null || paymentMid <= 0) {
//                    throw new ServiceException("付款单明细更新的时候，主键不可是空！");
//                }
//            }
            checkBaseItemInfo(item);
            itemSumAmt = itemSumAmt.add(item.getDueSum());
        }

        Set<Long> employeeIdSet = allRecords.stream().map(IePaymentm::getEmployeeId).collect(Collectors.toSet());
        if (employeeIdSet.size() > 1) {
            throw new ServiceException("付款单明细中，只能录入一个业务员。目前记录：" + employeeIdSet.toString());
        }
        if (dueAmount.compareTo(itemSumAmt.setScale(2, BigDecimal.ROUND_HALF_UP)) != 0) {
            throw new ServiceException("分录中的应付款金额合计与主表的应付总额不一致!");
        }

        /////此后是 update 需要校验的逻辑
        if (!updateOrder) {
            return;
        }
        String payNo = erpIePaymentFo.getPayNo();
        if (!CollectionUtils.isEmpty(erpIePaymentFo.getPayment().getRemoveRecords())) {
            List<Long> collect = erpIePaymentFo.getPayment().getRemoveRecords().stream().map(IePaymentm::getPaymentMid).collect(Collectors.toList());
            List<IePaymentm> iePaymentms = detailServiceImpl.selectList(payNo, collect);
            if (!io.seata.common.util.CollectionUtils.isSizeEquals(collect, iePaymentms)) {
                throw new ServiceException("删除明细异常!与原单据的行数不符!");
            }
        }

        if (!CollectionUtils.isEmpty(erpIePaymentFo.getPayment().getAllRecords())) {
            List<Long> collect = erpIePaymentFo.getPayment().getAllRecords().stream().filter(item -> Objects.nonNull(item.getPaymentMid()) && item.getPaymentMid() > 0).map(IePaymentm::getPaymentMid).collect(Collectors.toList());
            List<IePaymentm> iePaymentms = detailServiceImpl.selectList(payNo, collect);
            if (!io.seata.common.util.CollectionUtils.isSizeEquals(collect, iePaymentms)) {
                throw new ServiceException("更新明细异常!与原单据的行数不符!");
            }
        }

//        if (!CollectionUtils.isEmpty(erpIePaymentFo.getFile().getRemoveRecords())) {
//            List<Integer> collect = erpIePaymentFo.getFile().getRemoveRecords().stream().map(IeDocFiles::getPkid).collect(Collectors.toList());
//            List<IeDocFiles> ieDocFiles = erpIeDocFilesService.selectPayFileList(payNo, collect);
//            if (!io.seata.common.util.CollectionUtils.isSizeEquals(collect, ieDocFiles)) {
//                throw new ServiceException("删除附件异常!与原单据的行数不符!");
//            }
//        }
//
//        if (!CollectionUtils.isEmpty(erpIePaymentFo.getFile().getUpdateRecords())) {
//            List<Integer> collect = erpIePaymentFo.getFile().getUpdateRecords().stream().map(IeDocFiles::getPkid).collect(Collectors.toList());
//            List<IeDocFiles> ieDocFiles = erpIeDocFilesService.selectPayFileList(payNo, collect);
//            if (!io.seata.common.util.CollectionUtils.isSizeEquals(collect, ieDocFiles)) {
//                throw new ServiceException("更新附件异常!与原单据的行数不符!");
//            }
//        }

//        if (CollectionUtils.isEmpty(payment.getUpdateRecords()) && CollectionUtils.isEmpty(payment.getInsertRecords())) {
//            throw new ServiceException("保存付款单的时候,明细不可是空!");
//        }

//        if (StringUtils.isEmpty(erpIePaymentFo.getPayNo()) && !CollectionUtils.isEmpty(payment.getUpdateRecords())) {
//            throw new ServiceException("保存付款单的时候,付款单号为空，但是有更新的分录，数据异常!");
//        }
//        if (StringUtils.isEmpty(erpIePaymentFo.getPayNo()) && !CollectionUtils.isEmpty(payment.getRemoveRecords())) {
//            throw new ServiceException("保存付款单的时候,付款单号为空，但是有需要的分录，数据异常!");
//        }


    }

    private void checkBaseItemInfo(IePaymentm item) {
        Long employeeId = item.getEmployeeId();
        if (employeeId <= 0L) {
            throw new ServiceException("业务员信息需要填写!");
        }
        Long deptId = item.getDeptId();
        if (deptId <= 0L) {
            throw new ServiceException("部门ID不可是空!");
        }
        BigDecimal dueSum = item.getDueSum();
        if (dueSum.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ServiceException("明细分录总的应付款金额必须大于0!");
        }
        String payType = item.getPayType();
        List<BaseDataEnum> itemPayTypeList = erpEnumDataService.getItemPayTypeList();
        Set<String> collect = itemPayTypeList.stream().map(BaseDataEnum::getCode).collect(Collectors.toSet());
        if (!collect.contains(payType)) {
            throw new ServiceException("明细分录中的付款单类型不可是空!");
        }
        String payItem = item.getPayItem();
        if (StringUtils.isEmpty(payItem)) {
            throw new ServiceException("明细分录中的付款项目不可是空！");
        }
        String acctCode = item.getAcctCode();
        if (StringUtils.isEmpty(acctCode)) {
            throw new ServiceException("明细分录中的货款标识不可是空！");
        }
        IeTable3x table3x = findPayItem(payItem);
        String s = StringUtils.trimToEmpty(table3x.getAcctCode());
        if (StringUtils.isEmpty(s)) {
            s = "0";
        }
        if (!s.equals(acctCode)) {
            throw new ServiceException("明细分录中的货款标识与付款项目的货款标识不统一!");
        }
        String invoicNo = item.getInvoicNo();
        if (payItem.equals("运输费") || payItem.equals("运杂费")) {
            if (StringUtils.isEmpty(invoicNo)) {
                throw new ServiceException("付款项目为运输费或运杂费，发票号必须输入");
            }
        }
        String kndDoc = item.getKndDoc();
        if (StringUtils.isEmpty(invoicNo) && StringUtils.isEmpty(kndDoc)) {
            return;
        }
        if (StringUtils.isEmpty(kndDoc)) {
            throw new ServiceException("子表中录入了发票号，但是没有发票类型");
        }
        if (StringUtils.isEmpty(invoicNo)) {
            throw new ServiceException("子表中录入了发票类型，但是没有发票号");
        }
        if ("SD01".equals(kndDoc)) {
            QueryWrapper<IeInvoices> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("InvoiceNo", invoicNo).eq("EmployeeId", employeeId);
            IeInvoices ieInvoices = ieInvoicesMapper.selectOne(queryWrapper);
            if (Objects.isNull(ieInvoices)) {
                throw new ServiceException("错误的发票号，发票号和业务员信息没有对应!");
            }
        } else if ("SM17".equals(kndDoc)) {
            QueryWrapper<HhywImpnotics> qu = new QueryWrapper<>();
            qu.eq("ImpNoticNo", invoicNo).eq("EmployeeID", employeeId);
            HhywImpnotics hhywImpnotics = hhywImpnoticsMapper.selectOne(qu);
            if (Objects.isNull(hhywImpnotics)) {
                throw new ServiceException("错误的发票号，发票号和业务员信息没有对应!-invoicNo=" + invoicNo);
            }
            // TODO 金额校验  先不处理
        } else if ("SM14".equals(kndDoc)) {
            QueryWrapper<HhywImpcontracts> qu = new QueryWrapper<>();
            qu.eq("orderno", invoicNo).eq("employeeid", employeeId);
            HhywImpcontractsMapper hhywImpcontractsMapper = SpringUtils.getBean(HhywImpcontractsMapper.class);
            HhywImpcontracts hhywImpcontracts = hhywImpcontractsMapper.selectOne(qu);
            if (Objects.isNull(hhywImpcontracts)) {
                throw new ServiceException("错误的发票号，发票号和业务员信息没有对应!-invoicNo=" + invoicNo);
            }
            // TODO 金额校验  先不处理
        } else {
            throw new ServiceException("错误的发票类型-objectNo=" + kndDoc);
        }


    }


    private IeTable3x findPayItem(String payItem) {
        QueryWrapper<IeTable3x> quer = new QueryWrapper<>();
        quer.eq("RefObj", "costFee").eq("refValue", payItem);
        IeTable3x ieTable3x = ieTable3xMapper.selectOne(quer);
        if (Objects.isNull(ieTable3x)) {
            throw new ServiceException("错误的付款项目-" + payItem);
        }
        return ieTable3x;
    }

    public String generatePayNo() {
        Object pm09 = commFuncServiceImpl.getNextObjno("PM09", "");
        if (Objects.isNull(pm09)) {
            throw new ServiceException("生成付款单号失败!");
        }
        return pm09.toString();
    }

    public String getCoNameJc(Long userId) {
        Date nowDate = DateUtils.getNowDate();
        List<IeProtocolloc> ieProtocolloc = mainServiceImpl.selectCoNameJc(userId, nowDate, nowDate);
        if (CollectionUtils.isEmpty(ieProtocolloc) || ieProtocolloc.size() > 1) {
            throw new ServiceException("无法查询当前业务员的公司!");
        }
        return StringUtils.trimToEmpty(ieProtocolloc.get(0).getConamejc());
    }

    public BigDecimal getExchRateOfRmb(String currencyCode) {
        String date = DateUtils.dateTimeNow("yyyy-MM-dd");
        HashMap<String, Object> huilv = commFuncMapper.getExchangeRate(currencyCode, "RMB", date, 1);
        if (Objects.isNull(huilv)) {
            throw new ServiceException("获取汇率失败!");
        }
        Object o = huilv.get("exchrate");
        if (Objects.isNull(o)) {
            throw new ServiceException("获取汇率失败!");
        }
        try {
            return new BigDecimal(o.toString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    /**
     *  废弃 统一到 ieFileprocessService
     * @param spf
     * @param userId
     * @return
     */
    public boolean audit(spFileaudit spf, Long userId) {
        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg = hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0) {
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2) {
            //更新ie_invoices表 直接更新ie_invoices表
            auditstatus = "Y2";

            LambdaUpdateWrapper<IePayments> upw = Wrappers.lambdaUpdate(IePayments.class);
            upw.eq(IePayments::getPayNo, spf.getObjno());
            upw.set(IePayments::getAuditStatus, auditstatus);
            return Db.update(upw);
        } else if (flag == 3 || flag == 4 || flag == 5) {
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)) {
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf, userId);

            LambdaUpdateWrapper<IePayments> upw = Wrappers.lambdaUpdate(IePayments.class);
            upw.eq(IePayments::getPayNo, spf.getObjno());
            upw.set(IePayments::getAuditStatus, auditstatus);
            return Db.update(upw);
        }

        return false;
    }

    /**
     * 废弃  统一到 ieFileprocessService
     * @param spf
     * @param userId
     * @return
     */
    public boolean auditcancel(spFileaudit spf, Long userId) {
        IePayments iePayments = mainServiceImpl.selectPayByPayNo(spf.getObjno());
        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(iePayments.getAuditStatus(), "Y2")) {
            ieFileprocessService.undo(spf, userId);
        }

        return true;
    }

    /**
     * 检查当前用户是否可以获取信息
     */
    public boolean checkUser(Map<String, String> map) {


        String invoiceNo = Convert.toStr(map.get("PayNo"));
        if (ObjectUtil.isNull(invoiceNo)) {
            throw new ServiceException("请输入正确的单据号");
        }
        Integer userId = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        IePaymentCondition iePaymentCondition = new IePaymentCondition();
        iePaymentCondition.setPageNum(1);
        iePaymentCondition.setPageSize(1);

        iePaymentCondition.setUserId(userId);
        TableDataInfo<IePaymentsVo> res = this.listPage(iePaymentCondition);

        if (res.getTotal() != 1) {
            throw new ServiceException("当前用户无权限获取该单据信息");
        }
        return true;

    }

    /**
     * 审批通过后回写
     * @param spf
     */
    public void AuditPassHandle(spFileaudit spf) {
        Integer userId = LoginHelper.getLoginUser().getEmployeeid().intValue();
        ErpIePaymentFo detail = this.detail(spf.getObjno(), userId);
        //进口到单回填
        IHhywImpnoticsService hhywImpnoticsService = SpringUtils.getBean(IHhywImpnoticsService.class);
        hhywImpnoticsService.paymentsBackfill(detail);


        List<IePaymentm> items = iePaymentmMapper.selectByPayNo(detail.getPayNo());

        for (IePaymentm item : items) {
            Long employeeId = item.getEmployeeId();
            if (employeeId == null) continue;

            Map<String, Object> empInfo = iePaymentmMapper.selectEmpInfoByEmployeeId(employeeId);

            String tenantId = String.valueOf(empInfo.get("tenant_id"));


            HhywFinancesummary summary = new HhywFinancesummary();
            summary.setEmployeeId(item.getEmployeeId());
            summary.setTenantId(tenantId);
            summary.setSzType("支出");
            summary.setRano(detail.getPayNo()); // 主表单号
            summary.setRecDate(new Date());
            summary.setItemType(item.getPayItem());
            summary.setJGCityID(Convert.toLong(empInfo.get("JGCityID")));
            summary.setStrength(String.valueOf(empInfo.get("Strength")));
            summary.setJobDutyID(Convert.toLong(empInfo.get("JobDutyID")));
            summary.setFirstName(String.valueOf(empInfo.get("FirstName")));
            summary.setCurrencyCode(detail.getCurrencyCode());
            summary.setOrderNo(item.getInvoicNo());
            summary.setCoName(detail.getRcvCoName());
            summary.setSaleperSon(detail.getPersonId());
            summary.setDeptId(item.getDeptId());
            summary.setDueAmount(item.getDueSum());         // 主表金额
            summary.setZcexchRate(detail.getExchRate());         // 汇率
            summary.setDueAmountS(item.getDueSum().multiply(detail.getExchRate()));      // RMB金额
            summary.setSysDate(new Date());
            hhywFinancesummaryMapper.insert(summary);


        }

    }

    /**
     * 同意撤销审批 回写
     * @param spf
     */

    @Transactional(rollbackFor = Exception.class)
    public void AuditCancelHandle(spFileaudit spf) {
        Integer objid = spf.getObjid();         // 主表ID
        String objectno = spf.getObjectno();    // 模块编号
//        String auditstatus = spf.getAuditstatus();

        // 只处理付款单 PM09
        if (objid == null || !StrUtil.equalsIgnoreCase(objectno, "PM09")) {
            return;
        }

//        // 判断是否为撤销状态（UN 或 UA）
//        boolean revoke = "UN".equalsIgnoreCase(auditstatus)
//            || "UA".equalsIgnoreCase(auditstatus);
//        if (!revoke) return;

        // 1. 查付款主表（付款单号 payno）
        IePayments pay = iePaymentsMapper.selectOne(
            Wrappers.lambdaQuery(IePayments.class)
                .eq(IePayments::getPayNo, spf.getObjno())
                .last("limit 1")
        );
        if (pay == null) return;

        String payno = pay.getPayNo();
        if (StrUtil.isBlank(payno)) return;

        // 2. 查询将要删除的台账记录（itemType = 结算）
        List<HhywFinancesummary> records = hhywFinancesummaryMapper.selectList(
            Wrappers.lambdaQuery(HhywFinancesummary.class)
                .select(HhywFinancesummary::getRowNumber,
                    HhywFinancesummary::getRano,
                    HhywFinancesummary::getItemType,
                    HhywFinancesummary::getTenantId,
                    HhywFinancesummary::getEmployeeId)
                .eq(HhywFinancesummary::getRano, payno)
                .eq(HhywFinancesummary::getSzType, "支出")
        );

        if (CollUtil.isNotEmpty(records)) {
            List<Long> ids = records.stream()
                .map(HhywFinancesummary::getRowNumber)
                .filter(Objects::nonNull)
                .toList();

            String tenantId = records.get(0).getTenantId(); // 假设一致

            int delCount = hhywFinancesummaryMapper.delete(
                Wrappers.lambdaQuery(HhywFinancesummary.class)
                    .in(HhywFinancesummary::getRowNumber, ids)
                    .eq(HhywFinancesummary::getTenantId, tenantId)
            );
            System.out.println("付款单撤销删除记录数：" + delCount);
        }
    }


}
