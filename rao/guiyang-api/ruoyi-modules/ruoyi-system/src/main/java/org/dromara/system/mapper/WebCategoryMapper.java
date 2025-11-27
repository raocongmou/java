package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.WebCategory;
import org.dromara.system.domain.vo.WebCategoryVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 产品分类Mapper接口
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Mapper
public interface WebCategoryMapper extends BaseMapperPlus<WebCategory, WebCategoryVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param WebCategorys
     * @return
    */
    boolean saveBatchCom(List<WebCategory> WebCategorys);
}
