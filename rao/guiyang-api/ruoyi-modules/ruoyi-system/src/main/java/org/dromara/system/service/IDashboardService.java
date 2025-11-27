package org.dromara.system.service;

import org.dromara.system.domain.vo.dashboard.OuterDatav;
import org.dromara.system.domain.vo.dashboard.WfCategoryWarningVo;

import java.util.HashMap;
import java.util.List;

/**
 * 首页驾驶舱Service接口
 *
 * @author Xsx
 * @date 2025-08-05
 */
public interface IDashboardService {



    HashMap<String, Object> getDashboardDataInner(Long employeeid, String tenantId);

    List<WfCategoryWarningVo> getCategoryWarningListInner(Long employeeid, String obj, String tenantId);

    List<HashMap<String, Object>> getDashboardDataOuter(Long employeeid);

    List<OuterDatav> getDataOuterList(Long employeeid, String obj);

    HashMap<String, Object> getOuterEmpinfo(Long employeeid);
}
