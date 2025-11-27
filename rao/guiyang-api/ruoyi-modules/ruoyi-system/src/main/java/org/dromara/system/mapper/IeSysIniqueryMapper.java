package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeSysIniquery;
import org.dromara.system.domain.vo.IeSysIniqueryVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * IE_sys_IniQuery查询拼接语句Mapper接口
 *
 * @author Xsx
 * @date 2025-01-15
 */
@Mapper
public interface IeSysIniqueryMapper extends BaseMapperPlus<IeSysIniquery, IeSysIniqueryVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeSysIniquerys
     * @return
    */
    boolean saveBatchCom(List<IeSysIniquery> IeSysIniquerys);
}
