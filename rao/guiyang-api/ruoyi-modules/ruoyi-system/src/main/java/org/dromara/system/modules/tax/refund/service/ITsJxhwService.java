package org.dromara.system.modules.tax.refund.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.modules.tax.refund.domain.bo.DeclarationMatchListBo;
import org.dromara.system.modules.tax.refund.domain.bo.TsJxhwBo;
import org.dromara.system.modules.tax.refund.domain.vo.TsJxhwVo;

import java.util.Collection;
import java.util.List;

/**
 * ts_jxhwService接口
 *
 * @author xy
 * @date 2025-05-12
 */
public interface ITsJxhwService {

    /**
     * 查询ts_jxhw
     *
     * @param pkid 主键
     * @return ts_jxhw
     */
    TsJxhwVo queryById(Long pkid);

    /**
     * 分页查询ts_jxhw列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return ts_jxhw分页列表
     */
    TableDataInfo<TsJxhwVo> queryPageList(TsJxhwBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的ts_jxhw列表
     *
     * @param bo 查询条件
     * @return ts_jxhw列表
     */
    List<TsJxhwVo> queryList(TsJxhwBo bo);


    /**
     * 新增ts_jxhw
     *
     * @param bo ts_jxhw
     * @return 是否新增成功
     */
    Boolean insertByBo(TsJxhwBo bo);

    /**
     * 修改ts_jxhw
     *
     * @param bo ts_jxhw
     * @return 是否修改成功
     */
    Boolean updateByBo(TsJxhwBo bo);

    /**
     * 校验并批量删除ts_jxhw信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<TsJxhwBo> TsJxhwBos);
    List<TsJxhwVo> insertOrUpdateBatchVo(List<TsJxhwVo> TsJxhwVos);

    TableDataInfo<TsJxhwVo> queryDeclarationMatchList(DeclarationMatchListBo bo);

    void deleteBatchByIds(List<Long> collect);
}
