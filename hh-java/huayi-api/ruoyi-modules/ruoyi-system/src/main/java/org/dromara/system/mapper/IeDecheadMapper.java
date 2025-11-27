package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeDechead;
import org.dromara.system.domain.vo.IeDecheadVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 进出口报关单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Mapper
public interface IeDecheadMapper extends BaseMapperPlus<IeDechead, IeDecheadVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeDecheads
     * @return
    */
    boolean saveBatchCom(List<IeDechead> IeDecheads);
}
