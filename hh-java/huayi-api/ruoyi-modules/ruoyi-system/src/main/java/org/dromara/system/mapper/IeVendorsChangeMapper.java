package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsChange;
import org.dromara.system.domain.vo.IeVendorsChangeVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 更名信息Mapper接口
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Mapper
public interface IeVendorsChangeMapper extends BaseMapperPlus<IeVendorsChange, IeVendorsChangeVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsChanges
     * @return
    */
    boolean saveBatchCom(List<IeVendorsChange> IeVendorsChanges);
}
