package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HrEmployeex;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.dromara.system.domain.VEmp;

/**
* @author XSX
* @description 针对表【HR_EmployeeX】的数据库操作Mapper
* @createDate 2025-01-25 14:40:17
* @Entity org.dromara.system.domain.HrEmployeex
*/
@Mapper
public interface HrEmployeexMapper extends BaseMapper<HrEmployeex> {

    Page<VEmp> getkehu(@Param("page") Page<VEmp> page, @Param(Constants.WRAPPER) Wrapper<VEmp> law, @Param("userId") Long userId);


    VEmp getkehuOne(Long employeeid);
    Page<VEmp> getkehuForAll(@Param("page") Page<VEmp> page, @Param(Constants.WRAPPER) Wrapper<VEmp> law);


    Page<VEmp> getkehubyjiesuan(@Param("page") Page<HrEmployeex> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<VEmp> law, @Param("userId") Long userId, @Param("empFlag") Long empFlag);
    Long selectDeptIdByEmployeeId(@Param("employeeId") Long employeeId);
}




