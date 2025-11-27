package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IePoInvNet;
import org.dromara.system.domain.condition.IePoInvDecCondition;
import org.dromara.system.domain.condition.IePoInvNetCondition;
import org.dromara.system.domain.form.ErpDiCheckingDecDto;
import org.dromara.system.domain.form.ErpDiCheckingInvDto;
import org.dromara.system.domain.form.ErpIePoInvm2Vo;
import org.dromara.system.domain.proc.HscodeDtraEntity;
import org.dromara.system.domain.vo.IePoInvNetClaimVo;
import org.dromara.system.domain.vo.IePoInvNetVo;
import org.dromara.system.mapper.IePoInvNetMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * 进项发票Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-25
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePoInvNetServiceImpl extends ServiceImpl<IePoInvNetMapper, IePoInvNet> {

    private final static Logger logger = LoggerFactory.getLogger(IePoInvNetServiceImpl.class);


    public Page<IePoInvNetVo> selectPageList(IePoInvNetCondition iePoInvNetCondition) {
        Page<IePoInvNetVo> page = new Page<>(iePoInvNetCondition.getPageNum(), iePoInvNetCondition.getPageSize());
        List<IePoInvNetVo> list = getBaseMapper().selectPageList(page, iePoInvNetCondition);
        page.setRecords(list);
        return page;
    }

    public IePoInvNet selectByPkId(@NotNull(message = "主键不能为空") Long pkid, String dataShareSql) {
        QueryWrapper<IePoInvNet> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("pkid", pkid).apply(dataShareSql);
        return getOne(queryWrapper);
    }

    public List<ErpIePoInvm2Vo> selectItem2ByCodeNo(String poInvoiceCode, String poInvoiceNo) {
        return getBaseMapper().selectItem2ByCodeNo(poInvoiceCode, poInvoiceNo);
    }

    public List<IePoInvNetClaimVo> queryClaimPageList(String querySql) {
        return getBaseMapper().selectClaimList(querySql);
    }

    public List<ErpDiCheckingDecDto> selectCrossCheckingDecByInvoiceNo(String invoiceNo) {
        return getBaseMapper().selectCrossCheckingDecByInvoiceNo(invoiceNo);
    }

    public List<ErpDiCheckingDecDto> selectCrossCheckingDecByInvoiceNo(String invoiceNo, Set<Long> mPKidSet) {
        return getBaseMapper().selectCrossCheckingDecByInvoiceNoById(invoiceNo, mPKidSet);
    }


    public Page<ErpDiCheckingDecDto> selectCrossCheckingDec(IePoInvDecCondition iePoInvDecCondition) {
        Page<ErpDiCheckingDecDto> page = new Page<>(iePoInvDecCondition.getPageNum(), iePoInvDecCondition.getPageSize());
        List<ErpDiCheckingDecDto> list = getBaseMapper().selectCrossCheckingDec(page, iePoInvDecCondition);
        page.setRecords(list);
        return page;
    }

    public List<ErpDiCheckingInvDto> selectCrossCheckingInv(String coNameC, Integer employeeId, Long userId, Set<String> pdtNameSet) {
        String temp = "";
        for (String pdtName : pdtNameSet) {
            String temp1 = "'" + pdtName + "',";
            temp += temp1;
        }
        temp = temp.substring(0, temp.length() - 1);
        String strPdtSql = String.format("  dbo.f_get_string_trim(ie_po_inv_m_net.pdtname) in(%s)", temp);
        return getBaseMapper().selectCrossCheckingInv(coNameC, employeeId, userId, strPdtSql);
    }

    public List<ErpDiCheckingInvDto> selectCrossCheckingInv(String coNameC, Integer employeeId, Long userId) {
        String strPdtSql = String.format(" 1 = 1 ");
        return getBaseMapper().selectCrossCheckingInv(coNameC, employeeId, userId, strPdtSql);
    }


    public List<ErpDiCheckingInvDto> selectCrossCheckingInvAll(Long userId) {
        return getBaseMapper().selectCrossCheckingInvAll(userId);
    }


    //    @Async("poInvNetDecExecutor")
    @Async()
    public CompletableFuture<List<ErpDiCheckingInvDto>> selectCrossCheckingInvByCodeNo(String code, String no, Set<String> pdtNameSet) {
        List<ErpDiCheckingInvDto> returnDtos = new ArrayList<>();
        List<ErpDiCheckingInvDto> erpDiCheckingInvDtos = getBaseMapper().selectCrossCheckingInvByCodeNo(code, no);
        if (CollectionUtils.isEmpty(erpDiCheckingInvDtos)) {
            return CompletableFuture.completedFuture(returnDtos);
        }
        for (ErpDiCheckingInvDto erpDiCheckingInvDto : erpDiCheckingInvDtos) {
            BigDecimal qtyGx = erpDiCheckingInvDto.getQtyGx();
            if (qtyGx.compareTo(BigDecimal.ZERO) != 0) {
                logger.info("当前进项发票记录的核销数量为非零，直接跳过返回null={} ", erpDiCheckingInvDto);
                return CompletableFuture.completedFuture(returnDtos);
            }
            String pdtName = erpDiCheckingInvDto.getHxPdtName();
            if (!pdtNameSet.contains(pdtName)) {
                logger.info("当前进项发票记录的商品与关单商品不完全一致，关单商品={},直接跳过返回null={} ", pdtNameSet, erpDiCheckingInvDto);
                return CompletableFuture.completedFuture(returnDtos);
            }
        }
        return CompletableFuture.completedFuture(erpDiCheckingInvDtos);
    }

    public List<ErpDiCheckingInvDto> selectCrossCheckingInvByCodeNo(String code, String no) {
        return getBaseMapper().selectCrossCheckingInvByCodeNo(code, no);
    }

    public Map<String, String> selectSalerVendorInfo(String salerName, String salerTaxNo) {
        return getBaseMapper().selectSalerVendorInfo(salerName, salerTaxNo);
    }

    public void updateClaimInfo(IePoInvNet iePoInvNet) {
        updateById(iePoInvNet);
    }

    public List<IePoInvNet> selectByPkIdList(List<Long> invPkIdList) {
        QueryWrapper<IePoInvNet> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("pkId", invPkIdList);
        return list(queryWrapper);
    }

    public void updateCancelClaimInfo(List<Long> invPkIdList) {
        UpdateWrapper<IePoInvNet> updateWrapper = new UpdateWrapper<>();
        updateWrapper.in("pkId", invPkIdList)
            .set("orgno", "")
            .set("empno", "")
            .set("employeeno", "")
            .set("rl_datetime", null)
            .set("rl_type", "")
            .set("flag_ly", "0")
            .set("saler_vendorno", "")
            .setSql("salername1 = salername")
            .setSql("salertaxno = salertaxno1");
        update(updateWrapper);
    }


    /**
     * 获取退税率的信息
     *
     * @param hsCode
     * @param exportDate
     * @param taxRate
     */
    public List<HscodeDtraEntity> selectDtraEntity(String hsCode, Date exportDate, BigDecimal taxRate) {
        return getBaseMapper().selectDtraEntity(hsCode, exportDate, taxRate);
    }

    public Map<String, Object> doInvDecCheck(String uuId) {
        Map<String, Object> map = new HashMap<>();
        map.put("var_uuid", uuId);
        map.put("var_flag", null);
        map.put("var_msg", "");
        getBaseMapper().doInvDecCheck(map);
        return map;
    }


}
