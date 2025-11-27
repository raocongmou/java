package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.AcctCurrencycode;
import org.dromara.system.domain.vo.AcctCurrencycodeVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 币种Mapper接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Mapper
public interface AcctCurrencycodeMapper extends BaseMapperPlus<AcctCurrencycode, AcctCurrencycodeVo> {


    int deleteByCurrencycodeS(List<String> currencycodes);

}
