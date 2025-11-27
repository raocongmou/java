package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInvoices1pending;
import org.dromara.system.domain.vo.IeInvoices1pendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 单证受理额外信息Mapper接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Mapper
public interface IeInvoices1pendingMapper extends BaseMapperPlus<IeInvoices1pending, IeInvoices1pendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInvoices1pendings
     * @return
    */
    boolean saveBatchCom(List<IeInvoices1pending> IeInvoices1pendings);
}
