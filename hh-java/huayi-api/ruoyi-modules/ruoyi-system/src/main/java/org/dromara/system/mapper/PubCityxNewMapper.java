package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.PubCityxNew;
import org.dromara.system.domain.vo.PubCityxNewVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内市名称Mapper接口
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Mapper
public interface PubCityxNewMapper extends BaseMapperPlus<PubCityxNew, PubCityxNewVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubCityxNews
     * @return
    */
    boolean saveBatchCom(List<PubCityxNew> PubCityxNews);
}
