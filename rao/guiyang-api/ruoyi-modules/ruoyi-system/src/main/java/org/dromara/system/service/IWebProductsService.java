package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.WebProducts;
import org.dromara.system.domain.vo.WebProductsVo;
import org.dromara.system.domain.bo.WebProductsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 产品主Service接口
 *
 * @author Xsx
 * @date 2025-10-14
 */
public interface IWebProductsService {

    /**
     * 查询产品主
     *
     * @param productsId 主键
     * @return 产品主
     */
    WebProductsVo queryById(Long productsId);

    /**
     * 分页查询产品主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 产品主分页列表
     */
    TableDataInfo<WebProductsVo> queryPageList(WebProductsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的产品主列表
     *
     * @param bo 查询条件
     * @return 产品主列表
     */
    List<WebProductsVo> queryList(WebProductsBo bo);

    /**
     * 新增产品主
     *
     * @param bo 产品主
     * @return 是否新增成功
     */
    Boolean insertByBo(WebProductsBo bo);

    /**
     * 修改产品主
     *
     * @param bo 产品主
     * @return 是否修改成功
     */
    Boolean updateByBo(WebProductsBo bo);

    /**
     * 校验并批量删除产品主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<WebProductsBo> WebProductsBos);

    int edit(JSONObject param);

    int add(JSONObject param);

    int updateStatus(Long categoryId, Integer status);
}
