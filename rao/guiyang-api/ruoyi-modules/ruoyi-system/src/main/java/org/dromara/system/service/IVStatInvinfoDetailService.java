package org.dromara.system.service;

import org.dromara.system.domain.VStatInvinfoDetail;
import org.dromara.system.domain.vo.VStatInvinfoDetailVo;
import org.dromara.system.domain.bo.VStatInvinfoDetailBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 报表出口单证明细Service接口
 *
 * @author Xsx
 * @date 2025-07-30
 */
public interface IVStatInvinfoDetailService {

    /**
     * 查询报表出口单证明细
     *
     * @param id 主键
     * @return 报表出口单证明细
     */
    VStatInvinfoDetailVo queryById(Long id);

    /**
     * 分页查询报表出口单证明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报表出口单证明细分页列表
     */
    TableDataInfo<VStatInvinfoDetailVo> queryPageList(VStatInvinfoDetailBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的报表出口单证明细列表
     *
     * @param bo 查询条件
     * @return 报表出口单证明细列表
     */
    List<VStatInvinfoDetailVo> queryList(VStatInvinfoDetailBo bo);

    /**
     * 新增报表出口单证明细
     *
     * @param bo 报表出口单证明细
     * @return 是否新增成功
     */
    Boolean insertByBo(VStatInvinfoDetailBo bo);

    /**
     * 修改报表出口单证明细
     *
     * @param bo 报表出口单证明细
     * @return 是否修改成功
     */
    Boolean updateByBo(VStatInvinfoDetailBo bo);

    /**
     * 校验并批量删除报表出口单证明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<VStatInvinfoDetailBo> VStatInvinfoDetailBos);

    TableDataInfo<VStatInvinfoDetailVo> queryPageDetailList(VStatInvinfoDetailBo bo, PageQuery pageQuery);
}
