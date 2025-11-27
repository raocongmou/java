package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.AcctCurrencyDictUserSort;
import org.dromara.system.domain.vo.AcctCurrencyDictUserSortVo;

/**
 * 用户货币字典设置Mapper接口
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Mapper
public interface AcctCurrencyDictUserSortMapper extends BaseMapperPlus<AcctCurrencyDictUserSort, AcctCurrencyDictUserSortVo> {

}
