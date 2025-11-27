package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 进口订单主Service接口
 *
 * @author Xsx
 * @date 2025-08-22
 */
public interface IHhywImpcontractsService {

    /**
     * 查询进口订单主
     *
     * @param impordersid 主键
     * @return 进口订单主
     */
    HhywImpcontractsVo queryById(Long impordersid);

    /**
     * 分页查询进口订单主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口订单主分页列表
     */
    TableDataInfo<HhywImpcontractsVo> queryPageList(HhywImpcontractsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进口订单主列表
     *
     * @param bo 查询条件
     * @return 进口订单主列表
     */
    List<HhywImpcontractsVo> queryList(HhywImpcontractsBo bo);

    /**
     * 新增进口订单主
     *
     * @param bo 进口订单主
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpcontractsBo bo);

    /**
     * 修改进口订单主
     *
     * @param bo 进口订单主
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpcontractsBo bo);

    /**
     * 校验并批量删除进口订单主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpcontractsBo> HhywImpcontractsBos);

    /**
     * 获取进口订单列表
     *
     * @param i
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<HhywImpcontractsVo> getImpcontractsList(int i, HhywImpcontractsBo bo, PageQuery pageQuery);
    /**
     * 获取进口订单详情
     *
     * @param impordersid
     * @return
     */
    HhywImpcontractsVo selectDetail(Long impordersid);
    /**
     * 添加进口订单
     *
     * @param param
     * @param b
     * @return
     */
    HhywImpcontractsBo add(JSONObject param, boolean b);

    int edit(JSONObject param);

    int update(HhywImpcontracts bo);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);

    void remove(String[] impordersids, Long employeeid);

    int removeallByImpordersids(String[] impordersids);

    TableDataInfo<HhywImpcontractsVo> getValidImpcontractsList(int loginUser, HhywImpcontractsBo bo, PageQuery pageQuery);

    void AuditPassHandle(spFileaudit spf);

    boolean checkUser(Map<String, String> map);

    HhywImpcontracts getById(Long empOrderSid);

    HhywImpcontracts getOne(LambdaQueryWrapper<HhywImpcontracts> query);
}
