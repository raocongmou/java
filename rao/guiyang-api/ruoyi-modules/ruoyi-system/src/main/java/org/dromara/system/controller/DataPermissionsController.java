package org.dromara.system.controller;

import java.util.ArrayList;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.transaction.annotation.Transactional;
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
import org.dromara.system.domain.vo.DataPermissionsVo;
import org.dromara.system.domain.bo.DataPermissionsBo;
import org.dromara.system.service.IDataPermissionsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 数据权限关联
 * 前端访问路由地址为:/system/permissions
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/permissions")
public class DataPermissionsController extends BaseController {

    private final IDataPermissionsService dataPermissionsService;





    /**
     * 查询数据权限关联列表
     */
    @SaCheckPermission(value = {"system:permissions:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<DataPermissionsVo> list(DataPermissionsBo bo, PageQuery pageQuery) {
        return dataPermissionsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出数据权限关联列表
     */
    @SaCheckPermission("system:permissions:export")
    @Log(title = "数据权限关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DataPermissionsBo bo, HttpServletResponse response) {
        List<DataPermissionsVo> list = dataPermissionsService.queryList(bo);
        ExcelUtil.exportExcel(list, "数据权限关联", DataPermissionsVo.class, response);
    }

    /**
     * 获取数据权限关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:permissions:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<DataPermissionsVo> getInfo(@NotNull(message = "主键不能为空")
                                        @PathVariable Long id) {
        return R.ok(dataPermissionsService.queryById(id));
    }



    /**
     * 新增数据权限关联
     */
    @SaCheckPermission("system:permissions:add")
    @Log(title = "数据权限关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    @Transactional
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DataPermissionsBo bo) {

        return toAjax(dataPermissionsService.insertMerge(bo));
    }

    /**
     * 修改数据权限关联
     */
    @SaCheckPermission("system:permissions:edit")
    @Log(title = "数据权限关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DataPermissionsBo bo) {

        //先删除后插入
        List<Long>  ll = new ArrayList<>();
        ll.add(bo.getPermissionsId());
        Long[] ids = Convert.toLongArray(ll);
        dataPermissionsService.removeMerge(ids);

        DataPermissionsBo clone = ObjectUtil.clone(bo);
        clone.setPermissionsId(null);
        Boolean b = dataPermissionsService.insertMerge(clone);

        return toAjax(b);
    }

    /**
     * 删除数据权限关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:permissions:remove")
    @Log(title = "数据权限关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @Transactional
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {

        Boolean b = dataPermissionsService.removeMerge(ids);

        return toAjax(b);
    }
}
