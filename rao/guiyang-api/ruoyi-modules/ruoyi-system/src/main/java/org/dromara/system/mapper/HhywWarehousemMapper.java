package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywWarehousem;
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.vo.HhywWarehousemVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 创建仓库商品Mapper接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Mapper

public interface HhywWarehousemMapper extends BaseMapperPlus<HhywWarehousem, HhywWarehousemVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param HhywWarehousems
     * @return
     */
    boolean saveBatchCom(List<HhywWarehousem> HhywWarehousems);

    HhywWarehousemVo selectDetail(@Param("WareHsMId") Long WareHsMId);

    List<HhywWarehousemVo> getDetailByImpordersid(@Param("WareHsId") Long WareHsId);

    List<HhywWarehousemVo> getDetailByImpordersid2(@Param("WareHsId") Long WareHsId);

    BigDecimal sumHistoryInQtyByImpNoticMid(Long impnoticmid);

    List<HhywWarehousemBo> selectByWareHsIds(String[] wareHsIds);

    BigDecimal sumHistoryInQtyExcludeCurrent(@Param("impnoticmid") Long impnoticmid,
                                             @Param("excludeWareHsId") Long excludeWareHsId
    );

    BigDecimal sumHistoryOutQtyByOriginalId(@Param("originalid") Long originalid,
                                            @Param("excludeId") Long excludeId);

    BigDecimal sumHistoryInQtyExcludeWareHsIds(@Param("impnoticmid") Long impnoticmid,
                                               @Param("excludeWareHsIds") List<Long> excludeWareHsIds
    );

    BigDecimal sumHistoryInQty(@Param("ordermid") Long ordermid,
                               @Param("pdtid") Long pdtid,
                               @Param("impnoticmid") Long impnoticmid,
                               @Param("excludeId") Long excludeId);

    List<Map<String, Object>> sumHistoryOutGroupByOriginal();


    BigDecimal sumHistoryOutItemByOriginalId(@Param("originalid") Long originalid, @Param("excludeId") Long excludeId);

    BigDecimal sumHistoryOutQtyOnly(Long warehsmidI, Long warehsidI);
}
