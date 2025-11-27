package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HrJobpostx;
import org.dromara.system.domain.vo.HrJobpostxVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Mapper
public interface HrJobpostxMapper extends BaseMapperPlus<HrJobpostx, HrJobpostxVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HrJobpostxs
     * @return
    */
    boolean saveBatchCom(List<HrJobpostx> HrJobpostxs);
}
