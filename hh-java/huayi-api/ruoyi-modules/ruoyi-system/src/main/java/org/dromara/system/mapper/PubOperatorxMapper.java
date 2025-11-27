package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.PubOperatorx;
import org.dromara.system.domain.vo.PubOperatorxVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 账号登录信息Mapper接口
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Mapper
public interface PubOperatorxMapper extends BaseMapperPlus<PubOperatorx, PubOperatorxVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubOperatorxs
     * @return
    */
    boolean saveBatchCom(List<PubOperatorx> PubOperatorxs);
}
