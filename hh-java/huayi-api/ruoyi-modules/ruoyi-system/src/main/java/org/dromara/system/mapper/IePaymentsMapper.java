package org.dromara.system.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.validation.constraints.NotEmpty;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IePayments;
import org.dromara.system.domain.IeProtocolloc;
import org.dromara.system.domain.condition.IePaymentCondition;
import org.dromara.system.domain.proc.OrderNoStatusVo;
import org.dromara.system.domain.vo.IePaymentsVo;

import java.util.Date;
import java.util.List;

/**
 * 付款单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-21
 */
@Mapper
public interface IePaymentsMapper extends BaseMapperPlus<IePayments, IePaymentsVo> {

    List<IePaymentsVo> selectPageList(Page<IePaymentsVo> page, @Param("bean") IePaymentCondition iePaymentCondition);

    List<OrderNoStatusVo> selectJieSuanByPayNo(@Param("payNo") String payNo);
    List<OrderNoStatusVo> selectJieSuanYByPayNo(@Param("payNo") String payNo);

    List<IeProtocolloc> selectCoNameJc(Long employeeId, Date startDate, Date endDate);

    List<OrderNoStatusVo> selectRiskManagement(@Param("rcvCoName") String rcvCoName);

    List<OrderNoStatusVo> selectFactoryBlacklist(@Param("rcvCoName") String rcvCoName);

    List<OrderNoStatusVo> selectBankCodeByVendorNo(@Param("vendorNo") String vendorNo);

}
