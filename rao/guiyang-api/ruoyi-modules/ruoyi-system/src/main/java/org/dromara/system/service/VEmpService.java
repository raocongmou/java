package org.dromara.system.service;

import org.dromara.system.domain.VEmp;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author XSX
* @description 针对表【v_emp】的数据库操作Service
* @createDate 2025-02-05 10:33:34
*/
public interface VEmpService extends IService<VEmp> {

    VEmp getTenantVempinfo(Integer employeeid);

    Boolean checkTenantVemp(Integer employeeid);
}
