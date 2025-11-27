package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.DataPermissionsOnlyuserVo;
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

import org.dromara.system.domain.bo.DataPermissionsOnlyuserBo;
import org.dromara.system.service.IDataPermissionsOnlyuserService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 数据权限最终转换
 * 前端访问路由地址为:/system/permissionsOnlyuser
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/permissionsOnlyuser")
public class DataPermissionsOnlyuserController extends BaseController {

    private final IDataPermissionsOnlyuserService dataPermissionsOnlyuserService;

    /**
     * 查询数据权限最终转换列表
     */
    @SaCheckPermission(value = {"system:permissionsOnlyuser:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<DataPermissionsOnlyuserVo> list(DataPermissionsOnlyuserBo bo, PageQuery pageQuery) {
        return dataPermissionsOnlyuserService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出数据权限最终转换列表
     */
    @SaCheckPermission("system:permissionsOnlyuser:export")
    @Log(title = "数据权限最终转换", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DataPermissionsOnlyuserBo bo, HttpServletResponse response) {
        List<DataPermissionsOnlyuserVo> list = dataPermissionsOnlyuserService.queryList(bo);
        ExcelUtil.exportExcel(list, "数据权限最终转换", DataPermissionsOnlyuserVo.class, response);
    }

    /**
     * 获取数据权限最终转换详细信息
     *
     * @param permissionsuId 主键
     */
    @SaCheckPermission(value = {"system:permissionsOnlyuser:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{permissionsuId}")
    public R<DataPermissionsOnlyuserVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long permissionsuId) {
        return R.ok(dataPermissionsOnlyuserService.queryById(permissionsuId));
    }

    /**
     * 新增数据权限最终转换
     */
    @SaCheckPermission("system:permissionsOnlyuser:add")
    @Log(title = "数据权限最终转换", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DataPermissionsOnlyuserBo bo) {
        return toAjax(dataPermissionsOnlyuserService.insertByBo(bo));
    }

    /**
     * 修改数据权限最终转换
     */
    @SaCheckPermission("system:permissionsOnlyuser:edit")
    @Log(title = "数据权限最终转换", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DataPermissionsOnlyuserBo bo) {
        return toAjax(dataPermissionsOnlyuserService.updateByBo(bo));
    }

    /**
     * 删除数据权限最终转换
     *
     * @param permissionsuIds 主键串
     */
    @SaCheckPermission("system:permissionsOnlyuser:remove")
    @Log(title = "数据权限最终转换", businessType = BusinessType.DELETE)
    @DeleteMapping("/{permissionsuIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] permissionsuIds) {
        return toAjax(dataPermissionsOnlyuserService.deleteWithValidByIds(List.of(permissionsuIds), true));
    }
}
