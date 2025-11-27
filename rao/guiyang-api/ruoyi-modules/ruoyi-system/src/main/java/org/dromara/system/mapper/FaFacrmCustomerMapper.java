package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.FaFacrmCustomer;
import org.dromara.system.domain.vo.FaFacrmCustomerVo;

/**
 * 客户Mapper接口
 *
 * @author LionLi
 * @date 2025-08-01
 */
@Mapper
public interface FaFacrmCustomerMapper extends BaseMapperPlus<FaFacrmCustomer, FaFacrmCustomerVo> {

}
