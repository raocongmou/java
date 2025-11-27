package org.dromara.system.controller;

import java.util.List;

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
import org.dromara.system.domain.vo.UserDeptVo;
import org.dromara.system.domain.bo.UserDeptBo;
import org.dromara.system.service.IUserDeptService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 部门用户关联
 * 前端访问路由地址为:/system/userdept
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/userdept")
public class UserDeptController extends BaseController {

    private final IUserDeptService userDeptService;

    /**
     * 查询部门用户关联列表
     */
//    @SaCheckPermission(value = {"system:userdept:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<UserDeptVo> list(UserDeptBo bo, PageQuery pageQuery) {
        return userDeptService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出部门用户关联列表
     */
//    @SaCheckPermission("system:userdept:export")
    @Log(title = "部门用户关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UserDeptBo bo, HttpServletResponse response) {
        List<UserDeptVo> list = userDeptService.queryList(bo);
        ExcelUtil.exportExcel(list, "部门用户关联", UserDeptVo.class, response);
    }

    /**
     * 获取部门用户关联详细信息
     *
     * @param userId 主键
     */
//    @SaCheckPermission(value = {"system:userdept:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{userId}")
    public R<UserDeptVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long userId) {
        return R.ok(userDeptService.queryById(userId));
    }

    /**
     * 新增部门用户关联
     */
//    @SaCheckPermission("system:userdept:add")
    @Log(title = "部门用户关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UserDeptBo bo) {
        return toAjax(userDeptService.insertByBo(bo));
    }

    /**
     * 修改部门用户关联
     */
//    @SaCheckPermission("system:userdept:edit")
    @Log(title = "部门用户关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UserDeptBo bo) {
        return toAjax(userDeptService.updateByBo(bo));
    }

    /**
     * 删除部门用户关联
     *
     * @param userIds 主键串
     */
//    @SaCheckPermission("system:userdept:remove")
    @Log(title = "部门用户关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] userIds) {
        return toAjax(userDeptService.deleteWithValidByIds(List.of(userIds), true));
    }
}
