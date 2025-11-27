package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeProtocolrate;
import org.dromara.system.domain.vo.IeProtocolrateVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 出口协议明细表Mapper接口
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Mapper
public interface IeProtocolrateMapper extends BaseMapperPlus<IeProtocolrate, IeProtocolrateVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeProtocolrates
     * @return
    */
    boolean saveBatchCom(List<IeProtocolrate> IeProtocolrates);
}
