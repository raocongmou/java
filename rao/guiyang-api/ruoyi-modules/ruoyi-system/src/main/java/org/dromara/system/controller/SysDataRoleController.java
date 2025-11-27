package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.constant.UserConstants;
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
import org.dromara.system.domain.vo.SysDataRoleVo;
import org.dromara.system.domain.bo.SysDataRoleBo;
import org.dromara.system.service.ISysDataRoleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 数据权限角色信息
 * 前端访问路由地址为:/system/dataRole
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dataRole")
public class SysDataRoleController extends BaseController {

    private final ISysDataRoleService sysDataRoleService;

    /**
     * 查询数据权限角色信息列表
     */
    @SaCheckPermission(value = {"system:dataRole:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysDataRoleVo> list(SysDataRoleBo bo, PageQuery pageQuery) {
        return sysDataRoleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出数据权限角色信息列表
     */
    @SaCheckPermission("system:dataRole:export")
    @Log(title = "数据权限角色信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysDataRoleBo bo, HttpServletResponse response) {
        List<SysDataRoleVo> list = sysDataRoleService.queryList(bo);
        ExcelUtil.exportExcel(list, "数据权限角色信息", SysDataRoleVo.class, response);
    }

    /**
     * 获取数据权限角色信息详细信息
     *
     * @param dataroleId 主键
     */
    @SaCheckPermission(value = {"system:dataRole:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{dataroleId}")
    public R<SysDataRoleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long dataroleId) {
        return R.ok(sysDataRoleService.queryById(dataroleId));
    }

    /**
     * 新增数据权限角色信息
     */
    @SaCheckPermission("system:dataRole:add")
    @Log(title = "数据权限角色信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysDataRoleBo bo) {
        return toAjax(sysDataRoleService.insertByBo(bo));
    }

    /**
     * 修改数据权限角色信息
     */
    @SaCheckPermission("system:dataRole:edit")
    @Log(title = "数据权限角色信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysDataRoleBo bo) {
        return toAjax(sysDataRoleService.updateByBo(bo));
    }

    /**
     * 删除数据权限角色信息
     *
     * @param dataroleIds 主键串
     */
    @SaCheckPermission("system:dataRole:remove")
    @Log(title = "数据权限角色信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{dataroleIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] dataroleIds) {
        return toAjax(sysDataRoleService.deleteWithValidByIds(List.of(dataroleIds), true));
    }


    /**
     * 获取分页数据角色信息
     */
    @SaCheckPermission(value = {"system:dataRole:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getPagelist")
    public R<Page<SysDataRoleVo>> getPagelist(PageQuery pageQuery, SysDataRoleBo bo) {

        bo.setStatus(UserConstants.ROLE_NORMAL);
        Page<SysDataRoleVo> sysDataRoleVoPage = sysDataRoleService.selectVoListPageWithoutSuper(bo, pageQuery);
        return R.ok(sysDataRoleVoPage);
    }

}
