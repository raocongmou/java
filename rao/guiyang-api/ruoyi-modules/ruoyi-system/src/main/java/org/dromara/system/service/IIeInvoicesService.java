package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.VInvoicesJdBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeInvoicesVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 出口单证制作Service接口
 *
 * @author Xsx
 * @date 2025-01-06
 */
public interface IIeInvoicesService {

    /**
     * 查询出口单证制作
     *
     * @param InvoiceNo 主键
     * @return 出口单证制作
     */
    IeInvoicesVo queryById(String InvoiceNo);


    IeInvoicesVo queryByInvsid(Long invsid);

    /**
     * 分页查询出口单证制作列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证制作分页列表
     */
    TableDataInfo<IeInvoicesVo> queryPageList(IeInvoicesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口单证制作列表
     *
     * @param bo 查询条件
     * @return 出口单证制作列表
     */
    List<IeInvoicesVo> queryList(IeInvoicesBo bo);

    /**
     * 新增出口单证制作
     *
     * @param bo 出口单证制作
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoicesBo bo);

    /**
     * 修改出口单证制作
     *
     * @param bo 出口单证制作
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoicesBo bo);

    /**
     * 校验并批量删除出口单证制作信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    List<HashMap<String, Object>> checkBfSave(JSONObject param);

    List<HashMap<String, Object>> checkPdt(JSONObject param);

    void checkInvo(String invo);


    List<HashMap<String, Object>> checkXZGJBM(IeInvoicesBo invoicesBo, List<String> PdtNo1);

    IeInvoicesBo add(JSONObject param, boolean vaild);

    int edit(JSONObject param);


    int update(IeInvoices bo);


    boolean checkJiesuanauditstatus(String invoiceno);

    int remove(String[] invoiceNos, Long userId);

    int removeallByinvoiceNos(String[] invoiceNos);

    List<IeInvoicesVo> getvInvoiceList(Integer userid, IeInvoicesBo bo, PageQuery pageQuery);

    boolean auditapply(spFileaudit spf, Long userId);

    String getCMMSNSIGN2Info(Integer employeeid, String invoiceNo, String invoiceDate);



    boolean auditcancel(spFileaudit spf, Long userId);

    void dzjiaojie(List<VInvoicesJdBo> vInvoicesJdBo);

    void cwjiaojie(List<VInvoicesJdBo> listVerified);

    int updateInvoiceMPrice(JSONObject param);

    void pipeifenxi(JSONObject param);

    TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery);
}
