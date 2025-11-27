package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 进口订单主Mapper接口
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Mapper

public interface HhywImpcontractsMapper extends BaseMapperPlus<HhywImpcontracts, HhywImpcontractsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpcontractss
     * @return
    */
    boolean saveBatchCom(List<HhywImpcontracts> HhywImpcontractss);

    Page<HhywImpcontractsVo> getImpcontractsList(@Param("fields") String fields,
                                                 @Param("whereOr") String whereOr,
                                                 @Param("page") Page<HhywImpcontracts> page,
                                                 @Param(Constants.WRAPPER) Wrapper<HhywImpcontracts> queryWrapper);


    Page<Long> selectImpordersidPage(Page<Long> page, @Param("whereOr") String whereOr, @Param(Constants.WRAPPER) Wrapper<HhywImpcontracts> queryWrapper);

    List<HhywImpcontractsVo> selectVoListByIds(@Param("list") List<Long> ids);


    HhywImpcontractsVo selectDetail(@Param("impordersid") Long impordersid, @Param("tenantId") String tenantId);

    Page<HhywImpcontractsVo> getValidImpcontractsList(  @Param("field") String field,
                                                        @Param("whereOr") String whereOr,
                                                        Page<?> page,
                                                        @Param(Constants.WRAPPER) Wrapper<HhywImpcontracts> wrapper);
}
