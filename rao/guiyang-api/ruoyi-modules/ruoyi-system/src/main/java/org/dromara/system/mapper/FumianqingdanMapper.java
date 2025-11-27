package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.Fumianqingdan;
import org.dromara.system.domain.vo.FumianqingdanVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 负面清单Mapper接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Mapper
public interface FumianqingdanMapper extends BaseMapperPlus<Fumianqingdan, FumianqingdanVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param Fumianqingdans
     * @return
    */
    boolean saveBatchCom(List<Fumianqingdan> Fumianqingdans);
}
