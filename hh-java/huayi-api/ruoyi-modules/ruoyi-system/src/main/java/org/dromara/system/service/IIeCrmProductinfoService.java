package org.dromara.system.service;

import org.dromara.system.domain.IeCrmProductinfo;
import org.dromara.system.domain.vo.IeCrmProductinfoVo;
import org.dromara.system.domain.bo.IeCrmProductinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 客户商品Service接口
 *
 * @author Xsx
 * @date 2025-02-22
 */
public interface IIeCrmProductinfoService {

    /**
     * 查询客户商品
     *
     * @param mid 主键
     * @return 客户商品
     */
    IeCrmProductinfoVo queryById(Long mid);

    /**
     * 分页查询客户商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户商品分页列表
     */
    TableDataInfo<IeCrmProductinfoVo> queryPageList(IeCrmProductinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的客户商品列表
     *
     * @param bo 查询条件
     * @return 客户商品列表
     */
    List<IeCrmProductinfoVo> queryList(IeCrmProductinfoBo bo);

    /**
     * 新增客户商品
     *
     * @param bo 客户商品
     * @return 是否新增成功
     */
    Boolean insertByBo(IeCrmProductinfoBo bo);

    /**
     * 修改客户商品
     *
     * @param bo 客户商品
     * @return 是否修改成功
     */
    Boolean updateByBo(IeCrmProductinfoBo bo);

    /**
     * 校验并批量删除客户商品信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeCrmProductinfoBo> IeCrmProductinfoBos);

    TableDataInfo<IeCrmProductinfoVo> queryPageListByEmpno(IeCrmProductinfoBo bo, PageQuery pageQuery);
}
