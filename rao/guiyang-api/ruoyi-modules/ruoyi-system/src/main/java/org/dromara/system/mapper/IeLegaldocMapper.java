package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeLegaldoc;
import org.dromara.system.domain.vo.IeLegaldocVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 条款Mapper接口
 *
 * @author Xsx
 * @date 2025-02-19
 */
@Mapper
public interface IeLegaldocMapper extends BaseMapperPlus<IeLegaldoc, IeLegaldocVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeLegaldocs
     * @return
    */
    boolean saveBatchCom(List<IeLegaldoc> IeLegaldocs);
}
