package org.dromara.system.service;

import org.dromara.system.domain.THscodeFlNew;
import org.dromara.system.domain.vo.THscodeFlNewVo;
import org.dromara.system.domain.bo.THscodeFlNewBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品大类Service接口
 *
 * @author Xsx
 * @date 2025-01-25
 */
public interface ITHscodeFlNewService {

    /**
     * 查询商品大类
     *
     * @param type 主键
     * @return 商品大类
     */
    THscodeFlNewVo queryById(String type);

    /**
     * 分页查询商品大类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品大类分页列表
     */
    TableDataInfo<THscodeFlNewVo> queryPageList(THscodeFlNewBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品大类列表
     *
     * @param bo 查询条件
     * @return 商品大类列表
     */
    List<THscodeFlNewVo> queryList(THscodeFlNewBo bo);

    /**
     * 新增商品大类
     *
     * @param bo 商品大类
     * @return 是否新增成功
     */
    Boolean insertByBo(THscodeFlNewBo bo);

    /**
     * 修改商品大类
     *
     * @param bo 商品大类
     * @return 是否修改成功
     */
    Boolean updateByBo(THscodeFlNewBo bo);

    /**
     * 校验并批量删除商品大类信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<THscodeFlNewBo> THscodeFlNewBos);

    THscodeFlNewVo getOne(String hscode);

    TableDataInfo<THscodeFlNewVo> queryPageListonlycode(THscodeFlNewBo bo, PageQuery pageQuery);
}
