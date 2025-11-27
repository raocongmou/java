package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeTransportcot;
import org.dromara.system.domain.vo.IeTransportcotVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 运输公司Mapper接口
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Mapper
public interface IeTransportcotMapper extends BaseMapperPlus<IeTransportcot, IeTransportcotVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeTransportcots
     * @return
    */
    boolean saveBatchCom(List<IeTransportcot> IeTransportcots);
}
