package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.DataPermissionsOnlyuser;
import org.dromara.system.domain.vo.DataPermissionsOnlyuserVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据权限最终转换Mapper接口
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Mapper
public interface DataPermissionsOnlyuserMapper extends BaseMapperPlus<DataPermissionsOnlyuser, DataPermissionsOnlyuserVo> {

    void insertByListAndIgnore(@Param("datalist") List<DataPermissionsOnlyuser> dpus);
}
