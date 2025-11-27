package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywRecpayregists;
import org.dromara.system.domain.IeProducts;
import org.dromara.system.domain.bo.HhywRecpayregistsBo;
import org.dromara.system.domain.vo.HhywRecpayregistmVo;
import org.dromara.system.domain.vo.HhywRecpayregistsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.IeProductsVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 收款登记Mapper接口
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Mapper

public interface HhywRecpayregistsMapper extends BaseMapperPlus<HhywRecpayregists, HhywRecpayregistsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywRecpayregistss
     * @return
    */
    boolean saveBatchCom(List<HhywRecpayregists> HhywRecpayregistss);

    Page<HhywRecpayregistsVo> selectVoPageEx(@Param("page") Page<Object> build,
                                             @Param("bo") HhywRecpayregistsBo bo,
                                             @Param("ew") LambdaQueryWrapper<HhywRecpayregists> lqw);

    @InterceptorIgnore(tenantLine = "true")
    List<HhywRecpayregistmVo> selectDetailsByRanos(
                                      @Param("ranos") Collection<String> ranos);

    Long selectEmployeeIdByEmployeeNo(@Param("employeeNo") String employeeNo);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HhywRecpayregistsVo selectVoWithAcctorname(@Param("rano") String rano);


    List<Map<String, Object>> selectRecpayByImpNoticNo(@Param("invoicNo") String invoicNo);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HhywRecpayregistsVo selectVoWithAcctornameByRano(String rano);

    Map<String, Object> selectEmpInfoByEmployeeId(@Param("employeeId") Long employeeId);


}
