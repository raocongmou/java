package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywFinancesummary;
import org.dromara.system.domain.bo.HhywFinancesummaryBo;
import org.dromara.system.domain.vo.HhywFinancesummaryVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;
import java.util.Map;

/**
 * 进口资金台账Mapper接口
 *
 * @author Xsx
 * @date 2025-11-10
 */
@DS("kingbase")
@Mapper
public interface HhywFinancesummaryMapper extends BaseMapperPlus<HhywFinancesummary, HhywFinancesummaryVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywFinancesummarys
     * @return
    */
    boolean saveBatchCom(List<HhywFinancesummary> HhywFinancesummarys);

    List<HhywFinancesummary> selectAllByEmployeeIdOrderByDate(Long employeeId,String tenantId);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")


    int deleteByrowNumber(@Param("rowNumber") Long rowNumber,@Param("tenantId") String tenantId);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
//    List<HhywFinancesummaryVo> selectVoByIdEx(Long employeeId);
    List<HhywFinancesummaryVo> selectVoByIdEx(@Param("employeeId") Long employeeId,@Param("tenantId") String tenantId);


    Page<HhywFinancesummaryVo> selectVoPageEx(@Param("page") Page<HhywFinancesummaryVo> page,
                                              @Param(Constants.WRAPPER) Wrapper<HhywFinancesummary> wrapper);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HhywFinancesummaryVo selectLatestVoByEmployeeId(@Param("employeeId") String employeeId);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    List<HhywFinancesummaryVo> selectVoListEx(@Param("bo") HhywFinancesummaryBo bo);

    List<HhywFinancesummaryVo> selectVoAllById(Long employeeId);
}
