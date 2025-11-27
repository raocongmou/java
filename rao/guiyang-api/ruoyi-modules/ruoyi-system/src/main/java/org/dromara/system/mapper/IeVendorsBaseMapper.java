package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsBase;
import org.dromara.system.domain.vo.IeVendorsBaseVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 启信宝经营信息Mapper接口
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Mapper
public interface IeVendorsBaseMapper extends BaseMapperPlus<IeVendorsBase, IeVendorsBaseVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsBases
     * @return
    */
    boolean saveBatchCom(List<IeVendorsBase> IeVendorsBases);
}
