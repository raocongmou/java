package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.WebProducts;
import org.dromara.system.domain.vo.WebProductsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 产品主Mapper接口
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Mapper
public interface WebProductsMapper extends BaseMapperPlus<WebProducts, WebProductsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param WebProductss
     * @return
    */
    boolean saveBatchCom(List<WebProducts> WebProductss);

    Page<WebProductsVo> selectVoPageEx(@Param("page") Page<?> page,
                                       @Param("ew") Wrapper<WebProducts> wrapper);

    List<WebProducts> selectByCategory(Long categoryId);

    WebProductsVo selectVoByIdEx(Long productsId);
}
