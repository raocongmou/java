package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywEmpcontractsaccept;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.vo.HhywEmpcontractsacceptVo;
import org.dromara.system.domain.bo.HhywEmpcontractsacceptBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 进口订单受理申请受理Service接口
 *
 * @author Xsx
 * @date 2025-11-11
 */
public interface IHhywEmpcontractsacceptService {

    /**
     * 查询进口订单受理申请受理
     *
     * @param empOrderSid 主键
     * @return 进口订单受理申请受理
     */
    HhywEmpcontractsacceptVo queryById(Long empOrderSid);

    /**
     * 分页查询进口订单受理申请受理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口订单受理申请受理分页列表
     */
    TableDataInfo<HhywEmpcontractsacceptVo> queryPageList(HhywEmpcontractsacceptBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进口订单受理申请受理列表
     *
     * @param bo 查询条件
     * @return 进口订单受理申请受理列表
     */
    List<HhywEmpcontractsacceptVo> queryList(HhywEmpcontractsacceptBo bo);

    /**
     * 新增进口订单受理申请受理
     *
     * @param bo 进口订单受理申请受理
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywEmpcontractsacceptBo bo);

    /**
     * 修改进口订单受理申请受理
     *
     * @param bo 进口订单受理申请受理
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywEmpcontractsacceptBo bo);

    /**
     * 校验并批量删除进口订单受理申请受理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<HhywEmpcontractsacceptBo> HhywEmpcontractsacceptBos);

    HhywEmpcontractsacceptBo add(JSONObject param, boolean b);

    int edit(JSONObject param);

    int update(HhywEmpcontractsaccept bo);

    void remove(Long[] empOrderSids, Long employeeid);

    int removeallByImpordersids(Long[] empOrderSids);

    TableDataInfo<HhywEmpcontractsacceptVo> getEmpcontractsList(int i, HhywEmpcontractsacceptBo bo, PageQuery pageQuery);

    HhywEmpcontractsacceptVo selectDetail(Long empOrderSid);

    void submitApply(Long empOrderSid, Long employeeid);

    void cancelSubmit(Long empOrderSid, Long employeeid);

    void returnApply(Long empOrderSid, String returnReason, Long employeeid);

    void rejectApply(Long empOrderSid, String rejectReason, Long employeeid);

    Map<String, Object> acceptApply(Long empOrderSid, Long employeeid);



    boolean checkUser(Map<String, String> map);

    HhywEmpcontractsaccept getById(Long empOrderSid);
}
