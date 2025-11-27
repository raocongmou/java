package org.dromara.workflow.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.workflow.domain.AdPayments;
import org.dromara.workflow.domain.vo.AdPaymentsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 付款单流程审批Mapper接口
 *
 * @author Xsx
 * @date 2024-11-27
 */
@Mapper
public interface AdPaymentsMapper extends BaseMapperPlus<AdPayments, AdPaymentsVo> {

}
