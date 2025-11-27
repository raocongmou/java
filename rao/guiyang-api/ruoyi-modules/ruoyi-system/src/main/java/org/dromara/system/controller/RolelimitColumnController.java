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
import org.dromara.system.domain.vo.RolelimitColumnVo;
import org.dromara.system.domain.bo.RolelimitColumnBo;
import org.dromara.system.service.IRolelimitColumnService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 角色数据字段权限
 * 前端访问路由地址为:/system/column
 *
 * @author Xsx
 * @date 2024-12-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/column")
public class RolelimitColumnController extends BaseController {

    private final IRolelimitColumnService rolelimitColumnService;

    /**
     * 查询角色数据字段权限列表
     */
    @SaCheckPermission(value = {"system:tableandview:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<RolelimitColumnVo> list(RolelimitColumnBo bo, PageQuery pageQuery) {
        return rolelimitColumnService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出角色数据字段权限列表
     */
    @SaCheckPermission("system:tableandview:export")
    @Log(title = "角色数据字段权限", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(RolelimitColumnBo bo, HttpServletResponse response) {
        List<RolelimitColumnVo> list = rolelimitColumnService.queryList(bo);
        ExcelUtil.exportExcel(list, "角色数据字段权限", RolelimitColumnVo.class, response);
    }

    /**
     * 获取角色数据字段权限详细信息
     *
     * @param rolecolumnId 主键
     */
    @SaCheckPermission(value = {"system:tableandview:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{rolecolumnId}")
    public R<RolelimitColumnVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long rolecolumnId) {
        return R.ok(rolelimitColumnService.queryById(rolecolumnId));
    }

    /**
     * 新增角色数据字段权限
     */
    @SaCheckPermission("system:tableandview:add")
    @Log(title = "角色数据字段权限", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody RolelimitColumnBo bo) {
        return toAjax(rolelimitColumnService.insertByBo(bo));
    }

    /**
     * 修改角色数据字段权限
     */
    @SaCheckPermission("system:tableandview:edit")
    @Log(title = "角色数据字段权限", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody RolelimitColumnBo bo) {
        return toAjax(rolelimitColumnService.updateByBo(bo));
    }

    /**
     * 删除角色数据字段权限
     *
     * @param rolecolumnIds 主键串
     */
    @SaCheckPermission("system:tableandview:remove")
    @Log(title = "角色数据字段权限", businessType = BusinessType.DELETE)
    @DeleteMapping("/{rolecolumnIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] rolecolumnIds) {
        return toAjax(rolelimitColumnService.deleteWithValidByIds(List.of(rolecolumnIds), true));
    }
}
