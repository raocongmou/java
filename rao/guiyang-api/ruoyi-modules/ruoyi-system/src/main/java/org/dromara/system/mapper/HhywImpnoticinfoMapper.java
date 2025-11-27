package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywImpnoticinfo;
import org.dromara.system.domain.vo.HhywImpnoticinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 联系信息明细表Mapper接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Mapper
public interface HhywImpnoticinfoMapper extends BaseMapperPlus<HhywImpnoticinfo, HhywImpnoticinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpnoticinfos
     * @return
    */
    boolean saveBatchCom(List<HhywImpnoticinfo> HhywImpnoticinfos);
}
