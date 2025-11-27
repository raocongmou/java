package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.PubCityx;
import org.dromara.system.domain.vo.PubCityxVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 城市信息Mapper接口
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Mapper
public interface PubCityxMapper extends BaseMapperPlus<PubCityx, PubCityxVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubCityxs
     * @return
    */
    boolean saveBatchCom(List<PubCityx> PubCityxs);
}
