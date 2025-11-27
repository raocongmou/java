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
import org.dromara.system.domain.vo.DataPermissionsNetVo;
import org.dromara.system.domain.bo.DataPermissionsNetBo;
import org.dromara.system.service.IDataPermissionsNetService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * data_permissions和data_permissions_onlyuser的id关联
 * 前端访问路由地址为:/system/permissionsNet
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/permissionsNet")
public class DataPermissionsNetController extends BaseController {

    private final IDataPermissionsNetService dataPermissionsNetService;

    /**
     * 查询data_permissions和data_permissions_onlyuser的id关联列表
     */
    @SaCheckPermission(value = {"system:permissionsNet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<DataPermissionsNetVo> list(DataPermissionsNetBo bo, PageQuery pageQuery) {
        return dataPermissionsNetService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出data_permissions和data_permissions_onlyuser的id关联列表
     */
    @SaCheckPermission("system:permissionsNet:export")
    @Log(title = "data_permissions和data_permissions_onlyuser的id关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DataPermissionsNetBo bo, HttpServletResponse response) {
        List<DataPermissionsNetVo> list = dataPermissionsNetService.queryList(bo);
        ExcelUtil.exportExcel(list, "data_permissions和data_permissions_onlyuser的id关联", DataPermissionsNetVo.class, response);
    }

    /**
     * 获取data_permissions和data_permissions_onlyuser的id关联详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:permissionsNet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<DataPermissionsNetVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(dataPermissionsNetService.queryById(pkid));
    }

    /**
     * 新增data_permissions和data_permissions_onlyuser的id关联
     */
    @SaCheckPermission("system:permissionsNet:add")
    @Log(title = "data_permissions和data_permissions_onlyuser的id关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DataPermissionsNetBo bo) {
        return toAjax(dataPermissionsNetService.insertByBo(bo));
    }

    /**
     * 修改data_permissions和data_permissions_onlyuser的id关联
     */
    @SaCheckPermission("system:permissionsNet:edit")
    @Log(title = "data_permissions和data_permissions_onlyuser的id关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DataPermissionsNetBo bo) {
        return toAjax(dataPermissionsNetService.updateByBo(bo));
    }

    /**
     * 删除data_permissions和data_permissions_onlyuser的id关联
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:permissionsNet:remove")
    @Log(title = "data_permissions和data_permissions_onlyuser的id关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(dataPermissionsNetService.deleteWithValidByIds(List.of(pkids), true));
    }
}
