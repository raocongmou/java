package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvoices1;
import org.dromara.system.domain.bo.IeInvoices1Bo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoices1Vo;

import java.util.Collection;
import java.util.List;

/**
 * 出口单证附加信息Service接口
 *
 * @author Xsx
 * @date 2025-01-07
 */
public interface IIeInvoices1Service {

    /**
     * 查询出口单证附加信息
     *
     * @param InvoiceNo 主键
     * @return 出口单证附加信息
     */
    IeInvoices1Vo queryById(String InvoiceNo);

    /**
     * 分页查询出口单证附加信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证附加信息分页列表
     */
    TableDataInfo<IeInvoices1Vo> queryPageList(IeInvoices1Bo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口单证附加信息列表
     *
     * @param bo 查询条件
     * @return 出口单证附加信息列表
     */
    List<IeInvoices1Vo> queryList(IeInvoices1Bo bo);

    /**
     * 新增出口单证附加信息
     *
     * @param bo 出口单证附加信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoices1Bo bo);

    void setDefinfo(IeInvoices1Bo obj, IeInvoicesBo ieInvoicesBo);

    /**
     * 修改出口单证附加信息
     *
     * @param bo 出口单证附加信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoices1Bo bo);

    /**
     * 校验并批量删除出口单证附加信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    IeInvoices1Vo queryByNo(String invoiceNo);


    void checkConfirmNoUnique(IeInvoices1 ieInvoices1Bo);

    boolean update(IeInvoices1 bean1);

    boolean removeallByinvoiceNos(String[] invoiceNos);
}
