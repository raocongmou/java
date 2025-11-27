package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.DecMatchS;
import org.dromara.system.domain.vo.DecMatchSVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 报关单匹配Mapper接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Mapper
public interface DecMatchSMapper extends BaseMapperPlus<DecMatchS, DecMatchSVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param DecMatchSs
     * @return
    */
    boolean saveBatchCom(List<DecMatchS> DecMatchSs);
}
