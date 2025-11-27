package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.PubCountryx;
import org.dromara.system.domain.vo.PubCountryxVo;

import java.util.List;

/**
 * 国家地区Mapper接口
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Mapper
public interface PubCountryxMapper extends BaseMapperPlus<PubCountryx, PubCountryxVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubCountryxs
     * @return
    */
    boolean saveBatchCom(List<PubCountryx> PubCountryxs);

    List<PubCountryxVo> getlistbyzhou();
}
