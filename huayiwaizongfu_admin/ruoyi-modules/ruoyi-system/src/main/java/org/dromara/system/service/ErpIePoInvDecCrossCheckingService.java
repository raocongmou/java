package org.dromara.system.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.UUID;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IePoInvNetHx;
import org.dromara.system.domain.condition.IePoInvDecCondition;
import org.dromara.system.domain.condition.IePoInvNetCondition;
import org.dromara.system.domain.form.*;
import org.dromara.system.domain.proc.HscodeDtraEntity;
import org.dromara.system.domain.vo.IePoInvNetClaimVo;
import org.dromara.system.service.impl.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * 进项发票核销 服务类
 */
@DS("sqlserverdb")
@Service
public class ErpIePoInvDecCrossCheckingService {

    private final static Logger logger = LoggerFactory.getLogger(ErpIePoInvDecCrossCheckingService.class);

    private final static String OBJECT_NO = "PI03";
    private final IePoInvNetServiceImpl mainServiceImpl;
    private final IePoInvmNetServiceImpl detailServiceImpl;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final IaEmployeexServiceImpl iaEmployeexServiceImpl;
    private final IePoInvNetServiceImpl iePoInvNetServiceImpl;
    private final IePoInvNetHxServiceImpl iePoInvNetHxServiceImpl;

    public ErpIePoInvDecCrossCheckingService(IePoInvNetServiceImpl mainServiceImpl, IePoInvmNetServiceImpl detailServiceImpl, CommFuncServiceImpl commFuncServiceImpl, IaEmployeexServiceImpl iaEmployeexServiceImpl, IePoInvNetServiceImpl iePoInvNetServiceImpl, IePoInvNetHxServiceImpl iePoInvNetHxServiceImpl) {
        this.mainServiceImpl = mainServiceImpl;
        this.detailServiceImpl = detailServiceImpl;
        this.commFuncServiceImpl = commFuncServiceImpl;
        this.iaEmployeexServiceImpl = iaEmployeexServiceImpl;
        this.iePoInvNetServiceImpl = iePoInvNetServiceImpl;
        this.iePoInvNetHxServiceImpl = iePoInvNetHxServiceImpl;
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

    /**
     * 进项发票核销，  检索出口单证的数据初次检索
     *
     * @param iePoInvDecCondition
     * @return
     */
    public ErpDiCheckingDecInvDto crossCheckingDec(IePoInvDecCondition iePoInvDecCondition) {
        Long userId = iePoInvDecCondition.getUserId();
        Integer userInvDecCheckRight = getUserInvDecCheckRight(userId);
        iePoInvDecCondition.setDataShareStr("1 = 1");
        if (userInvDecCheckRight != 1) {
            iePoInvDecCondition.setDataShareStr("hr_employeex.jobdutyid =  " + userId);
        }
        ErpDiCheckingDecInvDto erpDiCheckingDecInvDto = new ErpDiCheckingDecInvDto();
        if (StringUtils.isNotEmpty(iePoInvDecCondition.getEntryId()) || StringUtils.isNotEmpty(iePoInvDecCondition.getInvoiceNo())) {
            Page<ErpDiCheckingDecDto> erpDiCheckingDecDtoPage = mainServiceImpl.selectCrossCheckingDec(iePoInvDecCondition);
            TableDataInfo<ErpDiCheckingDecDto> build = TableDataInfo.build(erpDiCheckingDecDtoPage);
            erpDiCheckingDecInvDto.setDecList(build);
        }

//        if (!CollectionUtils.isEmpty(erpDiCheckingDecDtoPage.getRecords())) {
////            ErpDiCheckingDecDto erpDiCheckingDecDto = erpDiCheckingDecDtoPage.getRecords().get(0);
//
//        }
        List<ErpDiCheckingInvDto> erpDiCheckingInvDtos = mainServiceImpl.selectCrossCheckingInvAll(iePoInvDecCondition.getUserId());
        erpDiCheckingDecInvDto.setInvList(TableDataInfo.build(erpDiCheckingInvDtos));
        return erpDiCheckingDecInvDto;
    }

    private Integer getUserInvDecCheckRight(Long userId) {
        Integer right = iaEmployeexServiceImpl.selectDecInvCheckRight(userId);
        if (right == -1) {
            throw new ServiceException("当前用户不可核销进项发票,用户ID=" + userId);
        }
        return right;
    }

    public ErpDiCheckingDecInvDto crossCheckingInvNet(IePoInvDecCondition iePoInvDecCondition) {
        String invoiceNo = iePoInvDecCondition.getInvoiceNo();
        if (StringUtils.isEmpty(invoiceNo)) {
            throw new ServiceException("出口发票号不可是空!");
        }
        List<ErpDiCheckingDecDto> decDtos = crossCheckingDecByInvoiceNo(invoiceNo);
        ErpDiCheckingDecInvDto erpDiCheckingDecInvDto = new ErpDiCheckingDecInvDto();
        if (CollectionUtils.isEmpty(decDtos)) {
            return erpDiCheckingDecInvDto;
//            throw new ServiceException("当前出口发票号没有待核销的记录！ 请检查。");
        }

        erpDiCheckingDecInvDto.setDecList(TableDataInfo.build(decDtos));
        ErpDiCheckingDecDto erpDiCheckingDecDto = decDtos.get(0);
        String coNameC = erpDiCheckingDecDto.getCoNameC();
        if (StringUtils.isEmpty(coNameC)) {
            throw new ServiceException("出口发票中的平台公司是空!");
        }
        Integer employeeId = erpDiCheckingDecDto.getEmployeeId();
        if (employeeId == 0) {
            throw new ServiceException("出口发票中的业务员ID是空!");
        }
        /// 商品
        Set<String> pdtNameSet = decDtos.stream().map(ErpDiCheckingDecDto::getHxPdtName).collect(Collectors.toSet());
        Long userId = iePoInvDecCondition.getUserId();
        List<ErpDiCheckingInvDto> erpDiCheckingInvDtos = doGetErpDiCheckingInvDto(coNameC, employeeId, userId, pdtNameSet);
        erpDiCheckingDecInvDto.setInvList(TableDataInfo.build(erpDiCheckingInvDtos));
        return erpDiCheckingDecInvDto;
    }

    /**
     * @param coNameC    公司简称
     * @param employeeId 业务员ID
     * @param userId     操作员ID
     * @param pdtNameSet 商品集合
     */
    private List<ErpDiCheckingInvDto> doGetErpDiCheckingInvDto(String coNameC, Integer employeeId, Long userId, Set<String> pdtNameSet) {
        ///获取到所有的符合条件的分录数据行。
        List<ErpDiCheckingInvDto> erpDiCheckingInvDtos = mainServiceImpl.selectCrossCheckingInv(coNameC, employeeId, userId, pdtNameSet);
        if (CollectionUtils.isEmpty(erpDiCheckingInvDtos)) {
            return erpDiCheckingInvDtos;
        }

        ErpIePoInvBaseVo baseVo = new ErpIePoInvBaseVo();
        for (ErpDiCheckingInvDto erpDiCheckingInvDto : erpDiCheckingInvDtos) {
            String poInvoiceCode = erpDiCheckingInvDto.getPoInvoiceCode();
            String poInvoiceNo = erpDiCheckingInvDto.getPoInvoiceNo();
            baseVo.addItem(poInvoiceCode, poInvoiceNo);
        }
        List<CompletableFuture<List<ErpDiCheckingInvDto>>> completableFutureList = new ArrayList<>();
        for (ErpIePoInvBaseVo.PoInvCodeNo item : baseVo.getItems()) {
            String poInvoiceCode = item.getPoInvoiceCode();
            String poInvoiceNo = item.getPoInvoiceNo();
            CompletableFuture<List<ErpDiCheckingInvDto>> listCompletableFuture = mainServiceImpl.selectCrossCheckingInvByCodeNo(poInvoiceCode, poInvoiceNo, pdtNameSet);
            completableFutureList.add(listCompletableFuture);
        }

        List<List<ErpDiCheckingInvDto>> collect = completableFutureList.stream().map(CompletableFuture::join).collect(Collectors.toList());
        erpDiCheckingInvDtos = new ArrayList<>();
        for (List<ErpDiCheckingInvDto> diCheckingInvDtos : collect) {
            logger.info("符合条件的进项发票记录={}", diCheckingInvDtos);
            erpDiCheckingInvDtos.addAll(diCheckingInvDtos);
        }
        return erpDiCheckingInvDtos;
    }

    private List<ErpDiCheckingDecDto> crossCheckingDecByInvoiceNo(String invoiceNo) {
        return mainServiceImpl.selectCrossCheckingDecByInvoiceNo(invoiceNo);
    }


    /**
     * 执行核销的逻辑
     *
     * @param iePoInvDecDoCrossCheckDto
     */
    public String doCrossCheck(IePoInvDecDoCrossCheckDto iePoInvDecDoCrossCheckDto) {
        checkCrossCheckBaseInfo(iePoInvDecDoCrossCheckDto);
        ///// 进项发票的数量
        List<ErpDiCheckingInvDto> invDtos = getPoInvItemList(iePoInvDecDoCrossCheckDto.getInvDtos());
        ////  出口发票的数量
        List<ErpDiCheckingDecDto> decDtos = getDecItemList(iePoInvDecDoCrossCheckDto.getDecDtos());
        List<IePoInvNetHx> iePoInvNetHxes = matchInvDec(invDtos, decDtos);
        logger.warn("进项发票核销,进项发票的数据={},出口发票的数据={}，核销结果集={}", JSON.toJSON(invDtos), JSON.toJSON(decDtos), JSON.toJSON(iePoInvNetHxes));

        if (CollectionUtils.isEmpty(iePoInvNetHxes)) {
            throw new ServiceException("没有核销结果产生");
        }
        String uuId = UUID.randomUUID().toString().replace("-", "");
        for (IePoInvNetHx iePoInvNetHx : iePoInvNetHxes) {
            // TODO 获取退税率 退税代码
            iePoInvNetHx.setUuid(uuId);
            iePoInvNetHxServiceImpl.save(iePoInvNetHx);
        }
        logger.warn("执行核销逻辑的参数，uuid={}", uuId);
        try {
            Map<String, Object> stringObjectMap = iePoInvNetServiceImpl.doInvDecCheck(uuId);
            logger.warn("执行核销逻辑的参数【处理完成】，uuid={},及响应={}", uuId, stringObjectMap);
            if (Objects.isNull(stringObjectMap)) {
                throw new ServiceException("核销的存储过程出错，没有响应!");
            }
            Integer flag = (Integer) stringObjectMap.get("var_flag");
            String msg = String.valueOf(stringObjectMap.get("var_msg"));
            if (flag < 0) {
                return "核销失败。原因：" + msg;
            } else if (flag == 0) {
                return "核销部分成功。原因：" + msg;
            } else {
                return "核销成功！";
            }


        } catch (Exception e) {
            logger.error("执行核销的存储过程执行异常 -{}，{}，{}，{}", e.getMessage(), e.getStackTrace(), e.getClass(), e.getCause());
        }
        return "核销失败!";

    }

    public void testCrossCheck(String jsonStr) {

        JSONObject jsonObject = JSONObject.parseObject(jsonStr);
        String dec = jsonObject.getString("dec");
        List<ErpDiCheckingDecDto> decDtos = JSONArray.parseArray(dec, ErpDiCheckingDecDto.class);
        String inv = jsonObject.getString("inv");
        List<ErpDiCheckingInvDto> invDtos = JSONArray.parseArray(inv, ErpDiCheckingInvDto.class);

        List<IePoInvNetHx> iePoInvNetHxes = matchInvDec(invDtos, decDtos);
        logger.warn("进项发票核销,进项发票的数据={},出口发票的数据={}，核销结果集={}", JSON.toJSON(invDtos), JSON.toJSON(decDtos), JSON.toJSON(iePoInvNetHxes));

    }


    /**
     * 对当前记录进项匹配及核销操作
     *
     * @param invDtos
     * @param decDtos
     */
    private List<IePoInvNetHx> matchInvDec(List<ErpDiCheckingInvDto> invDtos, List<ErpDiCheckingDecDto> decDtos) {
        logger.warn("关单核销逻辑入参日志=INV={},DEC={}", JSON.toJSON(invDtos), JSON.toJSON(decDtos));
        List<IePoInvNetHx> hxRecordList = new ArrayList<>();
        /// 出口发票有三组单位、数量
        /// 进项发票有一组单位、数量
        for (ErpDiCheckingInvDto invDto : invDtos) {
            String pdtName = invDto.getHxPdtName();
            BigDecimal qty = invDto.getQty();
            String unit = invDto.getUnit();
            List<ErpDiCheckingDecDto> collect = decDtos.stream().filter(item -> item.match(pdtName, qty, unit)).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(collect)) {
                // 当前进项发票核销
                invDto.setSumHxQty(qty);
                ErpDiCheckingDecDto erpDiCheckingDecDto = collect.get(0);
                Long invoiceMid = erpDiCheckingDecDto.getInvoiceMid();
                for (ErpDiCheckingDecDto decDto : decDtos) {
                    Long invoiceMid1 = decDto.getInvoiceMid();
                    if (!invoiceMid.equals(invoiceMid1)) {
                        continue;
                    }
                    /// 配置当前出口发票 ，核销单位
                    decDto.setHxUnit(unit);
                    // 配置当前出口发票的 ，本次核销数量
                    decDto.setSumHxQty(decDto.getSumHxQty().add(qty));
                }
                IePoInvNetHx iePoInvNetHx = getHxRecordEntity(invDto, erpDiCheckingDecDto, qty);
                hxRecordList.add(iePoInvNetHx);
            }
        }

        /// 未能完全匹配的，重新处理
        for (ErpDiCheckingInvDto invDto : invDtos) {
            ///商品数量
            BigDecimal invQty = invDto.getQty();
            ///已经核销的数量
            BigDecimal sumHxQty = invDto.getSumHxQty();
            if (invQty.compareTo(sumHxQty) <= 0) {
                /// 当前核销完成，不再进行核销
                continue;
            }
            String pdtName = invDto.getHxPdtName();
            String unit = invDto.getUnit();

            for (ErpDiCheckingDecDto decDto : decDtos) {
                //// 当前进项发票 待核销的数量
                BigDecimal invToHxQty = invDto.getQty().subtract(invDto.getSumHxQty());
                String hxPdtName = decDto.getHxPdtName();
                // 商品不匹配
                if (!hxPdtName.equals(pdtName)) {
                    continue;
                }

                BigDecimal toHxQtyByUnit = decDto.getToHxQtyByUnit(unit);
                //  数量小于等于0
                if (toHxQtyByUnit.compareTo(BigDecimal.ZERO) <= 0) {
                    continue;
                }
                ///当前出口发票的可核销的数量 大于进项发票 剩余核销数量
                if (toHxQtyByUnit.compareTo(invToHxQty) > 0) {
                    invDto.setSumHxQty(invDto.getSumHxQty().add(invToHxQty));
                    /// 配置当前出口发票 ，核销单位
                    decDto.setHxUnit(unit);
                    // 配置当前出口发票的 ，本次核销数量
                    decDto.setSumHxQty(decDto.getSumHxQty().add(invToHxQty));
                    IePoInvNetHx iePoInvNetHx = getHxRecordEntity(invDto, decDto, invToHxQty);
                    hxRecordList.add(iePoInvNetHx);
                    //跳出循环
                    break;
                } else {

                    ////当前出口发票的可核销的数量 小于进项发票 剩余核销数量
                    invDto.setSumHxQty(invDto.getSumHxQty().add(toHxQtyByUnit));
                    /// 配置当前出口发票 ，核销单位
                    decDto.setHxUnit(unit);
                    // 配置当前出口发票的 ，本次核销数量
                    decDto.setSumHxQty(decDto.getSumHxQty().add(toHxQtyByUnit));
                    IePoInvNetHx iePoInvNetHx = getHxRecordEntity(invDto, decDto, toHxQtyByUnit);
                    hxRecordList.add(iePoInvNetHx);
                }

            }
            if (invDto.getQty().compareTo(invDto.getSumHxQty()) == 0) {
                continue;
            } else {
                String errorMsg = "进项发票【%s】的商品【%s】，数量=%s%s，对应的出口核销数量=【%s】,不可核销!";
                errorMsg = String.format(errorMsg, invDto.getPoInvoiceNo(), invDto.getHxPdtName(), invDto.getQty(), invDto.getUnit(), invDto.getSumHxQty());
                throw new ServiceException(errorMsg);
            }


        }


        return hxRecordList;

    }

    /**
     * 根据数据创建 核销记录
     *
     * @param invDto
     * @param decDto
     * @param qty
     * @return
     */
    private IePoInvNetHx getHxRecordEntity(ErpDiCheckingInvDto invDto, ErpDiCheckingDecDto decDto, BigDecimal qty) {
        IePoInvNetHx hxEntity = new IePoInvNetHx();
        hxEntity.setQty(qty);
        hxEntity.setUnit(invDto.getUnit());
        hxEntity.setUnit_jx(invDto.getUnit());
        hxEntity.setQty_jx(qty);
        hxEntity.setQty_ck(qty);
        hxEntity.setUnit_ck(invDto.getUnit());
        /// TODO 此处金额需要计算
        BigDecimal detailAmount = invDto.getDetailAmount();
        BigDecimal taxAmount = invDto.getTaxAmount();
        BigDecimal invQty = invDto.getQty();
        if (qty.compareTo(invQty) == 0) {
            hxEntity.setDetailAmount(detailAmount);
            hxEntity.setTaxAmount(taxAmount);
        } else if (qty.compareTo(invQty) < 0) {
            hxEntity.setDetailAmount(detailAmount.multiply(qty).divide(invQty).setScale(2, BigDecimal.ROUND_HALF_UP));
            hxEntity.setTaxAmount(taxAmount.multiply(qty).divide(invQty).setScale(2, BigDecimal.ROUND_HALF_UP));
        }


        hxEntity.setUnitPrice(invDto.getUnitPrice());
        hxEntity.setHxObjectNo(invDto.getRlType());
        hxEntity.setPoInvCode(invDto.getPoInvoiceCode());
        hxEntity.setPoInvNo(invDto.getPoInvoiceNo());
        hxEntity.setDetailNo(invDto.getDetailNo());
        hxEntity.setPoInvm_pkid(invDto.getmPkId());
        hxEntity.setTaxRate(invDto.getTaxRate());
        hxEntity.setPdtName_jx(invDto.getPdtName());
        hxEntity.setVendorName(invDto.getSalerName1());
        hxEntity.setVendorNo(invDto.getSalerVendorNo());
        hxEntity.setOrgCoNo(invDto.getOrgCoNo());
        hxEntity.setOrgNo(invDto.getOrgNo());
        hxEntity.setEmployeeNo(invDto.getEmployeeNo());
        hxEntity.setEmpNo(invDto.getEmpNo());
        hxEntity.setPoInvType(invDto.getPoInvType());
        hxEntity.setPdtName(invDto.getHxPdtName());
        hxEntity.setHsCode(decDto.getPdtCodeC());
        hxEntity.setEntryId(decDto.getEntryId());
        hxEntity.setGno(decDto.getgNo());
        hxEntity.setPdtName_dj(decDto.getPdtName());
        hxEntity.setSpec(decDto.getSpecificatione());
        hxEntity.setInvoiceNo(decDto.getInvoiceNo());
        hxEntity.setInvId(decDto.getInvoiceMid());
        hxEntity.setPdtCode(decDto.getPdtNo1());
        hxEntity.setMakeTime(DateUtil.date());
        hxEntity.setExportDate(decDto.getExportDate());
        hxEntity.setQty(qty);
        hxEntity.setUnit(invDto.getUnit());
        Date ieDate = decDto.getExportDate();
        if (Objects.isNull(ieDate)) {
            ieDate = DateUtil.date();
        }
        List<HscodeDtraEntity> hscodeDtraEntities = mainServiceImpl.selectDtraEntity(decDto.getPdtCodeC(), ieDate, invDto.getTaxRate());
        if (CollectionUtils.isEmpty(hscodeDtraEntities)) {
            throw new ServiceException("获取退税率错误，无法获取到结果");
        }
        hxEntity.setdTra(hscodeDtraEntities.get(0).getDtra());
        hxEntity.setTaxCode(hscodeDtraEntities.get(0).getCode());
        return hxEntity;
    }


    /**
     * 核销的时候，取的出口信息。
     *
     * @param decDtos
     */
    private List<ErpDiCheckingDecDto> getDecItemList(List<IePoInvDecDoCrossCheckDto.CrossDecDot> decDtos) {
        String invoiceNo = decDtos.get(0).getInvoiceNo();
        Set<Long> invoiceMidList = decDtos.stream().map(IePoInvDecDoCrossCheckDto.CrossDecDot::getInvoiceMid).collect(Collectors.toSet());
        List<ErpDiCheckingDecDto> decDtos1 = iePoInvNetServiceImpl.selectCrossCheckingDecByInvoiceNo(invoiceNo, invoiceMidList);
        logger.info("取到的出口发票商品记录={}", decDtos1.toString());
        if (decDtos.size() != decDtos1.size()) {
            throw new ServiceException("核销的时候传入出口商品行数" + decDtos.size() + ";发票" + invoiceNo + "检索出来的可核销的商品行数=" + decDtos1.size());
        }

        for (ErpDiCheckingDecDto erpDiCheckingDecDto : decDtos1) {
            Long invoiceMid = erpDiCheckingDecDto.getInvoiceMid();
            List<IePoInvDecDoCrossCheckDto.CrossDecDot> collect = decDtos.stream().filter(item -> item.getInvoiceMid().equals(invoiceMid)).collect(Collectors.toList());
            IePoInvDecDoCrossCheckDto.CrossDecDot crossDecDot = collect.get(0);
            BigDecimal hxQty = crossDecDot.getHxQty();
            erpDiCheckingDecDto.setNowQty(hxQty);
        }
        return decDtos1;
    }

    /****
     *  核销的时候取进项发票，要求
     * @param invDtos
     * @return
     */
    private List<ErpDiCheckingInvDto> getPoInvItemList(List<IePoInvDecDoCrossCheckDto.CrossInvDot> invDtos) {
        ErpIePoInvBaseVo baseVo = new ErpIePoInvBaseVo();
        for (IePoInvDecDoCrossCheckDto.CrossInvDot erpDiCheckingInvDto : invDtos) {
            String poInvoiceCode = erpDiCheckingInvDto.getPoInvoiceCode();
            String poInvoiceNo = erpDiCheckingInvDto.getPoInvoiceNo();
            baseVo.addItem(poInvoiceCode, poInvoiceNo);
        }
        List<ErpDiCheckingInvDto> returnList = new ArrayList<>();
        for (int i = 0; i < baseVo.getItems().size(); i++) {
            ErpIePoInvBaseVo.PoInvCodeNo poInvCodeNo = baseVo.getItems().get(i);
            String poInvoiceCode = poInvCodeNo.getPoInvoiceCode();
            String poInvoiceNo = poInvCodeNo.getPoInvoiceNo();
            Set<Long> collect = invDtos.stream().filter(item -> poInvoiceCode.equals(item.getPoInvoiceCode()) && poInvoiceNo.equals(item.getPoInvoiceNo())).map(IePoInvDecDoCrossCheckDto.CrossInvDot::getmPkId).collect(Collectors.toSet());

            List<ErpDiCheckingInvDto> erpDiCheckingInvDtos = iePoInvNetServiceImpl.selectCrossCheckingInvByCodeNo(poInvoiceCode, poInvoiceNo);
            if (CollectionUtils.isEmpty(erpDiCheckingInvDtos)) {
                throw new ServiceException("进项发票没有查询到记录,发票代码=" + poInvoiceCode + ";发票号码=" + poInvoiceNo);
            }
            if (collect.size() != erpDiCheckingInvDtos.size()) {
                throw new ServiceException("进项发票发票代码=" + poInvoiceCode + ";发票号码=" + poInvoiceNo + "的可核销商品有" + erpDiCheckingInvDtos.size() + "行;传入的核销商品行数=" + collect.size());
            }
            returnList.addAll(erpDiCheckingInvDtos);
        }
        return returnList;
    }

    private void checkCrossCheckBaseInfo(IePoInvDecDoCrossCheckDto iePoInvDecDoCrossCheckDto) {
        if (CollectionUtils.isEmpty(iePoInvDecDoCrossCheckDto.getDecDtos())) {
            throw new ServiceException("未选择出口发票，无法进行核销！");
        }
        if (CollectionUtils.isEmpty(iePoInvDecDoCrossCheckDto.getInvDtos())) {
            throw new RuntimeException("未选择进项发票，无法进行核销！");
        }
        Set<String> collect = iePoInvDecDoCrossCheckDto.getDecDtos().stream().map(IePoInvDecDoCrossCheckDto.CrossDecDot::getInvoiceNo).collect(Collectors.toSet());
        if (collect.size() != 1) {
            throw new RuntimeException("每次核销只能核销一张出口发票!");
        }

    }
}
