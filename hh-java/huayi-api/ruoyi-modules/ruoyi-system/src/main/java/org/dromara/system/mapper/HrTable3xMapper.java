package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HrTable3x;
import org.dromara.system.domain.vo.HrTable3xVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 用户属性Mapper接口
 *
 * @author Xsx
 * @date 2025-02-26
 */
@Mapper
public interface HrTable3xMapper extends BaseMapperPlus<HrTable3x, HrTable3xVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HrTable3xs
     * @return
    */
    boolean saveBatchCom(List<HrTable3x> HrTable3xs);
}
