package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywEmpcontractsaccept;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.vo.HhywEmpcontractsacceptVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 进口订单受理申请受理Mapper接口
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Mapper
public interface HhywEmpcontractsacceptMapper extends BaseMapperPlus<HhywEmpcontractsaccept, HhywEmpcontractsacceptVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywEmpcontractsaccepts
     * @return
    */
    boolean saveBatchCom(List<HhywEmpcontractsaccept> HhywEmpcontractsaccepts);

    Page<Long> selectEmpordersidPage(Page<Long> page,
                                     @Param("whereOr") String whereOr,
                                     @Param(Constants.WRAPPER) Wrapper<HhywEmpcontractsaccept> wrapper);

    List<HhywEmpcontractsacceptVo> selectVoListByIds(
        @Param("idList") List<Long> idList,
        @Param(Constants.WRAPPER) Wrapper<HhywEmpcontractsaccept> wrapper
    );

    HhywEmpcontractsacceptVo selectDetail(@Param("empordersid") Long empOrderSid, @Param("tenantId") String tenantId);


    @InterceptorIgnore(tenantLine = "true")
    String selectEmpNoByEmployeeId(Long employeeId);
}
