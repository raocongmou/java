package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.system.domain.VEmp;
import org.dromara.system.service.VEmpService;
import org.dromara.system.mapper.VEmpMapper;
import org.springframework.stereotype.Service;

/**
* @author XSX
* @description 针对表【v_emp】的数据库操作Service实现
* @createDate 2025-02-05 10:33:34
*/
@Service
@DS("kingbase")
public class VEmpServiceImpl extends ServiceImpl<VEmpMapper, VEmp>
    implements VEmpService{


    /**
     * 获取当前租户下用户信息
     * @param employeeid
     * @return
     */
    @Override
    public VEmp getTenantVempinfo(Integer employeeid) {
        if (employeeid == null) {
            throw new ServiceException("用户ID不能为空");
        }

        return baseMapper.selectById(employeeid);
    }

    /**
     * 检查是否存在当前租户下用户信息
     * @param employeeid
     * @return
     */
    @Override
    public Boolean checkTenantVemp(Integer employeeid) {
        if (employeeid == null) {
            throw new ServiceException("用户ID不能为空");
        }
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, employeeid);
        return baseMapper.selectCount(vEmpLambdaQueryWrapper) > 0 ? true : false;

    }
}




