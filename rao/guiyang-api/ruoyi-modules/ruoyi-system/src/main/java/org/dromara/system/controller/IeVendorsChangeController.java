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
import org.dromara.system.domain.vo.IeVendorsChangeVo;
import org.dromara.system.domain.bo.IeVendorsChangeBo;
import org.dromara.system.service.IIeVendorsChangeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 更名信息
 * 前端访问路由地址为:/system/vendorsChange
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsChange")
public class IeVendorsChangeController extends BaseController {

    private final IIeVendorsChangeService ieVendorsChangeService;

    /**
     * 查询更名信息列表
     */
    @SaCheckPermission(value = {"system:vendors:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsChangeVo> list(IeVendorsChangeBo bo, PageQuery pageQuery) {
        return ieVendorsChangeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出更名信息列表
     */
    @SaCheckPermission("system:vendors:export")
    @Log(title = "更名信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendorsChangeBo bo, HttpServletResponse response) {
        List<IeVendorsChangeVo> list = ieVendorsChangeService.queryList(bo);
        ExcelUtil.exportExcel(list, "更名信息", IeVendorsChangeVo.class, response);
    }

    /**
     * 获取更名信息详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:vendors:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeVendorsChangeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieVendorsChangeService.queryById(pkid));
    }

    /**
     * 新增更名信息
     */
    @SaCheckPermission("system:vendors:add")
    @Log(title = "更名信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<String> add(@Validated(AddGroup.class) @RequestBody IeVendorsChangeBo bo) {
        return R.ok("新增成功",ieVendorsChangeService.insertByBo(bo));
    }

    /**
     * 修改更名信息
     */
    @SaCheckPermission("system:vendors:edit")
    @Log(title = "更名信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsChangeBo bo) {
        return toAjax(ieVendorsChangeService.updateByBo(bo));
    }

    /**
     * 删除更名信息
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:vendors:remove")
    @Log(title = "更名信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieVendorsChangeService.deleteWithValidByIds(List.of(pkids), true));
    }
}
