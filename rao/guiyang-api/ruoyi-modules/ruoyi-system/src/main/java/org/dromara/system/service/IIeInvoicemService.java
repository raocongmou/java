package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvoicem;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.bo.IeInvoicemBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoicemVo;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 出口单证商品明细Service接口
 *
 * @author Xsx
 * @date 2025-01-08
 */
public interface IIeInvoicemService {

    /**
     * 查询出口单证商品明细
     *
     * @param InvoiceMId 主键
     * @return 出口单证商品明细
     */
    IeInvoicemVo queryById(Long InvoiceMId);

    /**
     * 分页查询出口单证商品明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证商品明细分页列表
     */
    TableDataInfo<HashMap<String, Object>> queryPageList(IeInvoicemBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口单证商品明细列表
     *
     * @param bo 查询条件
     * @return 出口单证商品明细列表
     */
    List<IeInvoicemVo> queryList(IeInvoicemBo bo);

    /**
     * 新增出口单证商品明细
     *
     * @param bo 出口单证商品明细
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoicemBo bo);

    /**
     * 修改出口单证商品明细
     *
     * @param bo 出口单证商品明细
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoicemBo bo);

    /**
     * 校验并批量删除出口单证商品明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    boolean removeallByinvoiceNos(String[] invoiceNos);

    boolean insertBatch(List<IeInvoicemBo> ieInvoicembos);



    HashMap<String, Object> computeTotal(List<IeInvoicemBo> ieInvoicembos, Double ExchRate);

    HashMap<String, Object> computeAllTotal(IeInvoices ieInvoices);

    void updateList(List<IeInvoicem> ieInvoicems);


    List<IeInvoicem> resortSort(List<IeInvoicem> ieInvoicems);

    void resortContrla(String InvoiceNo);

    void delList(List<IeInvoicemBo> ieInvoicembosDel);



//    void edit(JSONObject param, IeInvoicesBo ieInvoicesBo);

    void edit(JSONObject param, IeInvoicesBo ieInvoicesBo, IeInvoices oldieInvoices);

    HashMap<String, Object> getPDFdata(Map<String, String> map);

    int updateInvoiceMPrice(JSONObject param);

    String checkIsJMLY(IeInvoicemBo bo);
}
