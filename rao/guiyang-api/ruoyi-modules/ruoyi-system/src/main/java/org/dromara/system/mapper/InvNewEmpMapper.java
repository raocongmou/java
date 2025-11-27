package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.InvNewEmp;
import org.dromara.system.domain.vo.InvNewEmpVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import cn.hutool.json.JSONObject;

/**
 * 新增客户Mapper接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Mapper
public interface InvNewEmpMapper extends BaseMapperPlus<InvNewEmp, InvNewEmpVo> {



    Page<InvNewEmpVo> queryNewEmpPageList(@Param("page") Page<Object> build, String empdate);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<JSONObject> queryBaoguan(@Param("page") Page<Object> build, String empdate, String tenantId);
}
