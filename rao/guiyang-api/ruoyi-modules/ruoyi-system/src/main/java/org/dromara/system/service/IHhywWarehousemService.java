package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.dromara.system.domain.HhywWarehousem;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.vo.HhywWarehousemVo;
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 创建仓库商品Service接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
public interface IHhywWarehousemService {

    /**
     * 查询创建仓库商品
     *
     * @param WareHsMId 主键
     * @return 创建仓库商品
     */
    HhywWarehousemVo queryById(Long WareHsMId);

    /**
     * 分页查询创建仓库商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 创建仓库商品分页列表
     */
    TableDataInfo<HhywWarehousemVo> queryPageList(HhywWarehousemBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的创建仓库商品列表
     *
     * @param bo 查询条件
     * @return 创建仓库商品列表
     */
    List<HhywWarehousemVo> queryList(HhywWarehousemBo bo);

    /**
     * 新增创建仓库商品
     *
     * @param bo 创建仓库商品
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywWarehousemBo bo);

    /**
     * 修改创建仓库商品
     *
     * @param bo 创建仓库商品
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywWarehousemBo bo);

    /**
     * 校验并批量删除创建仓库商品信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywWarehousemBo> HhywWarehousemBos);

    void updateItemData(JSONObject param, HhywWarehousesBo impcontractsBo, HhywWarehouses oldImpcontracts);

    HhywWarehousemVo selectDetail(Long wareHsMId);

    List<HhywWarehousemVo> getDetailByImpordersid(Long wareHsId);

    BigDecimal sumReceivedQtyByProduct(Long impordersid, Long pdtId, Long excludeWareHsId, String auditStatus);

    List<HhywWarehousemVo> getDetailByImpordersid2(Long wareHsId);

    Map<String, BigDecimal> sumHistoryOutQty(Set<String> keys);
    Map<String, BigDecimal> sumHistoryOutItem(Set<String> keys);
}
