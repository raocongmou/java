package org.dromara.system.service;

import org.dromara.system.domain.IeWindcontrolReasonDetail;
import org.dromara.system.domain.vo.IeWindcontrolReasonDetailVo;
import org.dromara.system.domain.bo.IeWindcontrolReasonDetailBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风控事由明细Service接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
public interface IIeWindcontrolReasonDetailService {

    /**
     * 查询风控事由明细
     *
     * @param pkid 主键
     * @return 风控事由明细
     */
    IeWindcontrolReasonDetailVo queryById(Long pkid);

    /**
     * 分页查询风控事由明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控事由明细分页列表
     */
    TableDataInfo<IeWindcontrolReasonDetailVo> queryPageList(IeWindcontrolReasonDetailBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风控事由明细列表
     *
     * @param bo 查询条件
     * @return 风控事由明细列表
     */
    List<IeWindcontrolReasonDetailVo> queryList(IeWindcontrolReasonDetailBo bo);

    /**
     * 新增风控事由明细
     *
     * @param bo 风控事由明细
     * @return 是否新增成功
     */
    Boolean insertByBo(IeWindcontrolReasonDetailBo bo);

    /**
     * 修改风控事由明细
     *
     * @param bo 风控事由明细
     * @return 是否修改成功
     */
    Boolean updateByBo(IeWindcontrolReasonDetailBo bo);

    /**
     * 校验并批量删除风控事由明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean deleteByFpkid(Collection<Long> fPkids);
    boolean insertBatch(List<IeWindcontrolReasonDetailBo> IeWindcontrolReasonDetailBos);

    void updateBatch(List<IeWindcontrolReasonDetailBo> updateIeWindcontrolReasonDetails);
}
