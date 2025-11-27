package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeJiesuanS;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.domain.vo.jsFpwlzVo;
import org.dromara.system.domain.vo.jsSlzNewVo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 出口结算单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Mapper
@InterceptorIgnore(tenantLine = "true", dataPermission = "false")
public interface IeJiesuanSCacheMapper extends BaseMapperPlus<IeJiesuanS, IeJiesuanSVo> {

    ArrayList<jsSlzNewVo> spIeWtfWlzNew(@Param("EmployeeId") Integer employeeId);
    ArrayList<jsFpwlzVo> spIeInvoiceWlz(@Param("EmployeeId") Integer employeeId);

    Page<HashMap<String, Object>> getxinwlz(@Param("EmployeeId") Integer employeeId,@Param("page") Page<Object> page);

    List<HashMap<String, Object>> getxinwlzSum(@Param("EmployeeId") Integer employeeId, @Param("page") Page<Object> page);
    Page<HashMap<String, Object>> getxinwlzAll(@Param("EmployeeId") Integer employeeId,@Param("page") Page<Object> page);

    List<HashMap<String, Object>> getxinwlzSumAll(@Param("EmployeeId") Integer employeeId, @Param("page") Page<Object> page);

    int getxinwlzAllTotal(Integer employeeId);
    int getxinwlzTotal(Integer employeeId);
}
