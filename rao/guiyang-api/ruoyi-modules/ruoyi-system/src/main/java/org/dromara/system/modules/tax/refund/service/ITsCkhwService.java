package org.dromara.system.modules.tax.refund.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.modules.tax.refund.domain.bo.DeclarationMatchListBo;
import org.dromara.system.modules.tax.refund.domain.bo.TsCkhwBo;
import org.dromara.system.modules.tax.refund.domain.vo.TsCkhwVo;

import java.util.Collection;
import java.util.List;

/**
 * ckhwService接口
 *
 * @author Xsx
 * @date 2025-05-12
 */
public interface ITsCkhwService {

    /**
     * 查询ckhw
     *
     * @param pkid 主键
     * @return ckhw
     */
    TsCkhwVo queryById(Long pkid);

    /**
     * 分页查询ckhw列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return ckhw分页列表
     */
    TableDataInfo<TsCkhwVo> queryPageList(TsCkhwBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的ckhw列表
     *
     * @param bo 查询条件
     * @return ckhw列表
     */
    List<TsCkhwVo> queryList(TsCkhwBo bo);

    /**
     * 新增ckhw
     *
     * @param bo ckhw
     * @return 是否新增成功
     */
    Boolean insertByBo(TsCkhwBo bo);

    /**
     * 修改ckhw
     *
     * @param bo ckhw
     * @return 是否修改成功
     */
    Boolean updateByBo(TsCkhwBo bo);

    /**
     * 校验并批量删除ckhw信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<TsCkhwBo> tsCkhwBos);
    List<TsCkhwVo>   insertOrUpdateBatchVo(List<TsCkhwVo> tsCkhwVos);
    void officialDeclarationBatch(List<Integer> ids);

    void revocationDeclarationBatch(List<Integer> ids);

    TableDataInfo<TsCkhwVo> queryDeclarationMatchList(DeclarationMatchListBo bo);

    Long queryCount(TsCkhwBo bo);

    void deleteBatchByIds(List<Long> collect);
}
