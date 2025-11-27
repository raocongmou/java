package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.HhywRecpayregists;
import org.dromara.system.domain.HhywWarehouseFlowTrace;
import org.dromara.system.domain.vo.HhywRecpayregistsVo;
import org.dromara.system.domain.vo.HhywWarehouseFlowTraceVo;

@Mapper

public interface HhywWarehouseFlowTraceMapper extends BaseMapperPlus<HhywWarehouseFlowTrace, HhywWarehouseFlowTraceVo> {


}
