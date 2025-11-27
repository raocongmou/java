package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.bo.IeInvoicemBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IePoinvoicesVo;
import org.dromara.system.domain.bo.IePoinvoicesBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 采购发票登记Service接口
 *
 * @author Xsx
 * @date 2025-04-15
 */
public interface IIePoinvoicesService {

    /**
     * 查询采购发票登记
     *
     * @param POInvoiceNo 主键
     * @return 采购发票登记
     */
    IePoinvoicesVo queryById(String POInvoiceNo);

    boolean checkUser(Map<String, Object> map);

    /**
     * 分页查询采购发票登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 采购发票登记分页列表
     */
    TableDataInfo<IePoinvoicesVo> queryPageList(Integer userid,IePoinvoicesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的采购发票登记列表
     *
     * @param bo 查询条件
     * @return 采购发票登记列表
     */
    List<IePoinvoicesVo> queryList(IePoinvoicesBo bo);

    /**
     * 新增采购发票登记
     *
     * @param bo 采购发票登记
     * @return 是否新增成功
     */
    Boolean insertByBo(IePoinvoicesBo bo);

    /**
     * 修改采购发票登记
     *
     * @param bo 采购发票登记
     * @return 是否修改成功
     */
    Boolean updateByBo(IePoinvoicesBo bo);

    /**
     * 校验并批量删除采购发票登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IePoinvoicesBo> IePoinvoicesBos);

    IePoinvoicesBo add(JSONObject param);

    void edit(JSONObject param);

    TableDataInfo<HashMap<String, Object>> getInvomlist(IeInvoicemBo bo, PageQuery pageQuery);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);

    void updateqtysum(JSONObject param);
}
