package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HrEmployeex;
import org.dromara.system.mapper.HrEmployeexMapper;
import org.dromara.system.service.HrEmployeexService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

/**
* @author XSX
* @description 针对表【HR_EmployeeX】的数据库操作Service实现
* @createDate 2025-01-25 14:40:17
*/
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HrEmployeexServiceImpl extends ServiceImpl<HrEmployeexMapper, HrEmployeex>
    implements HrEmployeexService{
    /**
     * 给/system/user/getInfo接口返回数据使用
     * @param userId
     * @return
     */
    public HrEmployeex getEmpForUserinfo(Long userId) {
        LambdaQueryWrapper<HrEmployeex> lqw = Wrappers.lambdaQuery(HrEmployeex.class);
        lqw.eq(HrEmployeex::getEmployeeid, userId);
        lqw.apply("isnull(JGStateID,0)<> 0");
        HrEmployeex one = this.getOne(lqw, false);
        CommTools.clearStrBlankone(one);
        return one;
    }
}




