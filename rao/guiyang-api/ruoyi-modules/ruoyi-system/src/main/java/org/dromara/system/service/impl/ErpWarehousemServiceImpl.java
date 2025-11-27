package org.dromara.system.service.impl;

import cn.hutool.core.convert.Convert;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.HhywWarehousem;
import org.dromara.system.mapper.HhywWarehousemMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@DS("kingbase")
@Service
public class ErpWarehousemServiceImpl extends ServiceImpl<HhywWarehousemMapper, HhywWarehousem> {

    public List<HhywWarehousem> selectDetail(Long wareHsId) {
        QueryWrapper<HhywWarehousem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("wareHsId", wareHsId);
        return list(queryWrapper);
    }


    /**
     *  明细表更新
     * @param hhywWarehousems
     */
    public void updateCheckOut(List<HhywWarehousem> hhywWarehousems) {
        for (HhywWarehousem hhywWarehousem : hhywWarehousems) {
            UpdateWrapper<HhywWarehousem> queryWrapper = new UpdateWrapper<>();
            queryWrapper.set("OutFQnttyItem1", hhywWarehousem.getOutFQnttyItem1())
                .set("OutFQnttyPiece1", hhywWarehousem.getOutFQnttyPiece1())
                .eq("warehsMid", hhywWarehousem.getWareHsMId());
            update(queryWrapper);
        }


    }

}
