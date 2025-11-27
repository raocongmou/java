package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.DecList;
import org.dromara.system.domain.vo.DecListVo;

/**
 * 报关单商品Mapper接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Mapper
public interface DecListMapper extends BaseMapperPlus<DecList, DecListVo> {

}
