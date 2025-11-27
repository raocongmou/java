package org.dromara.system.service;

import org.dromara.system.domain.IeInvoices1pending;
import org.dromara.system.domain.vo.IeInvoices1pendingVo;
import org.dromara.system.domain.bo.IeInvoices1pendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 单证受理额外信息Service接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
public interface IIeInvoices1pendingService {

    /**
     * 查询单证受理额外信息
     *
     * @param InvoiceNo 主键
     * @return 单证受理额外信息
     */
    IeInvoices1pendingVo queryById(String InvoiceNo);

    /**
     * 分页查询单证受理额外信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理额外信息分页列表
     */
    TableDataInfo<IeInvoices1pendingVo> queryPageList(IeInvoices1pendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单证受理额外信息列表
     *
     * @param bo 查询条件
     * @return 单证受理额外信息列表
     */
    List<IeInvoices1pendingVo> queryList(IeInvoices1pendingBo bo);

    /**
     * 新增单证受理额外信息
     *
     * @param bo 单证受理额外信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoices1pendingBo bo);

    /**
     * 修改单证受理额外信息
     *
     * @param bo 单证受理额外信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoices1pendingBo bo);

    /**
     * 校验并批量删除单证受理额外信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeInvoices1pendingBo> IeInvoices1pendingBos);



    IeInvoices1pendingVo queryByUniqueid(Integer invsid);

    boolean update(IeInvoices1pending ieInvoices1);

    boolean removeallByinvoiceNos(String[] invoiceNos);

    IeInvoices1pending getInvoices1Byno(String invoiceNo);
}
