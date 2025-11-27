package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsGszm;
import org.dromara.system.domain.vo.IeVendorsGszmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 启信宝主Mapper接口
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Mapper
public interface IeVendorsGszmMapper extends BaseMapperPlus<IeVendorsGszm, IeVendorsGszmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsGszms
     * @return
    */
    boolean saveBatchCom(List<IeVendorsGszm> IeVendorsGszms);
}
