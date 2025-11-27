package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.DataPermissionsNet;
import org.dromara.system.domain.vo.DataPermissionsNetVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * data_permissions和data_permissions_onlyuser的id关联Mapper接口
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Mapper
public interface DataPermissionsNetMapper extends BaseMapperPlus<DataPermissionsNet, DataPermissionsNetVo> {
    void insertByListAndReplace(@Param("datalist") List<DataPermissionsNet> datalist);
}
