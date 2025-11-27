package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IeInvoicempending;
import org.dromara.system.domain.IeInvoicespending;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.system.domain.vo.IeInvoicempendingVo;
import org.dromara.system.domain.bo.IeInvoicempendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 单证受理商品Service接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
public interface IIeInvoicempendingService {

    /**
     * 查询单证受理商品
     *
     * @param InvoiceMId 主键
     * @return 单证受理商品
     */
    IeInvoicempendingVo queryById(Long InvoiceMId);

    /**
     * 分页查询单证受理商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理商品分页列表
     */
    TableDataInfo<IeInvoicempendingVo> queryPageList(IeInvoicempendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单证受理商品列表
     *
     * @param bo 查询条件
     * @return 单证受理商品列表
     */
    List<IeInvoicempendingVo> queryList(IeInvoicempendingBo bo);

    /**
     * 新增单证受理商品
     *
     * @param bo 单证受理商品
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoicempendingBo bo);

    /**
     * 修改单证受理商品
     *
     * @param bo 单证受理商品
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoicempendingBo bo);

    /**
     * 校验并批量删除单证受理商品信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeInvoicempendingBo> IeInvoicempendingBos);

    HashMap<String, Object> computeTotal(List<IeInvoicempendingBo> ieInvoicembos, Double aDouble);

    int updateInvoiceMPrice(JSONObject param);

    void edit(JSONObject param, IeInvoicespendingBo ieInvoicesBo, IeInvoicespending oldieInvoices);

    void resortContrla(String InvoiceNo);

    List<IeInvoicempending> resortSort(List<IeInvoicempending> ieInvoicems);

    void delList(List<IeInvoicempendingBo> ieInvoicembosDel);

    void updateList(List<IeInvoicempending> ieInvoicems);

    boolean removeallByinvoiceNos(String[] invoiceNos);

    List<IeInvoicempending> getInvomList(String invoiceNo);
}
