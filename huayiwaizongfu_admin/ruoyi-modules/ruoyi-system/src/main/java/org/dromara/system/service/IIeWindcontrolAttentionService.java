package org.dromara.system.service;

import org.dromara.system.domain.IeWindcontrolAttention;
import org.dromara.system.domain.vo.IeWindcontrolAttentionVo;
import org.dromara.system.domain.bo.IeWindcontrolAttentionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 持续关注Service接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
public interface IIeWindcontrolAttentionService {

    /**
     * 查询持续关注
     *
     * @param pkid 主键
     * @return 持续关注
     */
    IeWindcontrolAttentionVo queryById(Long pkid);

    /**
     * 分页查询持续关注列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 持续关注分页列表
     */
    TableDataInfo<IeWindcontrolAttentionVo> queryPageList(IeWindcontrolAttentionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的持续关注列表
     *
     * @param bo 查询条件
     * @return 持续关注列表
     */
    List<IeWindcontrolAttentionVo> queryList(IeWindcontrolAttentionBo bo);

    /**
     * 新增持续关注
     *
     * @param bo 持续关注
     * @return 是否新增成功
     */
    Boolean insertByBo(IeWindcontrolAttentionBo bo);

    /**
     * 修改持续关注
     *
     * @param bo 持续关注
     * @return 是否修改成功
     */
    Boolean updateByBo(IeWindcontrolAttentionBo bo);

    /**
     * 校验并批量删除持续关注信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeWindcontrolAttentionBo> IeWindcontrolAttentionBos);

    void updateBatch(List<IeWindcontrolAttentionBo> updateIeWindcontrolAttentions);
}
