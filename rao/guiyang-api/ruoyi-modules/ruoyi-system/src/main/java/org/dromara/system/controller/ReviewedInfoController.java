package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.ReviewedUserinfo;
import org.dromara.system.domain.bo.CompanyInfoBo;
import org.dromara.system.domain.bo.ReviewedUserinfoBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.ReviewedUserinfoVo;
import org.dromara.system.service.ICompanyInfoService;
import org.dromara.system.service.IIeCmpytinfotService;
import org.dromara.system.service.IReviewedUserinfoService;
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
import org.dromara.system.domain.vo.ReviewedInfoVo;
import org.dromara.system.domain.bo.ReviewedInfoBo;
import org.dromara.system.service.IReviewedInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import javax.swing.*;

/**
 * 用户待审批记录
 * 前端访问路由地址为:/system/info
 *
 * @author Xsx
 * @date 2025-07-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/info")
public class ReviewedInfoController extends BaseController {

    private final IReviewedInfoService reviewedInfoService;
    private final IReviewedUserinfoService reviewedUserinfoService;

    /**
     * 查询用户待审批记录列表
     */
    @SaCheckPermission(value = {"system:info:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<ReviewedInfoVo> list(ReviewedInfoBo bo, PageQuery pageQuery) {
        return reviewedInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询注册用户待审批列表
     */
    @SaCheckPermission(value = {"system:info:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/userInfoList")
    public TableDataInfo<ReviewedUserinfoVo> list(ReviewedUserinfoBo bo, PageQuery pageQuery) {
        String tenantId = TenantHelper.getTenantId();
        if (ObjectUtil.notEqual(tenantId,"000000") && ObjectUtil.isNotEmpty(tenantId)){
            bo.setTenantId(tenantId);
        }
        return reviewedUserinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询注册用户已审批列表  服务商
     */
    @SaCheckPermission(value = {"system:infocom:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/userInfoListcom")
    public TableDataInfo<ReviewedUserinfoVo> userInfoListcom(ReviewedUserinfoBo bo, PageQuery pageQuery) {
        String tenantId = TenantHelper.getTenantId();
        if (ObjectUtil.isEmpty(tenantId)){
            throw new ServiceException("请选择一个服务商");

        }
        bo.setTenantId(tenantId);
        bo.setStatus(1);
        return reviewedUserinfoService.queryPageList(bo, pageQuery);
    }






    /**
     * 导出用户待审批记录列表
     */
    @SaCheckPermission("system:info:export")
    @Log(title = "用户待审批记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ReviewedInfoBo bo, HttpServletResponse response) {
        List<ReviewedInfoVo> list = reviewedInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户待审批记录", ReviewedInfoVo.class, response);
    }

    /**
     * 获取用户待审批记录详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:info:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<ReviewedInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(reviewedInfoService.queryById(pkid));
    }


    /**
     * 获取首页注册的待审核用户信息详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:info:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/Userinfo/{pkid}")
    public R<ReviewedUserinfoVo> getUserInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable Long pkid) {
        return R.ok(reviewedUserinfoService.queryById(pkid));
    }

    /**
     * 新增用户待审批记录
     */
    @SaCheckPermission("system:info:add")
    @Log(title = "用户待审批记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ReviewedInfoBo bo) {
        return toAjax(reviewedInfoService.insertByBo(bo));
    }

    /**
     * 修改用户待审批记录
     */
    @SaCheckPermission("system:info:edit")
    @Log(title = "用户待审批记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ReviewedInfoBo bo) {
        return toAjax(reviewedInfoService.updateByBo(bo));
    }


    /**
     * 修改首页注册的待审核用户信息
     */
    @SaCheckPermission("system:info:edit")
    @Log(title = "首页注册的待审核用户信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/editUserinfo")
    public R<Void> editUserinfo(@RequestBody ReviewedUserinfoBo bo) {
        return toAjax(reviewedUserinfoService.updateByBo(bo));
    }

    /**
     * 删除用户待审批记录
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:info:remove")
    @Log(title = "用户待审批记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(reviewedInfoService.deleteWithValidByIds(List.of(pkids), true));
    }


    /**
     * 审核待审批记录
     */
    @SaCheckPermission("system:info:audit")
    @Log(title = "审核待审记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/audit")
    public R<Void> audit(@RequestBody JSONObject params) {
        if (ObjectUtil.isEmpty(params.get("pkid"))){
            return R.fail("请选择待审记录");
        }

        ReviewedUserinfoBo reviewedUserinfoBo = new ReviewedUserinfoBo();
        if (ObjectUtil.equals(params.getInt("status"),1)){
            if (ObjectUtil.isEmpty(params.get("tenantId"))){
                return R.fail("请选择待服务商");
            }

            if (ObjectUtil.equals(params.get("tenantId"),"000000")){
                return R.fail("选择的公司信息未绑定服务商");
            }
            reviewedUserinfoBo.setTenantId(params.getStr("tenantId"));
        }



        reviewedUserinfoBo.setPkid(params.getLong("pkid"));
        reviewedUserinfoBo.setStatus(params.getInt("status"));



//        reviewedUserinfoBo.setIsCreate(params.getInt("is_create"));
        //编辑待审批注册用户信息
        reviewedUserinfoService.updateByBo(reviewedUserinfoBo);

        //记录到审核信息日志中去
        LoginUser loginUser = LoginHelper.getLoginUser();
        ReviewedInfoBo reviewedInfoBo = new ReviewedInfoBo();
        reviewedInfoBo.setRuid(reviewedUserinfoBo.getPkid());
        reviewedInfoBo.setEmpid(loginUser.getEmployeeid());
        reviewedInfoBo.setCreatetime(DateUtil.date().toLocalDateTime());
        reviewedInfoBo.setParaminfo(params.toString());
        reviewedInfoService.insertByBo(reviewedInfoBo);

        return R.ok("提交成功");

    }


    /**
     *  创建合作方信息
     */
    @SaCheckPermission("system:info:createuser")
    @Log(title = "创建登录信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/createuser")
    public R<Void> createuser(@RequestBody JSONObject params) {
        if (ObjectUtil.isEmpty(params.get("pkid"))){
            return R.fail("请选择一条记录");
        }

        JSONObject user = params.getJSONObject("user");

        reviewedUserinfoService.createuser(params);
        return R.ok("创建成功");
    }

    /**
     * 服务商创建合作方信息
     * @param params
     * @return
     */
    @SaCheckPermission("system:infocom:createuser")
    @Log(title = "创建登录信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/createusercom")
    public R<Void> createusercom(@RequestBody JSONObject params) {
        if (ObjectUtil.isEmpty(params.get("pkid"))){
            return R.fail("请选择一条记录");
        }

//        JSONObject user = params.getJSONObject("user");

        JSONObject hzf = params.getJSONObject("hzf");
        JSONObject employeex = hzf.getJSONObject("employeex");
        String tenantId = TenantHelper.getTenantId();
        employeex.set("tenantId",tenantId);
        reviewedUserinfoService.createuser(params);
        return R.ok("创建成功");
    }


    /**
     * 创建服务商, 运营平台专属
     */
    @SaCheckPermission("system:info:createcom")
    @Log(title = "创建服务商", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/createcom")
    public R<Void> createcom(@RequestBody JSONObject params) {

        CompanyInfoBo bo = BeanUtil.toBean(params, CompanyInfoBo.class);
        ReviewedUserinfoBo bo2 = BeanUtil.toBean(params, ReviewedUserinfoBo.class);
        return TenantHelper.ignore(()->{
            ICompanyInfoService companyInfoService = SpringUtils.getBean(ICompanyInfoService.class);
            companyInfoService.insertByBo(bo);

            //
            reviewedUserinfoService.updateCreateStatus(bo2.getPkid());

            return R.ok("创建公司联系信息成功");
        });

    }

}
