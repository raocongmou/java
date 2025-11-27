package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.condition.ImWareInRefOrderCondition;
import org.dromara.system.domain.form.ErpImWareOutRefOrderDto;
import org.dromara.system.mapper.HhywWarehousesMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("kingbase")
@Service
public class ErpWarehousesServiceImpl extends ServiceImpl<HhywWarehousesMapper, HhywWarehouses> {

    public HhywWarehouses selectMain(Long wareHsId, Long userId, String pm08) {
        HhywWarehouses byId = getById(wareHsId);
        return byId;
    }

    public void updateCheckOut(HhywWarehouses dbWarehouses) {

        UpdateWrapper<HhywWarehouses> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("outdate", dbWarehouses.getOutdate())
                .set("transfee", dbWarehouses.getTransFee())
                .set("extracharge", dbWarehouses.getExtracharge())
                .set("Incidental", dbWarehouses.getIncidental())
                .set("storecharge", dbWarehouses.getStorecharge())
                .set("remark", dbWarehouses.getRemark())
                .set("ys_flag", dbWarehouses.getYsFlag())
                .eq("warehsId", dbWarehouses.getWareHsId());
        update(updateWrapper);

    }

    public Page<ErpImWareOutRefOrderDto>  selectImWareOutRefOrder(ImWareInRefOrderCondition imWareInRefOrderCondition) {
        Page<ErpImWareOutRefOrderDto> page = new Page<>(imWareInRefOrderCondition.getPageNum(), imWareInRefOrderCondition.getPageSize());
        List<ErpImWareOutRefOrderDto> erpImWareOutRefOrderDtos = getBaseMapper().selectImWareOutRefOrder(page, imWareInRefOrderCondition);
        page.setRecords(erpImWareOutRefOrderDtos);
        return page;


    }
}
