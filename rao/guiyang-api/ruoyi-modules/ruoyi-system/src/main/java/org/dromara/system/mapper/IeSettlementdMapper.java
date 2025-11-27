package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeSettlementd;
import org.dromara.system.domain.vo.IeSettlementdVo;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Mapper
public interface IeSettlementdMapper extends BaseMapperPlus<IeSettlementd, IeSettlementdVo> {

    boolean saveBatch(List<IeSettlementd> list);

}
