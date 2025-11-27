package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeWindcontrolAttention;
import org.dromara.system.domain.vo.IeWindcontrolAttentionVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 持续关注Mapper接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Mapper
public interface IeWindcontrolAttentionMapper extends BaseMapperPlus<IeWindcontrolAttention, IeWindcontrolAttentionVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeWindcontrolAttentions
     * @return
    */
    boolean saveBatchCom(List<IeWindcontrolAttention> IeWindcontrolAttentions);
}
