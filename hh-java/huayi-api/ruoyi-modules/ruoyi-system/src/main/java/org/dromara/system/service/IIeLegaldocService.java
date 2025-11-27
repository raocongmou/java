package org.dromara.system.service;

import org.dromara.system.domain.IeLegaldoc;
import org.dromara.system.domain.vo.IeLegaldocVo;
import org.dromara.system.domain.bo.IeLegaldocBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 条款Service接口
 *
 * @author Xsx
 * @date 2025-02-19
 */
public interface IIeLegaldocService {

    /**
     * 查询条款
     *
     * @param LglDocId 主键
     * @return 条款
     */
    IeLegaldocVo queryById(Long LglDocId);

    /**
     * 分页查询条款列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 条款分页列表
     */
    TableDataInfo<IeLegaldocVo> queryPageList(IeLegaldocBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的条款列表
     *
     * @param bo 查询条件
     * @return 条款列表
     */
    List<IeLegaldocVo> queryList(IeLegaldocBo bo);

    /**
     * 新增条款
     *
     * @param bo 条款
     * @return 是否新增成功
     */
    Boolean insertByBo(IeLegaldocBo bo);

    /**
     * 修改条款
     *
     * @param bo 条款
     * @return 是否修改成功
     */
    Boolean updateByBo(IeLegaldocBo bo);

    /**
     * 校验并批量删除条款信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeLegaldocBo> IeLegaldocBos);
}
