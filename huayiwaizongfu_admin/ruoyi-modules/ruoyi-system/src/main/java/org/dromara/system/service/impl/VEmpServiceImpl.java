package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.VEmp;
import org.dromara.system.mapper.PubDatasharegrpMapper;
import org.dromara.system.mapper.VEmpMapper;
import org.dromara.system.service.VEmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author XSX
* @description 针对表【v_emp】的数据库操作Service实现
* @createDate 2025-02-05 10:33:34
*/
@Service
@DS("sqlserverdb")
public class VEmpServiceImpl extends ServiceImpl<VEmpMapper, VEmp>
    implements VEmpService{
    @Autowired
    private  VEmpMapper baseMapper;
    @Override
    public List<VEmp> getListByDeptId(Long deptid) {

        LambdaQueryWrapper<VEmp> lqw = Wrappers.lambdaQuery(VEmp.class);
        lqw.eq(VEmp::getDeptid, deptid);
        return baseMapper.selectList(lqw);
    }
}




