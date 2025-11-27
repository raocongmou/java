package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.condition.IePaymentCondition;
import org.dromara.system.domain.condition.ImWareInRefOrderCondition;
import org.dromara.system.domain.form.ErpImWareOutRefOrderDto;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.IePaymentsVo;

import java.util.List;
import java.util.Map;

/**
 * 仓库业务主Mapper接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Mapper

public interface HhywWarehousesMapper extends BaseMapperPlus<HhywWarehouses, HhywWarehousesVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywWarehousess
     * @return
    */
    boolean saveBatchCom(List<HhywWarehouses> HhywWarehousess);

    Page<HhywWarehousesVo> getImpcontractsList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param("page")
    Page<HhywWarehouses> page, @Param(Constants.WRAPPER) Wrapper<HhywWarehouses> queryWrapper);

    HhywWarehousesVo selectDetail(@Param("WareHsId") Long wareHsId, @Param("tenantId") String tenantId);


    List<ErpImWareOutRefOrderDto> selectImWareOutRefOrder(Page<ErpImWareOutRefOrderDto> page,
                                                          @Param("bean") ImWareInRefOrderCondition imWareInRefOrderCondition);

  //  Map<Long, String> selectEmpNameMap(@Param("list") List<Long> ids);
}
