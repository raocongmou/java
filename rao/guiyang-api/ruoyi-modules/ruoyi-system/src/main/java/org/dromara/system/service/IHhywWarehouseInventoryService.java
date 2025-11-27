package org.dromara.system.service;

import org.dromara.system.domain.vo.HhywWarehouseInventoryVo;
import org.dromara.system.domain.bo.HhywWarehouseInventoryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 入库单库存信息Service接口
 *
 * @author Xsx
 * @date 2025-09-19
 */
public interface IHhywWarehouseInventoryService {

    /**
     * 查询入库单库存信息
     *
     * @param WareHsNo 主键
     * @return 入库单库存信息
     */
    HhywWarehouseInventoryVo queryById(Long WareHsNo);

    /**
     * 分页查询入库单库存信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 入库单库存信息分页列表
     */
    TableDataInfo<HhywWarehouseInventoryVo> queryPageList(HhywWarehouseInventoryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的入库单库存信息列表
     *
     * @param bo 查询条件
     * @return 入库单库存信息列表
     */
    List<HhywWarehouseInventoryVo> queryList(HhywWarehouseInventoryBo bo);

    /**
     * 新增入库单库存信息
     *
     * @param bo 入库单库存信息
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywWarehouseInventoryBo bo);

    /**
     * 修改入库单库存信息
     *
     * @param bo 入库单库存信息
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywWarehouseInventoryBo bo);

    /**
     * 校验并批量删除入库单库存信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywWarehouseInventoryBo> HhywWarehouseInventoryBos);


    TableDataInfo<HhywWarehouseInventoryVo> getInventoryList(HhywWarehouseInventoryBo bo, PageQuery pageQuery);



    List<HhywWarehouseInventoryVo> queryByWareHsId(Long wareHsId);



}
