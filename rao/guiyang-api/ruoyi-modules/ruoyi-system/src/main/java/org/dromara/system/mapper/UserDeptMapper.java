package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.UserDept;
import org.dromara.system.domain.vo.UserDeptVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 部门用户关联Mapper接口
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Mapper
public interface UserDeptMapper extends BaseMapperPlus<UserDept, UserDeptVo> {

}
