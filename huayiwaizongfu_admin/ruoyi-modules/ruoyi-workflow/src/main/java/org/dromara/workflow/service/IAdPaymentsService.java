package org.dromara.workflow.service;

import org.dromara.workflow.domain.vo.AdPaymentsVo;
import org.dromara.workflow.domain.bo.AdPaymentsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 付款单流程审批Service接口
 *
 * @author Xsx
 * @date 2024-11-27
 */
public interface IAdPaymentsService {

    /**
     * 查询付款单流程审批
     *
     * @param id 主键
     * @return 付款单流程审批
     */
    AdPaymentsVo queryById(Long id);

    /**
     * 分页查询付款单流程审批列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单流程审批分页列表
     */
    TableDataInfo<AdPaymentsVo> queryPageList(AdPaymentsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的付款单流程审批列表
     *
     * @param bo 查询条件
     * @return 付款单流程审批列表
     */
    List<AdPaymentsVo> queryList(AdPaymentsBo bo);

    /**
     * 新增付款单流程审批
     *
     * @param bo 付款单流程审批
     * @return 是否新增成功
     */
    AdPaymentsVo insertByBo(AdPaymentsBo bo);

    /**
     * 修改付款单流程审批
     *
     * @param bo 付款单流程审批
     * @return 是否修改成功
     */
    Boolean updateByBo(AdPaymentsBo bo);

    /**
     * 校验并批量删除付款单流程审批信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
