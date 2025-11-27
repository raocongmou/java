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
import org.dromara.system.domain.vo.SysProjectVo;
import org.dromara.system.domain.bo.SysProjectBo;
import org.dromara.system.service.ISysProjectService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 项目
 * 前端访问路由地址为:/system/project
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/project")
public class SysProjectController extends BaseController {

    private final ISysProjectService sysProjectService;

    /**
     * 查询项目列表
     */
    @SaCheckPermission(value = {"system:project:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysProjectVo> list(SysProjectBo bo, PageQuery pageQuery) {
        return sysProjectService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目列表
     */
    @SaCheckPermission("system:project:export")
    @Log(title = "项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysProjectBo bo, HttpServletResponse response) {
        List<SysProjectVo> list = sysProjectService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目", SysProjectVo.class, response);
    }

    /**
     * 获取项目详细信息
     *
     * @param projectId 主键
     */
    @SaCheckPermission(value = {"system:project:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{projectId}")
    public R<SysProjectVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long projectId) {
        return R.ok(sysProjectService.queryById(projectId));
    }

    /**
     * 新增项目
     */
    @SaCheckPermission("system:project:add")
    @Log(title = "项目", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysProjectBo bo) {
        return toAjax(sysProjectService.insertByBo(bo));
    }

    /**
     * 修改项目
     */
    @SaCheckPermission("system:project:edit")
    @Log(title = "项目", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysProjectBo bo) {
        return toAjax(sysProjectService.updateByBo(bo));
    }

    /**
     * 删除项目
     *
     * @param projectIds 主键串
     */
    @SaCheckPermission("system:project:remove")
    @Log(title = "项目", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] projectIds) {
        return toAjax(sysProjectService.deleteWithValidByIds(List.of(projectIds), true));
    }
}
