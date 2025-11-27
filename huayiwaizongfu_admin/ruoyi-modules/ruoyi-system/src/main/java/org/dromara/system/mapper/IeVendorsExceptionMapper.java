package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsException;
import org.dromara.system.domain.vo.IeVendorsExceptionVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 启信宝融资情况Mapper接口
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Mapper
public interface IeVendorsExceptionMapper extends BaseMapperPlus<IeVendorsException, IeVendorsExceptionVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsExceptions
     * @return
    */
    boolean saveBatchCom(List<IeVendorsException> IeVendorsExceptions);
}
