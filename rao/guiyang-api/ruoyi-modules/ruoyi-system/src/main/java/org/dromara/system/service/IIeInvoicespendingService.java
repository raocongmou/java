package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.IeInvoicespending;
import org.dromara.system.domain.vo.IeInvoicespendingVo;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 单证受理主表Service接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
public interface IIeInvoicespendingService extends IService<IeInvoicespending> {

    /**
     * 查询单证受理主表
     *
     * @param InvoiceNo 主键
     * @return 单证受理主表
     */
    IeInvoicespendingVo queryById(String InvoiceNo);

    /**
     * 分页查询单证受理主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理主表分页列表
     */
    TableDataInfo<IeInvoicespendingVo> queryPageList(IeInvoicespendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单证受理主表列表
     *
     * @param bo 查询条件
     * @return 单证受理主表列表
     */
    List<IeInvoicespendingVo> queryList(IeInvoicespendingBo bo);

    /**
     * 新增单证受理主表
     *
     * @param bo 单证受理主表
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoicespendingBo bo);

    /**
     * 修改单证受理主表
     *
     * @param bo 单证受理主表
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoicespendingBo bo);

    /**
     * 校验并批量删除单证受理主表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeInvoicespendingBo> IeInvoicespendingBos);

    IeInvoicespendingBo add(JSONObject param);

    int updateInvoiceMPrice(JSONObject param);

    int edit(JSONObject param);

    int update(IeInvoicespending bo);

    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
//    @DSTransactional
    int remove(String[] invoiceNos, Long userId);

    int removeallByinvoiceNos(String[] invoiceNos);

    boolean checkUser(Map<String, String> map);

    void tijiaoshenhe(JSONObject param);

    void passshenpi(JSONObject param);

    String denyinvo(JSONObject param);

    void afterpass(JSONObject param);
}
