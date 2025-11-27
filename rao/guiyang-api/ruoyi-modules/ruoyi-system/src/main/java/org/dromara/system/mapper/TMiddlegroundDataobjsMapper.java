package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.TMiddlegroundDataobjs;
import org.dromara.system.domain.vo.TMiddlegroundDataobjsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 控制台基础数据分类Mapper接口
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Mapper
public interface TMiddlegroundDataobjsMapper extends BaseMapperPlus<TMiddlegroundDataobjs, TMiddlegroundDataobjsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param TMiddlegroundDataobjss
     * @return
    */
    boolean saveBatchCom(List<TMiddlegroundDataobjs> TMiddlegroundDataobjss);
}
