package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeNegotbank;
import org.dromara.system.domain.vo.IeNegotbankVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author Xsx
 * @date 2025-01-27
 */
@Mapper
public interface IeNegotbankMapper extends BaseMapperPlus<IeNegotbank, IeNegotbankVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeNegotbanks
     * @return
    */
    boolean saveBatchCom(List<IeNegotbank> IeNegotbanks);
}
