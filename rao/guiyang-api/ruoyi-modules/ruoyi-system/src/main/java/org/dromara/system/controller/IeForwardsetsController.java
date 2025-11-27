package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.IeForwardsetsBo;
import org.dromara.system.domain.bo.IePaymentsBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeForwardsetsVo;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeForwardsetsService;
import org.dromara.system.service.IIePaymentsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 远期结汇
 * 前端访问路由地址为:/system/forwardsets
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/forwardsets")
public class IeForwardsetsController extends BaseController {

    private final IIeForwardsetsService ieForwardsetsService;

    private final IIePaymentsService iePaymentsService;

    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询远期结汇列表
     */
    @SaCheckPermission(value = {"system:forwardsets:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeForwardsetsVo> list(IeForwardsetsBo bo, PageQuery pageQuery) {
        return ieForwardsetsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出远期结汇列表
     */
    @SaCheckPermission("system:forwardsets:export")
    @Log(title = "远期结汇", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeForwardsetsBo bo, HttpServletResponse response) {
        List<IeForwardsetsVo> list = ieForwardsetsService.queryList(bo);
        ExcelUtil.exportExcel(list, "远期结汇", IeForwardsetsVo.class, response);
    }

    /**
     * 获取远期结汇详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:forwardsets:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeForwardsetsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieForwardsetsService.queryById(pkid));
    }

    /**
     * 新增远期结汇
     */
    @SaCheckPermission("system:forwardsets:add")
    @Log(title = "远期结汇", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Map<String,Object>> add(@Validated(AddGroup.class) @RequestBody IeForwardsetsBo bo) {
        return R.ok("新增成功",ieForwardsetsService.insertByBo(bo));
    }

    /**
     * 修改远期结汇
     */
    @SaCheckPermission("system:forwardsets:edit")
    @Log(title = "远期结汇", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Map<String,Object>> edit(@Validated(EditGroup.class) @RequestBody IeForwardsetsBo bo) {
        return R.ok("新增成功",ieForwardsetsService.updateByBo(bo));
    }

    /**
     * 删除远期结汇
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:forwardsets:remove")
    @Log(title = "远期结汇", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieForwardsetsService.deleteWithValidByIds(List.of(pkids), true));
    }




    /**
     * 远期结汇付款单
     *
     * @param pkid 主键串
     */
    @SaCheckPermission("system:forwardsets:edit")
    @Log(title = "远期结汇付款单", businessType = BusinessType.OTHER)
    @PostMapping("/payment/{pkid}")
    @RepeatSubmit()
    public R payment(@PathVariable("pkid") Long pkid) {
        return R.ok("付款单生成成功",ieForwardsetsService.payment(pkid));
    }


    /**
     * 远期结汇终止
     *
     * @param pkid 主键串
     */
    @SaCheckPermission("system:forwardsets:edit")
    @Log(title = "远期结汇终止", businessType = BusinessType.OTHER)
    @PostMapping("/termination/{pkid}")
    @RepeatSubmit()
    public R termination(@PathVariable("pkid") Long pkid) {
        return R.ok("远期结汇终止成功",ieForwardsetsService.termination(pkid));
    }


    /**
     * 查询远期结汇列表
     */
    @SaCheckPermission({"system:forwardsets:query", "system:settlements:add", "system:settlements:edit"})
    @GetMapping("/getIeForwardsetsList")
    public TableDataInfo<IeForwardsetsVo> getIeForwardsetsList(IeForwardsetsBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
//        if (LoginHelper.isSuperAdmin()){
//            loginUser.setUserId(1989L);
//        }
        return ieForwardsetsService.getIeForwardsetsList(loginUser.getEmployeeid().intValue(),bo, pageQuery);
    }



    /**
     * 查询远期结汇付款单列表
     */
    @SaCheckPermission(value = {"system:forwardsets:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/payments/list")
    public TableDataInfo<IePaymentsVo> getPaymentsList(IePaymentsBo bo, PageQuery pageQuery) {
        return iePaymentsService.queryPageList(bo, pageQuery);
    }


    /**
     * 提交审批
     */
    @SaCheckPermission("system:forwardsets:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieForwardsetsService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:forwardsets:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieForwardsetsService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


}
