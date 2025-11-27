package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.PubStatexNew;
import org.dromara.system.domain.vo.PubStatexNewVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内省信息Mapper接口
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Mapper
public interface PubStatexNewMapper extends BaseMapperPlus<PubStatexNew, PubStatexNewVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubStatexNews
     * @return
    */
    boolean saveBatchCom(List<PubStatexNew> PubStatexNews);
}
