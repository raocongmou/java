package org.dromara.system.service;

import org.dromara.system.domain.WebCategory;
import org.dromara.system.domain.vo.WebCategoryVo;
import org.dromara.system.domain.bo.WebCategoryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 产品分类Service接口
 *
 * @author Xsx
 * @date 2025-10-14
 */
public interface IWebCategoryService {

    /**
     * 查询产品分类
     *
     * @param categoryId 主键
     * @return 产品分类
     */
    WebCategoryVo queryById(Long categoryId);

    /**
     * 分页查询产品分类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 产品分类分页列表
     */
    TableDataInfo<WebCategoryVo> queryPageList(WebCategoryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的产品分类列表
     *
     * @param bo 查询条件
     * @return 产品分类列表
     */
    List<WebCategoryVo> queryList(WebCategoryBo bo);

    /**
     * 新增产品分类
     *
     * @param bo 产品分类
     * @return 是否新增成功
     */
    Boolean insertByBo(WebCategoryBo bo);

    /**
     * 修改产品分类
     *
     * @param bo 产品分类
     * @return 是否修改成功
     */
    Boolean updateByBo(WebCategoryBo bo);

    /**
     * 校验并批量删除产品分类信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<WebCategoryBo> WebCategoryBos);

    int updateStatus(Long categoryId, Integer status);
}
