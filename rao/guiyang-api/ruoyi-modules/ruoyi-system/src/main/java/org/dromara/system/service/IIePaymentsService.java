package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.IePayments;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.domain.bo.IePaymentsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 付款单Service接口
 *
 * @author Xsx
 * @date 2025-01-21
 */
public interface IIePaymentsService extends IService<IePayments> {

    /**
     * 查询付款单
     *
     * @param PayNo 主键
     * @return 付款单
     */
//    IePaymentsVo queryById(String PayNo);

    /**
     * 分页查询付款单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单分页列表
     */
    TableDataInfo<IePaymentsVo> queryPageList(IePaymentsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的付款单列表
     *
     * @param bo 查询条件
     * @return 付款单列表
     */
    List<IePaymentsVo> queryList(IePaymentsBo bo);

    /**
     * 新增付款单
     *
     * @param bo 付款单
     * @return 是否新增成功
     */
//    Boolean insertByBo(IePaymentsBo bo);

    /**
     * 修改付款单
     *
     * @param bo 付款单
     * @return 是否修改成功
     */
//    Boolean updateByBo(IePaymentsBo bo);

    /**
     * 校验并批量删除付款单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
//    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
//    boolean insertBatch(List<IePaymentsBo> IePaymentsBos);
}
