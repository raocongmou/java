package org.dromara.workflow.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.workflow.domain.AdCompany;
import org.dromara.workflow.domain.vo.AdCompanyVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 服务商审批Mapper接口
 *
 * @author xsx
 * @date 2024-11-12
 */
@Mapper
public interface AdCompanyMapper extends BaseMapperPlus<AdCompany, AdCompanyVo> {

}
