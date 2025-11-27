package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeCrmCustomers;
import org.dromara.system.domain.vo.IeCrmCustomersVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 客户资料Mapper接口
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Mapper
public interface IeCrmCustomersMapper extends BaseMapperPlus<IeCrmCustomers, IeCrmCustomersVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeCrmCustomerss
     * @return
    */
    boolean saveBatchCom(List<IeCrmCustomers> IeCrmCustomerss);
}
