package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywWarehouseInventory;
import org.dromara.system.domain.bo.HhywWarehouseInventoryBo;
import org.dromara.system.domain.vo.HhywWarehouseInventoryVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 入库单库存信息Mapper接口
 *
 * @author Xsx
 * @date 2025-09-19
 */
@Mapper
public interface HhywWarehouseInventoryMapper extends BaseMapperPlus<HhywWarehouseInventory, HhywWarehouseInventoryVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param
     * @return
    */
//    boolean saveBatchCom(List<HhywWarehouseInventory> HhywWarehouseInventorys);

    Page<HhywWarehouseInventoryVo> getInventoryList(@Param("page") Page<Object> build, @Param(Constants.WRAPPER) Wrapper<HhywWarehouseInventory> lqw, @Param("whereOr") String whereOr, @Param("bo") HhywWarehouseInventoryBo bo);

    List<HhywWarehouseInventoryVo> selectInventoryDetailList(@Param("bo") HhywWarehouseInventoryBo bo, Page<HhywWarehouseInventoryVo> page);



    Page<HhywWarehouseInventoryVo> getInventoryList1(
        @Param("page") Page<HhywWarehouseInventoryVo> page,
        @Param("WareHsId") Long WareHsId,
        @Param(Constants.WRAPPER) Wrapper<HhywWarehouseInventory> wrapper,
        @Param("whereOr") String whereOr
    );

    // 不要用 MapKey！直接返回 List<Map<String, Object>> 更保险
    List<Map<String, Object>> sumInQtyByWarehsid(@Param("ids") Set<Long> warehsidSet, @Param("tenantId") String tenantId);



    List<HhywWarehouseInventoryVo> getInventoryList1NoPage(Page<Object> build, Long WareHsId, QueryWrapper<HhywWarehouseInventory> wrapper, String whereOr);

    BigDecimal selectInQtyByWarehsid(@Param("warehsid") Long warehsid);

    List<HhywWarehouseInventoryVo> selectList(
        @Param(Constants.WRAPPER) Wrapper<HhywWarehouseInventory> queryWrapper,
        @Param("whereOr") String whereOr,
        @Param("bo") HhywWarehouseInventoryBo bo
    );
}
