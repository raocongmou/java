package org.dromara.system.mapper;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.lang.Dict;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.Dashboard;
import org.dromara.system.domain.vo.DashboardVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.dashboard.OuterDatav;
import org.dromara.system.domain.vo.dashboard.WfCategoryWarningVo;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 首页驾驶舱Mapper接口
 *
 * @author Xsx
 * @date 2025-08-05
 */
@Mapper
public interface DashboardMapper extends BaseMapperPlus<Dashboard, DashboardVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param Dashboards
     * @return
    */
    boolean saveBatchCom(List<Dashboard> Dashboards);

    List<Dict> getDashboardDataInner(@Param("employeeid") Long employeeid , @Param("currdate") Date currdate, String tenantId);

    List<WfCategoryWarningVo> getCategoryWarningListInner(@Param("employeeid") Long employeeid, @Param("obj") String obj, @Param("currdate") DateTime date, String tenantId);

    List<HashMap<String, Object>> getDashboardDataOuter(@Param("employeeid") Long employeeid);

    List<OuterDatav> getDataOuterList(@Param("employeeid") Long employeeid,@Param("obj") String obj);

    HashMap<String, Object> getOuterEmpinfo(@Param("employeeid") Long employeeid);
}
