package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HrDepartmentx;
import org.dromara.system.mapper.HrDepartmentxMapper;
import org.dromara.system.service.HrDepartmentxService;
import org.springframework.stereotype.Service;

/**
* @author XSX
* @description 针对表【HR_DepartmentX】的数据库操作Service实现
* @createDate 2025-01-09 20:27:06
*/
@Service
@DS("sqlserverdb")
@RequiredArgsConstructor
public class HrDepartmentxServiceImpl extends ServiceImpl<HrDepartmentxMapper, HrDepartmentx>
    implements HrDepartmentxService{

}




