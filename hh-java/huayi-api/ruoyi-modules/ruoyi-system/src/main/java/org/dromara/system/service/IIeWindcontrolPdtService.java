package org.dromara.system.service;

import org.dromara.system.domain.IeWindcontrolPdt;
import org.dromara.system.domain.vo.IeWindcontrolPdtVo;
import org.dromara.system.domain.bo.IeWindcontrolPdtBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风控商品大类Service接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
public interface IIeWindcontrolPdtService {

    /**
     * 查询风控商品大类
     *
     * @param pkid 主键
     * @return 风控商品大类
     */
    IeWindcontrolPdtVo queryById(Long pkid);

    /**
     * 分页查询风控商品大类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控商品大类分页列表
     */
    TableDataInfo<IeWindcontrolPdtVo> queryPageList(IeWindcontrolPdtBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风控商品大类列表
     *
     * @param bo 查询条件
     * @return 风控商品大类列表
     */
    List<IeWindcontrolPdtVo> queryList(IeWindcontrolPdtBo bo);

    /**
     * 新增风控商品大类
     *
     * @param bo 风控商品大类
     * @return 是否新增成功
     */
    Boolean insertByBo(IeWindcontrolPdtBo bo);

    /**
     * 修改风控商品大类
     *
     * @param bo 风控商品大类
     * @return 是否修改成功
     */
    Boolean updateByBo(IeWindcontrolPdtBo bo);

    /**
     * 校验并批量删除风控商品大类信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeWindcontrolPdtBo> IeWindcontrolPdtBos);

    void updateBatch(List<IeWindcontrolPdtBo> updateIeWindcontrolPdts);
}
