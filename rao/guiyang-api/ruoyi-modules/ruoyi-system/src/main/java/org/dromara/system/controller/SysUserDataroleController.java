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
import org.dromara.system.domain.vo.SysUserDataroleVo;
import org.dromara.system.domain.bo.SysUserDataroleBo;
import org.dromara.system.service.ISysUserDataroleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 用户和数据角色关联
 * 前端访问路由地址为:/system/userDatarole
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/userDatarole")
public class SysUserDataroleController extends BaseController {

    private final ISysUserDataroleService sysUserDataroleService;

    /**
     * 查询用户和数据角色关联列表
     */
    @SaCheckPermission(value = {"system:userDatarole:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysUserDataroleVo> list(SysUserDataroleBo bo, PageQuery pageQuery) {
        return sysUserDataroleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户和数据角色关联列表
     */
    @SaCheckPermission("system:userDatarole:export")
    @Log(title = "用户和数据角色关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysUserDataroleBo bo, HttpServletResponse response) {
        List<SysUserDataroleVo> list = sysUserDataroleService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户和数据角色关联", SysUserDataroleVo.class, response);
    }

    /**
     * 获取用户和数据角色关联详细信息
     *
     * @param userId 主键
     */
    @SaCheckPermission(value = {"system:userDatarole:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{userId}")
    public R<SysUserDataroleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long userId) {
        return R.ok(sysUserDataroleService.queryById(userId));
    }

    /**
     * 新增用户和数据角色关联
     */
    @SaCheckPermission("system:userDatarole:add")
    @Log(title = "用户和数据角色关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysUserDataroleBo bo) {
        return toAjax(sysUserDataroleService.insertByBo(bo));
    }

    /**
     * 修改用户和数据角色关联
     */
    @SaCheckPermission("system:userDatarole:edit")
    @Log(title = "用户和数据角色关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysUserDataroleBo bo) {
        return toAjax(sysUserDataroleService.updateByBo(bo));
    }

    /**
     * 删除用户和数据角色关联
     *
     * @param userIds 主键串
     */
    @SaCheckPermission("system:userDatarole:remove")
    @Log(title = "用户和数据角色关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] userIds) {
        return toAjax(sysUserDataroleService.deleteWithValidByIds(List.of(userIds), true));
    }
}
