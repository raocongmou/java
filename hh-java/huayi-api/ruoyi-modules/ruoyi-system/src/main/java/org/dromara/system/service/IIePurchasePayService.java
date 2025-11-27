package org.dromara.system.service;

import org.dromara.system.domain.IePurchasePay;
import org.dromara.system.domain.vo.IePurchasePayVo;
import org.dromara.system.domain.bo.IePurchasePayBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内采购合同-预计付款Service接口
 *
 * @author Xsx
 * @date 2025-01-17
 */
public interface IIePurchasePayService {

    /**
     * 查询国内采购合同-预计付款
     *
     * @param MID 主键
     * @return 国内采购合同-预计付款
     */
    IePurchasePayVo queryById(Long MID);

    /**
     * 分页查询国内采购合同-预计付款列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-预计付款分页列表
     */
    TableDataInfo<IePurchasePayVo> queryPageList(IePurchasePayBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内采购合同-预计付款列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-预计付款列表
     */
    List<IePurchasePayVo> queryList(IePurchasePayBo bo);

    /**
     * 新增国内采购合同-预计付款
     *
     * @param bo 国内采购合同-预计付款
     * @return 是否新增成功
     */
    Boolean insertByBo(IePurchasePayBo bo);

    /**
     * 修改国内采购合同-预计付款
     *
     * @param bo 国内采购合同-预计付款
     * @return 是否修改成功
     */
    Boolean updateByBo(IePurchasePayBo bo);

    /**
     * 校验并批量删除国内采购合同-预计付款信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IePurchasePayBo> IePurchasePayBos);
}
