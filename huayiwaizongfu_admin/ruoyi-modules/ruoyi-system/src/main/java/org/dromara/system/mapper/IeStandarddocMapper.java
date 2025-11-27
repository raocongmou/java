package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeStandarddoc;
import org.dromara.system.domain.vo.IeStandarddocVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 单据编号表Mapper接口
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Mapper
public interface IeStandarddocMapper extends BaseMapperPlus<IeStandarddoc, IeStandarddocVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeStandarddocs
     * @return
    */
//    boolean saveBatchCom(List<IeStandarddoc> IeStandarddocs);
}
