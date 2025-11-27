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
import org.dromara.system.domain.vo.IeVendcontpersonpendingVo;
import org.dromara.system.domain.bo.IeVendcontpersonpendingBo;
import org.dromara.system.service.IIeVendcontpersonpendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品准入联系信息
 * 前端访问路由地址为:/system/vendcontpersonpending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendcontpersonpending")
public class IeVendcontpersonpendingController extends BaseController {

    private final IIeVendcontpersonpendingService ieVendcontpersonpendingService;

    /**
     * 查询商品准入联系信息列表
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendcontpersonpendingVo> list(IeVendcontpersonpendingBo bo, PageQuery pageQuery) {
        return ieVendcontpersonpendingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品准入联系信息列表
     */
    @SaCheckPermission("system:vendorspending:export")
    @Log(title = "商品准入联系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendcontpersonpendingBo bo, HttpServletResponse response) {
        List<IeVendcontpersonpendingVo> list = ieVendcontpersonpendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品准入联系信息", IeVendcontpersonpendingVo.class, response);
    }

    /**
     * 获取商品准入联系信息详细信息
     *
     * @param VendorConperId 主键
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{VendorConperId}")
    public R<IeVendcontpersonpendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long VendorConperId) {
        return R.ok(ieVendcontpersonpendingService.queryById(VendorConperId));
    }

    /**
     * 新增商品准入联系信息
     */
    @SaCheckPermission("system:vendorspending:add")
    @Log(title = "商品准入联系信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendcontpersonpendingBo bo) {
        return toAjax(ieVendcontpersonpendingService.insertByBo(bo));
    }

    /**
     * 修改商品准入联系信息
     */
    @SaCheckPermission("system:vendorspending:edit")
    @Log(title = "商品准入联系信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendcontpersonpendingBo bo) {
        return toAjax(ieVendcontpersonpendingService.updateByBo(bo));
    }

    /**
     * 删除商品准入联系信息
     *
     * @param VendorConperIds 主键串
     */
    @SaCheckPermission("system:vendorspending:remove")
    @Log(title = "商品准入联系信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{VendorConperIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] VendorConperIds) {
        return toAjax(ieVendcontpersonpendingService.deleteWithValidByIds(List.of(VendorConperIds), true));
    }
}
