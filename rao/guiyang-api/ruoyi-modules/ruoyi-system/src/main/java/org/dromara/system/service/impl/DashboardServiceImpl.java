package org.dromara.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.vo.dashboard.OuterDatav;
import org.dromara.system.domain.vo.dashboard.WfCategoryWarningVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.Dashboard;
import org.dromara.system.mapper.DashboardMapper;
import org.dromara.system.service.IDashboardService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.*;

/**
 * 首页驾驶舱Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-05
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class DashboardServiceImpl extends ServiceImpl<DashboardMapper, Dashboard> implements IDashboardService {

    private final DashboardMapper baseMapper;


    /**
     * 获取首页数据
     *
     * @param employeeid
     * @param tenantId
     * @return
     */
    @Override
    public HashMap<String, Object> getDashboardDataInner(Long employeeid, String tenantId) {

        HashMap<String, Object> res = MapUtil.newHashMap();
        List<Dict> list = baseMapper.getDashboardDataInner(employeeid, DateUtil.date(),tenantId);
        CollUtil.map(list, obj->{
            res.put(obj.getStr("dataobj"),obj);
            return obj;
        },false);
        return res;
    }

    /**
     * 获取分类预警详情列表
     *
     * @param employeeid
     * @param obj
     * @param tenantId
     * @return
     */
    @Override
    public List<WfCategoryWarningVo> getCategoryWarningListInner(Long employeeid, String obj, String tenantId) {

        List<WfCategoryWarningVo> list = baseMapper.getCategoryWarningListInner(employeeid,obj, DateUtil.date(), tenantId);

        return list;
    }

    /**
     * 获取首页数据驾驶舱数据合计 --  外部用户
     * @param employeeid
     * @return
     */
    @Override
    public List<HashMap<String, Object>> getDashboardDataOuter(Long employeeid) {
        List<HashMap<String, Object>> list = baseMapper.getDashboardDataOuter(employeeid);
        return list;
    }

    /**
     * 获取首页数据驾驶舱数据列表--  外部用户
     * @param employeeid
     * @param obj
     * @return
     */
    @Override
    public List<OuterDatav> getDataOuterList(Long employeeid, String obj) {
        List<OuterDatav> list = baseMapper.getDataOuterList( employeeid,  obj);
        return list;
    }

    @Override
    public HashMap<String, Object> getOuterEmpinfo(Long employeeid) {
        HashMap<String, Object> res = baseMapper.getOuterEmpinfo( employeeid);
        return res;
    }
}
