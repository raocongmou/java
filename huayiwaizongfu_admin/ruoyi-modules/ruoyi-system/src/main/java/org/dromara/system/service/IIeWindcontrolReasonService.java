package org.dromara.system.service;

import org.dromara.system.domain.IeWindcontrolReason;
import org.dromara.system.domain.vo.IeWindcontrolReasonVo;
import org.dromara.system.domain.bo.IeWindcontrolReasonBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风控事由Service接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
public interface IIeWindcontrolReasonService {

    /**
     * 查询风控事由
     *
     * @param pkid 主键
     * @return 风控事由
     */
    IeWindcontrolReasonVo queryById(Long pkid);

    /**
     * 分页查询风控事由列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控事由分页列表
     */
    TableDataInfo<IeWindcontrolReasonVo> queryPageList(IeWindcontrolReasonBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风控事由列表
     *
     * @param bo 查询条件
     * @return 风控事由列表
     */
    List<IeWindcontrolReasonVo> queryList(IeWindcontrolReasonBo bo);

    /**
     * 新增风控事由
     *
     * @param bo 风控事由
     * @return 是否新增成功
     */
    Boolean insertByBo(IeWindcontrolReasonBo bo);

    /**
     * 修改风控事由
     *
     * @param bo 风控事由
     * @return 是否修改成功
     */
    Boolean updateByBo(IeWindcontrolReasonBo bo);

    /**
     * 校验并批量删除风控事由信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeWindcontrolReasonBo> IeWindcontrolReasonBos);

    void updateBatch(List<IeWindcontrolReasonBo> updateIeWindcontrolReasons);
}
