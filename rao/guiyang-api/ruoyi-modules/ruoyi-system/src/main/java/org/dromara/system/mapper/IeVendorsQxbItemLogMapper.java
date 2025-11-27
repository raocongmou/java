package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsQxbItemLog;
import org.dromara.system.domain.vo.IeVendorsQxbItemLogVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 变更记录子Mapper接口
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Mapper
public interface IeVendorsQxbItemLogMapper extends BaseMapperPlus<IeVendorsQxbItemLog, IeVendorsQxbItemLogVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsQxbItemLogs
     * @return
    */
    boolean saveBatchCom(List<IeVendorsQxbItemLog> IeVendorsQxbItemLogs);
}
