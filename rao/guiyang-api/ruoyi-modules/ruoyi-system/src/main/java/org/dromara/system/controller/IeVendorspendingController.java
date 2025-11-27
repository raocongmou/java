package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.system.domain.vo.IeVendorspendingVo;
import org.dromara.system.domain.bo.IeVendorspendingBo;
import org.dromara.system.service.IIeVendorspendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 供应商准入主表
 * 前端访问路由地址为:/system/vendorspending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorspending")
public class IeVendorspendingController extends BaseController {

    private final IIeVendorspendingService ieVendorspendingService;

    /**
     * 查询供应商准入主表列表
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorspendingVo> list(IeVendorspendingBo bo, PageQuery pageQuery) {
        return ieVendorspendingService.queryPageListV(bo, pageQuery);
    }

    /**
     * 导出供应商准入主表列表
     */
    @SaCheckPermission("system:vendorspending:export")
    @Log(title = "供应商准入主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendorspendingBo bo, HttpServletResponse response) {
        List<IeVendorspendingVo> list = ieVendorspendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "供应商准入主表", IeVendorspendingVo.class, response);
    }

    /**
     * 获取供应商准入主表详细信息
     *
     * @param vendorno 主键
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{vendorno}")
    public R<IeVendorspendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String vendorno) {

        IeVendorspendingVo ieVendorspendingVo = ieVendorspendingService.queryById(vendorno);

        return R.ok(ieVendorspendingVo);
    }

    /**
     * 新增供应商准入主表
     */
    @SaCheckPermission("system:vendorspending:add")
    @Log(title = "供应商准入主表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<String> add(@RequestBody IeVendorspendingBo bo) {
        ieVendorspendingService.add(bo);
        return R.ok("新增成功",bo.getVendorno());
    }

    /**
     * 修改供应商准入主表
     */
    @SaCheckPermission("system:vendorspending:edit")
    @Log(title = "供应商准入主表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<String> edit(@RequestBody IeVendorspendingBo bo) {
        String edit = ieVendorspendingService.edit(bo);
        return R.ok("更新成功",edit);
    }

    /**
     * 删除供应商准入主表
     *
     * @param vendornos 主键串
     */
    @SaCheckPermission("system:vendorspending:remove")
    @Log(title = "供应商准入主表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{vendornos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] vendornos) {
        return toAjax(ieVendorspendingService.deleteWithValidByIds(List.of(vendornos), true));
    }



    /**
     * 提交审核
     */
    @SaCheckPermission("system:customerpdt:tijiao")
    @PostMapping("/tijiaoshenhe")
    public R<Void> tijiaoshenhe(@RequestBody JSONObject param) {
        ieVendorspendingService.tijiaoshenhe(param);
        return toAjax(1);
    }

    /**
     * 通过审批
     */
    @SaCheckPermission("system:customerpdt:audit")
    @PostMapping("/passshenpi")
    public R<Void> passshenpi(@RequestBody IeVendorspendingBo bo) {
        ieVendorspendingService.passshenpi(bo);
        return toAjax(1);
    }

    /**
     * 退回和不予受理按钮
     */
    @SaCheckPermission("system:invpending:audit")
    @PostMapping("/denyinvo")
    public R<String> denyinvo(@RequestBody JSONObject param) {
        String denymsg = ieVendorspendingService.denyinvo(param);
        return R.ok(denymsg);
    }
}
