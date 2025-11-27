package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsDevelop;
import org.dromara.system.domain.vo.IeVendorsDevelopVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 启信宝对外投资Mapper接口
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Mapper
public interface IeVendorsDevelopMapper extends BaseMapperPlus<IeVendorsDevelop, IeVendorsDevelopVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsDevelops
     * @return
    */
    boolean saveBatchCom(List<IeVendorsDevelop> IeVendorsDevelops);
}
