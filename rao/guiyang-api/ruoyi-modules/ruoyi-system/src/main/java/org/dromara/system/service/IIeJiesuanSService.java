package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.core.domain.R;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.IeJesuanPayBo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.math.BigDecimal;
import java.util.*;

/**
 * 出口结算单Service接口
 *
 * @author Xsx
 * @date 2025-01-11
 */
public interface IIeJiesuanSService extends IService<IeJiesuanS> {

    /**
     * 查询出口结算单
     *
     * @param SID 主键
     * @return 出口结算单
     */
    IeJiesuanSVo queryById(Long SID);

    HashMap<String, Object> getTuisui(String invoiceno, String bgdh, BigDecimal totalamountts);

    /**
     * 分页查询出口结算单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口结算单分页列表
     */
    TableDataInfo<IeJiesuanSVo> queryPageList(IeJiesuanSBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口结算单列表
     *
     * @param bo 查询条件
     * @return 出口结算单列表
     */
    List<IeJiesuanSVo> queryList(IeJiesuanSBo bo);

    /**
     * 新增出口结算单
     *
     * @param bo 出口结算单
     * @return 是否新增成功
     */
    Boolean insertByBo(IeJiesuanSBo bo);

    /**
     * 修改出口结算单
     *
     * @param bo 出口结算单
     * @return 是否修改成功
     */
    Boolean updateByBo(IeJiesuanSBo bo);

    /**
     * 校验并批量删除出口结算单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeJiesuanSBo> IeJiesuanSBos);

    TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery);

    TableDataInfo<IeJiesuanSVo> getlist(Integer userid, IeJiesuanSBo bo, PageQuery pageQuery);

    HashMap<String, Object> kaipiaolist(Map<String, Object> map, PageQuery pageQuery);

    TableDataInfo<HashMap<String, Object>> fkxxlistforadd(Map<java.lang.String,java.lang.Object> map, PageQuery pageQuery);

    TableDataInfo<LinkedHashMap<String, Object>> fukuanxinxi(IeJesuanPayBo bo, PageQuery pageQuery);

    TableDataInfo<LinkedHashMap<String, Object>> feiyong(Map<String, Object> map, PageQuery pageQuery);

    LinkedHashMap<String, Object> qitafeiyong(Map<String, Object> map);

    void updatetsstatus(Long SID);

    void updatetsstatusByBo(IeJiesuanSBo iejiesuanSBo);

    R<HashMap<String, Object>> add(JSONObject param);

    boolean insertJesuanPoinvoice(List<LinkedHashMap<String, Object>> kaipiaolist, Long SID);

    @DSTransactional
    R<HashMap<String, Object>> edit(JSONObject param);

    BigDecimal getTotalpricebg(VIeInvoices invo, IeInvoices1 ieinvoices1);

    Map<String, Object> getFpinfo(String invoiceNo);

    TableDataInfo<HashMap<String, Object>> getxinwlz(Integer EmployeeId, PageQuery pageQuery, Integer isall);

    Map<String, Object> getfpwlz(Integer employeeId);

    List<HashMap<String, Object>> checkBfSave(JSONObject map);


    boolean checkyuqi(JSONObject map, List<LinkedHashMap<String, Object>> kaipiaolist);

    List<HashMap<String, Object>> checkBfApproval(JSONObject param);

    List<HashMap<String, Object>> checkBfAudit(JSONObject param);

    void canNotApproval(JSONObject param);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);

    int deleteBySids(List<Long> siDs, Long userId);

    Boolean initxinwlz(Integer employeeId,String type);

    HashMap<String, Object> getxinwlzTotal(Integer employeeId, Integer isall);

    HashMap<String, Object> xinwlzexport(Integer employeeId, Integer isall);

    Page<IeConsignJzdetail> getJiezhuan(VEmp bo, PageQuery pageQuery);


    TableDataInfo<HashMap<String,Object>> getWeiTuoFangList(VEmp bo, PageQuery pageQuery, Integer issearch);

    boolean checkUser(Map<String, String> map);
}
