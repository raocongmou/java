package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendcontpersonpending;
import org.dromara.system.domain.vo.IeVendcontpersonpendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品准入联系信息Mapper接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Mapper
public interface IeVendcontpersonpendingMapper extends BaseMapperPlus<IeVendcontpersonpending, IeVendcontpersonpendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendcontpersonpendings
     * @return
    */
    boolean saveBatchCom(List<IeVendcontpersonpending> IeVendcontpersonpendings);
}
