package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.system.domain.HhywRecpayregists;
import org.dromara.system.domain.HhywWarehouseFlowTrace;
import org.dromara.system.domain.vo.HhywRecpayregistsVo;
import org.dromara.system.domain.bo.HhywRecpayregistsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 库存账流水表
 */
public interface IHhywWarehouseFlowTraceService {

    /**
     * 新增单条库存流水
     */
    int insert(HhywWarehouseFlowTrace trace);

    /**
     * 批量新增库存流水
     */
    int insertBatch(List<HhywWarehouseFlowTrace> traceList);

    /**
     * 根据主键删除库存流水
     */
    int deleteById(Long id);

    /**
     * 根据业务单据ID删除相关库存流水（常用于删除某张入库单/出库单后）
     */
    int deleteByWarehsid(Long Warehsmido);

    /**
     * 查询某张入库/出库单下所有流水
     */
    List<HhywWarehouseFlowTrace> selectListByWarehsid(Long wareHsId);
}
