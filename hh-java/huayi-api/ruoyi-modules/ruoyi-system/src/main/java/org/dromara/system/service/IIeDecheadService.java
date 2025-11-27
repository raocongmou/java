package org.dromara.system.service;

import org.dromara.system.domain.IeDechead;
import org.dromara.system.domain.vo.IeDecheadVo;
import org.dromara.system.domain.bo.IeDecheadBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 进出口报关单Service接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
public interface IIeDecheadService {

    /**
     * 查询进出口报关单
     *
     * @param pkid 主键
     * @return 进出口报关单
     */
    IeDecheadVo queryById(Long pkid);

    /**
     * 分页查询进出口报关单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进出口报关单分页列表
     */
    TableDataInfo<IeDecheadVo> queryPageList(IeDecheadBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进出口报关单列表
     *
     * @param bo 查询条件
     * @return 进出口报关单列表
     */
    List<IeDecheadVo> queryList(IeDecheadBo bo);

    /**
     * 新增进出口报关单
     *
     * @param bo 进出口报关单
     * @return 是否新增成功
     */
    Boolean insertByBo(IeDecheadBo bo);

    /**
     * 修改进出口报关单
     *
     * @param bo 进出口报关单
     * @return 是否修改成功
     */
    Boolean updateByBo(IeDecheadBo bo);

    /**
     * 校验并批量删除进出口报关单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeDecheadBo> IeDecheadBos);
}
