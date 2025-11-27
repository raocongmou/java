package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsQxbLog;
import org.dromara.system.domain.vo.IeVendorsQxbLogVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 变更记录Mapper接口
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Mapper
public interface IeVendorsQxbLogMapper extends BaseMapperPlus<IeVendorsQxbLog, IeVendorsQxbLogVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsQxbLogs
     * @return
    */
    boolean saveBatchCom(List<IeVendorsQxbLog> IeVendorsQxbLogs);
}
