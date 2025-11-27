package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.DataPermissions;
import org.dromara.system.domain.vo.DataPermissionsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.HashMap;
import java.util.List;

/**
 * 数据权限关联Mapper接口
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Mapper
public interface DataPermissionsMapper extends BaseMapperPlus<DataPermissions, DataPermissionsVo> {
    List<HashMap<String,Object>> queryListByCondition(@Param("userId") Long userId , @Param("dataobject") String dataobject, @Param("dataRoleIds") List<Long> dataRoleIds);
}
