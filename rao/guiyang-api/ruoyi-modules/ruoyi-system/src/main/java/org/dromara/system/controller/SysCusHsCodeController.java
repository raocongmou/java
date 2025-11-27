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
import org.dromara.system.domain.vo.SysCusHsCodeVo;
import org.dromara.system.domain.bo.SysCusHsCodeBo;
import org.dromara.system.service.ISysCusHsCodeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 海关编码
 * 前端访问路由地址为:/system/cusHsCode
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/cusHsCode")
public class SysCusHsCodeController extends BaseController {

    private final ISysCusHsCodeService sysCusHsCodeService;

    /**
     * 查询海关编码列表
     */
    @SaCheckPermission(value = {"system:cusHsCode:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysCusHsCodeVo> list(SysCusHsCodeBo bo, PageQuery pageQuery) {
        return sysCusHsCodeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出海关编码列表
     */
    @SaCheckPermission("system:cusHsCode:export")
    @Log(title = "海关编码", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysCusHsCodeBo bo, HttpServletResponse response) {
        List<SysCusHsCodeVo> list = sysCusHsCodeService.queryList(bo);
        ExcelUtil.exportExcel(list, "海关编码", SysCusHsCodeVo.class, response);
    }

    /**
     * 获取海关编码详细信息
     *
     * @param hscode 主键
     */
    @SaCheckPermission(value = {"system:cusHsCode:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{hscode}")
    public R<SysCusHsCodeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String hscode) {
        return R.ok(sysCusHsCodeService.queryById(hscode));
    }

    /**
     * 新增海关编码
     */
    @SaCheckPermission("system:cusHsCode:add")
    @Log(title = "海关编码", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysCusHsCodeBo bo) {
        return toAjax(sysCusHsCodeService.insertByBo(bo));
    }

    /**
     * 修改海关编码
     */
    @SaCheckPermission("system:cusHsCode:edit")
    @Log(title = "海关编码", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysCusHsCodeBo bo) {
        return toAjax(sysCusHsCodeService.updateByBo(bo));
    }

    /**
     * 删除海关编码
     *
     * @param hscodes 主键串
     */
    @SaCheckPermission("system:cusHsCode:remove")
    @Log(title = "海关编码", businessType = BusinessType.DELETE)
    @DeleteMapping("/{hscodes}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] hscodes) {
        return toAjax(sysCusHsCodeService.deleteWithValidByIds(List.of(hscodes), true));
    }
}
