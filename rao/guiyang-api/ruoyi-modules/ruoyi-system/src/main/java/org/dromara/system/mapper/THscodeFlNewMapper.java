package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.THscodeFlNew;
import org.dromara.system.domain.vo.THscodeFlNewVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品大类Mapper接口
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Mapper
public interface THscodeFlNewMapper extends BaseMapperPlus<THscodeFlNew, THscodeFlNewVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param THscodeFlNews
     * @return
    */
    boolean saveBatchCom(List<THscodeFlNew> THscodeFlNews);
}
