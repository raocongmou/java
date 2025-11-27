package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IeInvoiceAttach1pending;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.system.domain.vo.IeInvoiceAttach1pendingVo;
import org.dromara.system.domain.bo.IeInvoiceAttach1pendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 单据打印Service接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
public interface IIeInvoiceAttach1pendingService {

    /**
     * 查询单据打印
     *
     * @param attchid 主键
     * @return 单据打印
     */
    IeInvoiceAttach1pendingVo queryById(Long attchid);

    /**
     * 分页查询单据打印列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单据打印分页列表
     */
    TableDataInfo<IeInvoiceAttach1pendingVo> queryPageList(IeInvoiceAttach1pendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单据打印列表
     *
     * @param bo 查询条件
     * @return 单据打印列表
     */
    List<IeInvoiceAttach1pendingVo> queryList(IeInvoiceAttach1pendingBo bo);

    /**
     * 新增单据打印
     *
     * @param bo 单据打印
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoiceAttach1pendingBo bo);

    /**
     * 修改单据打印
     *
     * @param bo 单据打印
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoiceAttach1pendingBo bo);

    /**
     * 校验并批量删除单据打印信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeInvoiceAttach1pendingBo> IeInvoiceAttach1pendingBos);

    void edit(JSONObject param, IeInvoicespendingBo ieInvoicesBo);

    void updateList(ArrayList<IeInvoiceAttach1pending> ieInvoiceAttach1s);

    boolean removeallByinvoiceNos(String[] invoiceNos);

    List<IeInvoiceAttach1pending> getInvoiceAttach1ByInvoiceNo(String invoiceNo);
}
