package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeSettlements;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.vo.IeSettlementsLingyongExportVO;
import org.dromara.system.domain.vo.IeSettlementsVo;

import java.math.BigDecimal;
import java.util.List;

/**
 * 收汇水单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Mapper
public interface IeSettlementsMapper extends BaseMapperPlus<IeSettlements, IeSettlementsVo> {

    @Select({
        "select count(*) from ie_sys_risk_basedata",
        "where",
        "isnull( useflag, 0 ) = 1",
        "and reftype = 'ZCGJ'",
        "and ( namec = #{countryName} OR namee = #{countryName} ) "
    })
    long queryRiskCountryCount(@Param("countryName") String countryName);

    Page<IeSettlementsVo> queryPageList(@Param("fields") String fields,
                                        @Param("page") Page<VIeInvoices> page,
                                        @Param(Constants.WRAPPER) Wrapper<IeSettlements> queryWrapper,
                                        @Param("whereOr") String whereOr);

    List<IeSettlementsVo> queryPageList(@Param("fields") String fields,
                                        @Param(Constants.WRAPPER) Wrapper<IeSettlements> queryWrapper,
                                        @Param("whereOr") String whereOr);

    /**
     * 函数f_check_settlement_cmpid获取排除当前水单之外的已经认领过的业务员，
     * 如果这个结果集中的业务员ID存在不在当前水单认领清单中，就可以视同为多个业务员领用
     */
    List<String> queryREmployeeNos(@Param("cmpid") String cmpid,
                                   @Param("pkid") Long pkid);

    /**
     * 查询被结算单使用次数
     */
    long countUseByJiesuan(@Param("settlementno") String settlementno);

    long countAuditSettlementmInvoice(@Param("pkid") Long pkid);

    List<IeSettlementsLingyongExportVO> queryForExportLingyong(@Param(Constants.WRAPPER) Wrapper<IeSettlements> queryWrapper,
                                                               @Param("whereOr") String whereOr);

    BigDecimal queryExchangeRate(@Param("currencyCode") String currencyCode,
                                 @Param("dateStr") String dateStr);

    Page<IeSettlementsVo> queryPageListForLingyong(@Param("fields") String fields,
                                                   @Param("page") Page<VIeInvoices> page,
                                                   @Param(Constants.WRAPPER) Wrapper<IeSettlements> queryWrapper,
                                                   @Param("whereOr") String whereOr);

    IeSettlementsVo getFooterTotal(@Param(Constants.WRAPPER) Wrapper<IeSettlements> queryWrapper,
                                   @Param("whereOr") String whereOr);
}
