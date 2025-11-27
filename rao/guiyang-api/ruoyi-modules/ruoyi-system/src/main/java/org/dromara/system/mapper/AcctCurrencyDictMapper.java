package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.AcctCurrencyDict;
import org.dromara.system.domain.vo.AcctCurrencyDictVo;

/**
 * 币种字典Mapper接口
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Mapper
public interface AcctCurrencyDictMapper extends BaseMapperPlus<AcctCurrencyDict, AcctCurrencyDictVo> {

}
