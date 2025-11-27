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
import org.dromara.system.domain.vo.TCodesMainVo;
import org.dromara.system.domain.bo.TCodesMainBo;
import org.dromara.system.service.ITCodesMainService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 海关基础数据主
 * 前端访问路由地址为:/system/codesMain
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/codesMain")
public class TCodesMainController extends BaseController {

    private final ITCodesMainService tCodesMainService;

    /**
     * 查询海关基础数据主列表
     */
    @SaCheckPermission(value = {"system:codesMain:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<TCodesMainVo> list(TCodesMainBo bo, PageQuery pageQuery) {
        return tCodesMainService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出海关基础数据主列表
     */
    @SaCheckPermission("system:codesMain:export")
    @Log(title = "海关基础数据主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TCodesMainBo bo, HttpServletResponse response) {
        List<TCodesMainVo> list = tCodesMainService.queryList(bo);
        ExcelUtil.exportExcel(list, "海关基础数据主", TCodesMainVo.class, response);
    }

    /**
     * 获取海关基础数据主详细信息
     *
     * @param codeobj 主键
     */
    @SaCheckPermission(value = {"system:codesMain:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{codeobj}")
    public R<TCodesMainVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String codeobj) {
        return R.ok(tCodesMainService.queryById(codeobj));
    }

    /**
     * 新增海关基础数据主
     */
    @SaCheckPermission("system:codesMain:add")
    @Log(title = "海关基础数据主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TCodesMainBo bo) {
        return toAjax(tCodesMainService.insertByBo(bo));
    }

    /**
     * 修改海关基础数据主
     */
    @SaCheckPermission("system:codesMain:edit")
    @Log(title = "海关基础数据主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TCodesMainBo bo) {
        return toAjax(tCodesMainService.updateByBo(bo));
    }

    /**
     * 删除海关基础数据主
     *
     * @param codeobjs 主键串
     */
    @SaCheckPermission("system:codesMain:remove")
    @Log(title = "海关基础数据主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{codeobjs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] codeobjs) {
        return toAjax(tCodesMainService.deleteWithValidByIds(List.of(codeobjs), true));
    }
}
