package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.PubStatex;
import org.dromara.system.domain.vo.PubStatexVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 公共州/省Mapper接口
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Mapper
public interface PubStatexMapper extends BaseMapperPlus<PubStatex, PubStatexVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubStatexs
     * @return
    */
    boolean saveBatchCom(List<PubStatex> PubStatexs);
}
