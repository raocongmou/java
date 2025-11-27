package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.bo.HhywWarehouseInventoryBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywWarehouseInventoryVo;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 出入库单Service接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
public interface IHhywWarehousesService {

    /**
     * 查询出入库单
     *
     * @param WareHsId 主键
     * @return 出入库单
     */
    HhywWarehousesVo queryById(Long WareHsId);

    /**
     * 分页查询出入库单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出入库单分页列表
     */
    TableDataInfo<HhywWarehousesVo> queryPageList(HhywWarehousesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出入库单列表
     *
     * @param bo 查询条件
     * @return 出入库单列表
     */
    List<HhywWarehousesVo> queryList(HhywWarehousesBo bo);

    /**
     * 新增出入库单
     *
     * @return 是否新增成功
     */
    HhywWarehousesBo insertByBo(JSONObject param);

    /**
     * 修改出入库单
     *
     * @param bo 出入库单
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywWarehousesBo bo);

    /**
     * 校验并批量删除出入库单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywWarehousesBo> HhywWarehousesBos);
    /**
     * 查询出入库单列表
     *
     * @param i
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<HhywWarehousesVo> getImpcontractsList(int i, HhywWarehousesBo bo, PageQuery pageQuery);

    void checkoutQforAcceptance(Integer warehsId);

    TableDataInfo<HhywWarehousesVo> availList(HhywWarehousesBo bo, PageQuery pageQuery);

    HhywWarehousesVo selectDetail(Long wareHsId);

//    HhywWarehousesBo add(JSONObject param, boolean b);

    HhywWarehousesBo addin(JSONObject param, boolean b);

    HhywWarehouses addout(JSONObject param, boolean b);

//    int edit(JSONObject param);

    int editin(JSONObject param);

    int editout(JSONObject param);

    boolean auditapply(spFileaudit spf, Long employeeid);

    boolean auditcancel(spFileaudit spf, Long employeeid);

//    void remove(String[] wareHsIds, Long userId);

    void removein(String[] wareHsIds, Long userId);

    void removeout(String[] wareHsIds, Long userId);

    void AuditPassHandle(spFileaudit spf);


    int removeallByWareHsIds(String[] wareHsIds);

    void checkoutQforApproval(Integer warehsId);

    void checkinQforApproval(Integer warehsId);

    void checkinQforAcceptance(Long warehsId, Map<Long, BigDecimal> updateMap, Map<Long, BigDecimal> updateItemMap);

    TableDataInfo<HhywWarehouseInventoryVo> getInventoryList(HhywWarehouseInventoryBo bo, PageQuery pageQuery);

    void checkAndSave(JSONObject param);


    boolean checkUser(Map<String, String> map);
}
