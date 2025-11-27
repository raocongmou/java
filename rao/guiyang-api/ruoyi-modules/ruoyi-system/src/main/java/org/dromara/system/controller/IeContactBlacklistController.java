package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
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
import org.dromara.system.domain.vo.IeContactBlacklistVo;
import org.dromara.system.domain.bo.IeContactBlacklistBo;
import org.dromara.system.service.IIeContactBlacklistService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 非实时结汇客户
 * 前端访问路由地址为:/system/contactBlacklist
 *
 * @author Xsx
 * @date 2025-02-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/contactBlacklist")
public class IeContactBlacklistController extends BaseController {

    private final IIeContactBlacklistService ieContactBlacklistService;

    /**
     * 查询非实时结汇客户列表
     */
    @SaCheckPermission(value = {"system:contactBlacklist:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeContactBlacklistVo> list(IeContactBlacklistBo bo, PageQuery pageQuery) {
        return ieContactBlacklistService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出非实时结汇客户列表
     */
    @SaCheckPermission("system:contactBlacklist:export")
    @Log(title = "非实时结汇客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeContactBlacklistBo bo, HttpServletResponse response) {
        List<IeContactBlacklistVo> list = ieContactBlacklistService.queryList(bo);
        ExcelUtil.exportExcel(list, "非实时结汇客户", IeContactBlacklistVo.class, response);
    }

    /**
     * 获取非实时结汇客户详细信息
     *
     * @param docid 主键
     */
    @SaCheckPermission(value = {"system:contactBlacklist:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{docid}")
    public R<IeContactBlacklistVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long docid) {
        return R.ok(ieContactBlacklistService.queryById(docid));
    }

    /**
     * 新增非实时结汇客户
     */
    @SaCheckPermission("system:contactBlacklist:add")
    @Log(title = "非实时结汇客户", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody IeContactBlacklistBo bo) {
        return R.ok("新增成功",ieContactBlacklistService.insertByBo(bo));
    }

    /**
     * 修改非实时结汇客户
     */
    @SaCheckPermission("system:contactBlacklist:edit")
    @Log(title = "非实时结汇客户", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Long> edit(@Validated(EditGroup.class) @RequestBody IeContactBlacklistBo bo) {
        return R.ok("更新成功",ieContactBlacklistService.updateByBo(bo));
    }

    /**
     * 删除非实时结汇客户
     *
     * @param docids 主键串
     */
    @SaCheckPermission("system:contactBlacklist:remove")
    @Log(title = "非实时结汇客户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{docids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] docids) {
        return toAjax(ieContactBlacklistService.deleteWithValidByIds(List.of(docids), true));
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
        ieContactBlacklistService.auditapply(spf,loginUser.getEmployeeid());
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
        ieContactBlacklistService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }




}
