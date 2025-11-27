package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.VEmp;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;
import java.util.Map;


/**
* @author XSX
* @description 针对表【v_emp】的数据库操作Mapper
* @createDate 2025-02-05 10:33:34
* @Entity org.dromara.system.domain.VEmp
*/
@Mapper
public interface VEmpMapper extends BaseMapper<VEmp> {

    VEmp getTuanduiInfo(@Param("employeeid") Integer employeeid);

//    List<Map<Integer, Object>> getDocAndPayName(@Param("ids") List<Long> ids);
}




