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
import org.dromara.system.domain.vo.TMiddlegroundConfigVo;
import org.dromara.system.domain.bo.TMiddlegroundConfigBo;
import org.dromara.system.service.ITMiddlegroundConfigService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 控制台数据权限设置
 * 前端访问路由地址为:/system/middlegroundConfig
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/middlegroundConfig")
public class TMiddlegroundConfigController extends BaseController {

    private final ITMiddlegroundConfigService tMiddlegroundConfigService;

    /**
     * 查询控制台数据权限设置列表
     */
    @SaCheckPermission("system:middlegroundConfig:list")
    @GetMapping("/list")
    public TableDataInfo<TMiddlegroundConfigVo> list(TMiddlegroundConfigBo bo, PageQuery pageQuery) {
        return tMiddlegroundConfigService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出控制台数据权限设置列表
     */
    @SaCheckPermission("system:middlegroundConfig:export")
    @Log(title = "控制台数据权限设置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TMiddlegroundConfigBo bo, HttpServletResponse response) {
        List<TMiddlegroundConfigVo> list = tMiddlegroundConfigService.queryList(bo);
        ExcelUtil.exportExcel(list, "控制台数据权限设置", TMiddlegroundConfigVo.class, response);
    }

    /**
     * 获取控制台数据权限设置详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:middlegroundConfig:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<TMiddlegroundConfigVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(tMiddlegroundConfigService.queryById(pkid));
    }

    /**
     * 新增控制台数据权限设置
     */
    @SaCheckPermission("system:middlegroundConfig:add")
    @Log(title = "控制台数据权限设置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TMiddlegroundConfigBo bo) {
        return toAjax(tMiddlegroundConfigService.insertByBo(bo));
    }

    /**
     * 修改控制台数据权限设置
     */
    @SaCheckPermission("system:middlegroundConfig:edit")
    @Log(title = "控制台数据权限设置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TMiddlegroundConfigBo bo) {
        return toAjax(tMiddlegroundConfigService.updateByBo(bo));
    }

    /**
     * 删除控制台数据权限设置
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:middlegroundConfig:remove")
    @Log(title = "控制台数据权限设置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(tMiddlegroundConfigService.deleteWithValidByIds(List.of(pkids), true));
    }
}
