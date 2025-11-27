package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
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
import org.dromara.system.domain.vo.IeVendcontpersonVo;
import org.dromara.system.domain.bo.IeVendcontpersonBo;
import org.dromara.system.service.IIeVendcontpersonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内公司联系人
 * 前端访问路由地址为:/system/VendContPerson
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/VendContPerson")
public class IeVendcontpersonController extends BaseController {

    private final IIeVendcontpersonService ieVendcontpersonService;

    /**
     * 查询国内公司联系人列表
     */
    @SaCheckPermission(value = {"system:VendContPerson:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendcontpersonVo> list(IeVendcontpersonBo bo, PageQuery pageQuery) {
        return ieVendcontpersonService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内公司联系人列表
     */
    @SaCheckPermission("system:VendContPerson:export")
    @Log(title = "国内公司联系人", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendcontpersonBo bo, HttpServletResponse response) {
        List<IeVendcontpersonVo> list = ieVendcontpersonService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内公司联系人", IeVendcontpersonVo.class, response);
    }

    /**
     * 获取国内公司联系人详细信息
     *
     * @param VendorConperId 主键
     */
    @SaCheckPermission(value = {"system:VendContPerson:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{VendorConperId}")
    public R<IeVendcontpersonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long VendorConperId) {
        return R.ok(ieVendcontpersonService.queryById(VendorConperId));
    }

    /**
     * 新增国内公司联系人
     */
    @SaCheckPermission("system:VendContPerson:add")
    @Log(title = "国内公司联系人", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendcontpersonBo bo) {
        return toAjax(ieVendcontpersonService.insertByBo(bo));
    }

    /**
     * 修改国内公司联系人
     */
    @SaCheckPermission("system:VendContPerson:edit")
    @Log(title = "国内公司联系人", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendcontpersonBo bo) {
        return toAjax(ieVendcontpersonService.updateByBo(bo));
    }

    /**
     * 删除国内公司联系人
     *
     * @param VendorConperIds 主键串
     */
    @SaCheckPermission("system:VendContPerson:remove")
    @Log(title = "国内公司联系人", businessType = BusinessType.DELETE)
    @DeleteMapping("/{VendorConperIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] VendorConperIds) {
        return toAjax(ieVendcontpersonService.deleteWithValidByIds(List.of(VendorConperIds), true));
    }
}
