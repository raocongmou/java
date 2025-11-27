package org.dromara.system.service;

import org.dromara.system.domain.IeFinancManagementm;
import org.dromara.system.domain.vo.IeFinancManagementmVo;
import org.dromara.system.domain.bo.IeFinancManagementmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 还款明细Service接口
 *
 * @author Xsx
 * @date 2025-01-24
 */
public interface IIeFinancManagementmService {

    /**
     * 查询还款明细
     *
     * @param pkid 主键
     * @return 还款明细
     */
    IeFinancManagementmVo queryById(Long pkid);

    /**
     * 分页查询还款明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 还款明细分页列表
     */
    TableDataInfo<IeFinancManagementmVo> queryPageList(IeFinancManagementmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的还款明细列表
     *
     * @param bo 查询条件
     * @return 还款明细列表
     */
    List<IeFinancManagementmVo> queryList(IeFinancManagementmBo bo);

    /**
     * 新增还款明细
     *
     * @param bo 还款明细
     * @return 是否新增成功
     */
    Boolean insertByBo(IeFinancManagementmBo bo);

    /**
     * 修改还款明细
     *
     * @param bo 还款明细
     * @return 是否修改成功
     */
    Boolean updateByBo(IeFinancManagementmBo bo);

    /**
     * 校验并批量删除还款明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeFinancManagementmBo> IeFinancManagementmBos);



    String paymentByPkid(Long pkid);
}
