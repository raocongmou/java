package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HhywWarehouseFlowTrace;

import org.dromara.system.mapper.HhywWarehouseFlowTraceMapper;
import org.dromara.system.service.IHhywRecpayregistsService;
import org.dromara.system.service.IHhywWarehouseFlowTraceService;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywWarehouseFlowTraceServiceImpl  extends ServiceImpl<HhywWarehouseFlowTraceMapper, HhywWarehouseFlowTrace> implements IHhywWarehouseFlowTraceService {

    private final HhywWarehouseFlowTraceMapper hhywWarehouseFlowTraceMapper;
    /**
     * 单条新增
     */
    @Override
    public int insert(HhywWarehouseFlowTrace trace) {
        return hhywWarehouseFlowTraceMapper.insert(trace);
    }

    /**
     * 批量新增
     */
    @Override
    public int insertBatch(List<HhywWarehouseFlowTrace> traceList) {
        return this.saveBatch(traceList) ? traceList.size() : 0;
    }

    /**
     * 根据主键删除
     */
    @Override
    public int deleteById(Long id) {
        return hhywWarehouseFlowTraceMapper.deleteById(id);
    }

    /**
     * 根据出库 wareHsMid 删除所有记录
     */
    @Override
    public int deleteByWarehsid(Long Warehsmido) {
        LambdaQueryWrapper<HhywWarehouseFlowTrace> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(HhywWarehouseFlowTrace::getWarehsmido, Warehsmido);
        return baseMapper.delete(queryWrapper);
    }

    /**
     * 根据 warehsid 查询所有记录
     */
    @Override
    public List<HhywWarehouseFlowTrace> selectListByWarehsid(Long warehsidi) {
        LambdaQueryWrapper<HhywWarehouseFlowTrace> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(HhywWarehouseFlowTrace::getWarehsidi, warehsidi);
        return hhywWarehouseFlowTraceMapper.selectList(queryWrapper);
    }
}

