package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.SysDataRole;
import org.dromara.system.domain.vo.SysDataRoleVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 数据权限角色信息Mapper接口
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Mapper
public interface SysDataRoleMapper extends BaseMapperPlus<SysDataRole, SysDataRoleVo> {

    List<SysDataRoleVo> selectRolesByUserId(Long userId);
}
