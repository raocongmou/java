package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.XinwlzJiesuan;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.HashMap;

/**
* @author XSX
* @description 针对表【xinwlz_jiesuan】的数据库操作Mapper
* @createDate 2025-04-09 22:21:38
* @Entity org.dromara.system.domain.XinwlzJiesuan
*/
@Mapper
public interface XinwlzJiesuanMapper extends BaseMapper<XinwlzJiesuan> {

    HashMap<String, Double> getSumData(@Param("EmployeeId") Integer employeeId);
}




