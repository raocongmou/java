package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.CompanyInfo;
import org.dromara.system.domain.vo.CompanyInfoVo;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author LionLi
 * @date 2025-08-06
 */
@Mapper
public interface CompanyInfoMapper extends BaseMapperPlus<CompanyInfo, CompanyInfoVo> {

}
