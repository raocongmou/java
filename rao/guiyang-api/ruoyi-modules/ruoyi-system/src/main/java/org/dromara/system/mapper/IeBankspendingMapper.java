package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeBankspending;
import org.dromara.system.domain.vo.IeBankspendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品准入多银行信息Mapper接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Mapper
public interface IeBankspendingMapper extends BaseMapperPlus<IeBankspending, IeBankspendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeBankspendings
     * @return
    */
    boolean saveBatchCom(List<IeBankspending> IeBankspendings);
}
