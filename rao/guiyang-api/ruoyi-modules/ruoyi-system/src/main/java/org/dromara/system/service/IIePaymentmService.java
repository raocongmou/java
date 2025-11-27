package org.dromara.system.service;

import org.dromara.system.domain.IePaymentm;
import org.dromara.system.domain.vo.IePaymentmVo;
import org.dromara.system.domain.bo.IePaymentmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 付款单子表Service接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
public interface IIePaymentmService {

    /**
     * 查询付款单子表
     *
     * @param PaymentMID 主键
     * @return 付款单子表
     */
    IePaymentmVo queryById(Long PaymentMID);

    /**
     * 分页查询付款单子表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单子表分页列表
     */
    TableDataInfo<IePaymentmVo> queryPageList(IePaymentmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的付款单子表列表
     *
     * @param bo 查询条件
     * @return 付款单子表列表
     */
    List<IePaymentmVo> queryList(IePaymentmBo bo);

    /**
     * 新增付款单子表
     *
     * @param bo 付款单子表
     * @return 是否新增成功
     */
    Boolean insertByBo(IePaymentmBo bo);

    /**
     * 修改付款单子表
     *
     * @param bo 付款单子表
     * @return 是否修改成功
     */
    Boolean updateByBo(IePaymentmBo bo);

    /**
     * 校验并批量删除付款单子表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IePaymentmBo> IePaymentmBos);
}
