package org.dromara.system.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IePoInvNet;
import org.dromara.system.domain.condition.IePoInvDecCondition;
import org.dromara.system.domain.condition.IePoInvNetCondition;
import org.dromara.system.domain.form.ErpDiCheckingDecDto;
import org.dromara.system.domain.form.ErpDiCheckingInvDto;
import org.dromara.system.domain.form.ErpIePoInvm2Vo;
import org.dromara.system.domain.proc.HscodeDtraEntity;
import org.dromara.system.domain.vo.IePoInvNetClaimVo;
import org.dromara.system.domain.vo.IePoInvNetVo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 进项发票Mapper接口
 *
 * @author Xsx
 * @date 2025-02-25
 */
@Mapper
public interface IePoInvNetMapper extends BaseMapperPlus<IePoInvNet, IePoInvNetVo> {

    List<IePoInvNetVo> selectPageList(Page<IePoInvNetVo> page, @Param("bean") IePoInvNetCondition iePoInvNetCondition);

    List<ErpIePoInvm2Vo> selectItem2ByCodeNo(@Param("code") String poInvoiceCode,
                                             @Param("no") String poInvoiceNo);

    List<IePoInvNetClaimVo> selectClaimList(@Param("querySql") String querySql);

    List<ErpDiCheckingDecDto> selectCrossCheckingDec(Page<ErpDiCheckingDecDto> page,
                                                     @Param("bean") IePoInvDecCondition iePoInvDecCondition);

    List<ErpDiCheckingInvDto> selectCrossCheckingInv(
        @Param("coNameC") String coNameC,
        @Param("employeeId") Integer employeeId,
        @Param("userId") Long userId,
        @Param("pdtSqlStr") String pdtSqlStr);

    List<ErpDiCheckingInvDto> selectCrossCheckingInvByCodeNo(@Param("code") String code, @Param("no") String no);

    List<ErpDiCheckingDecDto> selectCrossCheckingDecByInvoiceNo(@Param("invoiceNo") String invoiceNo);

    List<ErpDiCheckingDecDto> selectCrossCheckingDecByInvoiceNoById(@Param("invoiceNo") String invoiceNo, @Param("ids") Set<Long> ids);


    Map<String, String> selectSalerVendorInfo(String salerName, String salerTaxNo);

    List<ErpDiCheckingInvDto> selectCrossCheckingInvAll(@Param("userId") Long userId);

    List<HscodeDtraEntity> selectDtraEntity(@Param("hsCode") String hsCode, @Param("ieDate") Date exportDate, @Param("atr") BigDecimal taxRate);

    Map<String, Object> doInvDecCheck(@Param("param") Map<String, Object> param);
}
