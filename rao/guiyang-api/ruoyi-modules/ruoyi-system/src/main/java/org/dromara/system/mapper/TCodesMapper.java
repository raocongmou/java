package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.TCodes;
import org.dromara.system.domain.vo.TCodesVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 海关基础数据详情Mapper接口
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Mapper
public interface TCodesMapper extends BaseMapperPlus<TCodes, TCodesVo> {

}
