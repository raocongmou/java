package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeWindcontrolReason;
import org.dromara.system.domain.vo.IeWindcontrolReasonVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 风控事由Mapper接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Mapper
public interface IeWindcontrolReasonMapper extends BaseMapperPlus<IeWindcontrolReason, IeWindcontrolReasonVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeWindcontrolReasons
     * @return
    */
    boolean saveBatchCom(List<IeWindcontrolReason> IeWindcontrolReasons);
}
