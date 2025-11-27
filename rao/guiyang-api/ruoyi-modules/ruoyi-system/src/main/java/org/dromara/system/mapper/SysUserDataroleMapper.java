package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.SysUserDatarole;
import org.dromara.system.domain.vo.SysUserDataroleVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 用户和数据角色关联Mapper接口
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Mapper
public interface SysUserDataroleMapper extends BaseMapperPlus<SysUserDatarole, SysUserDataroleVo> {

}
