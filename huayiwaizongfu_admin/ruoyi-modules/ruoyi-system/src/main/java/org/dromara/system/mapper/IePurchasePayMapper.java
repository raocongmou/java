package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IePurchasePay;
import org.dromara.system.domain.vo.IePurchasePayVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内采购合同-预计付款Mapper接口
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Mapper
public interface IePurchasePayMapper extends BaseMapperPlus<IePurchasePay, IePurchasePayVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePurchasePays
     * @return
    */
    boolean saveBatchCom(List<IePurchasePay> IePurchasePays);
}
