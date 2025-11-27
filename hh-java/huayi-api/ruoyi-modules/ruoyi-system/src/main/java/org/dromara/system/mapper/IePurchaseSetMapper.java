package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IePurchaseSet;
import org.dromara.system.domain.vo.IePurchaseSetVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内采购合同-预计收汇Mapper接口
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Mapper
public interface IePurchaseSetMapper extends BaseMapperPlus<IePurchaseSet, IePurchaseSetVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePurchaseSets
     * @return
    */
    boolean saveBatchCom(List<IePurchaseSet> IePurchaseSets);
}
