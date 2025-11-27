package org.dromara.system.controller;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.vo.dashboard.OuterDatav;
import org.dromara.system.domain.vo.dashboard.WfCategoryWarningVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.system.domain.vo.DashboardVo;
import org.dromara.system.domain.bo.DashboardBo;
import org.dromara.system.service.IDashboardService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 首页驾驶舱
 * 前端访问路由地址为:/system/Dashboard
 *
 * @author Xsx
 * @date 2025-08-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/Dashboard")
public class DashboardController extends BaseController {

    private static final Logger log = LoggerFactory.getLogger(DashboardController.class);
    private final IDashboardService dashboardService;

    /**
     * 获取首页数据驾驶舱数据合计 --内部用户
     */
    @GetMapping("/getDashboardData")
    public R<HashMap<String, Object>> getDashboardData() {
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (ObjectUtil.isEmpty(loginUser.getEmployeeid())){
            return R.ok(MapUtil.newHashMap());
        }
        HashMap<String, Object> res = MapUtil.newHashMap();
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isBlank(tenantId)){
            throw new ServiceException("无法获取租户信息");
        }
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())){
            String cachekey = loginUser.getEmployeeid().toString()+ "getDashboardData";
            if(RedisUtils.isExistsObject(cachekey)){
                res = RedisUtils.getCacheObject(cachekey);
            }else{
                res = dashboardService.getDashboardDataInner(loginUser.getEmployeeid(),tenantId);
                RedisUtils.setCacheObject(cachekey,res);
                RedisUtils.expire(cachekey,10L);
            }

        }else{

        }
        return R.ok(res);
    }

    /**
     * 获取首页数据驾驶舱数据列表  --内部用户
     */
    @GetMapping("/getCategoryWarningList")
    public R<List<WfCategoryWarningVo>> getCategoryWarningList(@RequestParam HashMap<String,Object>  params) {
        Dict parseparams = Dict.parse(params);

        if (ObjectUtil.isEmpty(parseparams.get("obj"))){
            throw new ServiceException("缺少分类编码");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();


        List<WfCategoryWarningVo> res = new ArrayList<>();
        if (ObjectUtil.isEmpty(loginUser.getEmployeeid())){
            return R.ok(res);
        }

        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isBlank(tenantId)){
            throw new ServiceException("无法获取租户信息");
        }

        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())){

            String cachekey = loginUser.getEmployeeid().toString()+ "getCategoryWarningList" + parseparams.get("obj");
            if(RedisUtils.isExistsObject(cachekey)){
                res = RedisUtils.getCacheList(cachekey);
            }else{
                res = dashboardService.getCategoryWarningListInner(loginUser.getEmployeeid(),parseparams.getStr("obj"),tenantId);
                RedisUtils.setCacheList(cachekey,res);
                RedisUtils.expire(cachekey,30L);
            }

        }else{

        }
        return R.ok(res);
    }


    /**
     * 获取首页数据驾驶舱数据合计 --  外部用户
     */
    @GetMapping("/getDashboardDataOuter")
    public R<HashMap<String, Object>> getDashboardDataOuter() {
        LoginUser loginUser = LoginHelper.getLoginUser();
        List<HashMap<String, Object>> res = new ArrayList<>();
        log.info("登录用户信息：{}", loginUser);
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())){

        }else{
            res = dashboardService.getDashboardDataOuter(loginUser.getEmployeeid());
        }
        if (res.size() > 0) {
            HashMap<String, Object> resm = res.get(0);
            //查询匹配的的结算员和单证员信息
            HashMap<String, Object> outinfo = dashboardService.getOuterEmpinfo(loginUser.getEmployeeid());
            resm.put("outinfo", outinfo);
            return R.ok(res.get(0));
        }
        return R.ok();
    }


    /**
     * 获取首页数据驾驶舱数据列表--  外部用户
     */
    @GetMapping("/getDataOuterList")
    public R<List<OuterDatav>> getDataOuterList(@RequestParam HashMap<String,Object>  params) {
        Dict parseparams = Dict.parse(params);

        if (ObjectUtil.isEmpty(parseparams.get("obj"))){
            throw new ServiceException("缺少分类编码");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        List<OuterDatav> res = new ArrayList<>();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())){

        }else{
            res = dashboardService.getDataOuterList(loginUser.getEmployeeid(),parseparams.getStr("obj"));
        }

        return R.ok(res);
    }
}
