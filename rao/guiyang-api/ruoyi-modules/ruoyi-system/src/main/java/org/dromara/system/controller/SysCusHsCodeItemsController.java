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
import org.dromara.system.domain.vo.SysCusHsCodeItemsVo;
import org.dromara.system.domain.bo.SysCusHsCodeItemsBo;
import org.dromara.system.service.ISysCusHsCodeItemsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 海关编码申报要素
 * 前端访问路由地址为:/system/cusHsCodeItems
 *
 * @author Xsx
 * @date 2025-02-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/cusHsCodeItems")
public class SysCusHsCodeItemsController extends BaseController {

    private final ISysCusHsCodeItemsService sysCusHsCodeItemsService;

    /**
     * 查询海关编码申报要素列表
     */
    @SaCheckPermission(value = {"system:cusHsCodeItems:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysCusHsCodeItemsVo> list(SysCusHsCodeItemsBo bo, PageQuery pageQuery) {
        return sysCusHsCodeItemsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出海关编码申报要素列表
     */
    @SaCheckPermission("system:cusHsCodeItems:export")
    @Log(title = "海关编码申报要素", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysCusHsCodeItemsBo bo, HttpServletResponse response) {
        List<SysCusHsCodeItemsVo> list = sysCusHsCodeItemsService.queryList(bo);
        ExcelUtil.exportExcel(list, "海关编码申报要素", SysCusHsCodeItemsVo.class, response);
    }

    /**
     * 获取海关编码申报要素详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:cusHsCodeItems:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<SysCusHsCodeItemsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(sysCusHsCodeItemsService.queryById(pkid));
    }

    /**
     * 新增海关编码申报要素
     */
    @SaCheckPermission("system:cusHsCodeItems:add")
    @Log(title = "海关编码申报要素", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysCusHsCodeItemsBo bo) {
        return toAjax(sysCusHsCodeItemsService.insertByBo(bo));
    }

    /**
     * 修改海关编码申报要素
     */
    @SaCheckPermission("system:cusHsCodeItems:edit")
    @Log(title = "海关编码申报要素", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysCusHsCodeItemsBo bo) {
        return toAjax(sysCusHsCodeItemsService.updateByBo(bo));
    }

    /**
     * 删除海关编码申报要素
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:cusHsCodeItems:remove")
    @Log(title = "海关编码申报要素", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(sysCusHsCodeItemsService.deleteWithValidByIds(List.of(pkids), true));
    }
}
