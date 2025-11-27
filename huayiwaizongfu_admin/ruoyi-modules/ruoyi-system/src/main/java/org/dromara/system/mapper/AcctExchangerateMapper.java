package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.AcctExchangerate;
import org.dromara.system.domain.vo.AcctExchangerateVo;

/**
 * 汇率Mapper接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Mapper
public interface AcctExchangerateMapper extends BaseMapperPlus<AcctExchangerate, AcctExchangerateVo> {

}
