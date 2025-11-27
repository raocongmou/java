package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsTax;
import org.dromara.system.domain.vo.IeVendorsTaxVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 启信宝税务信息Mapper接口
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Mapper
public interface IeVendorsTaxMapper extends BaseMapperPlus<IeVendorsTax, IeVendorsTaxVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsTaxs
     * @return
    */
    boolean saveBatchCom(List<IeVendorsTax> IeVendorsTaxs);
}
