package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IaDepartmentxBo;
import org.dromara.system.domain.bo.IeAuditgroupBo;
import org.dromara.system.domain.vo.IaDepartmentxVo;
import org.dromara.system.domain.vo.OrganizationVo;
import org.dromara.system.service.IIaDepartmentxService;
import org.dromara.system.service.IIeAuditgroupService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门组织机构
 * 前端访问路由地址为:/system/DepartmentX
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/DepartmentX")
public class IaDepartmentxController extends BaseController {

    private final IIaDepartmentxService iaDepartmentxService;

    /**
     * 查询部门组织机构列表
     */
    //@SaCheckPermission("system:DepartmentX:list")
    @GetMapping("/list")
    public TableDataInfo<IaDepartmentxVo> list(IaDepartmentxBo bo, PageQuery pageQuery) {
        return iaDepartmentxService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出部门组织机构列表
     */
    @SaCheckPermission("system:DepartmentX:export")
    @Log(title = "部门组织机构", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IaDepartmentxBo bo, HttpServletResponse response) {
        List<IaDepartmentxVo> list = iaDepartmentxService.queryList(bo);
        ExcelUtil.exportExcel(list, "部门组织机构", IaDepartmentxVo.class, response);
    }

    /**
     * 获取部门组织机构详细信息
     *
     * @param DeptID 主键
     */
    @SaCheckPermission(value = {"system:DepartmentX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{DeptID}")
    public R<IaDepartmentxVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long DeptID) {
        return R.ok(iaDepartmentxService.queryById(DeptID));
    }

    /**
     * 新增部门组织机构
     */
    @SaCheckPermission("system:DepartmentX:add")
    @Log(title = "新增部门组织机构", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IaDepartmentxBo bo) {
        iaDepartmentxService.insertByBo(bo);
        //插入数据共享组
        return R.ok();
    }

    /**
     * 修改部门组织机构
     */
    @SaCheckPermission("system:DepartmentX:edit")
    @Log(title = "修改部门组织机构", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IaDepartmentxBo bo) {
        //修改数据共享组
        return toAjax(iaDepartmentxService.updateByBo(bo));
    }

    /**
     * 删除部门组织机构
     *
     * @param DeptIDs 主键串
     */
    @SaCheckPermission("system:DepartmentX:remove")
    @Log(title = "删除部门组织机构", businessType = BusinessType.DELETE)
    @DeleteMapping("/{DeptIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] DeptIDs) {
        //删除数据共享组
        return toAjax(iaDepartmentxService.deleteWithValidByIds(List.of(DeptIDs), true));
    }

    //@SaCheckPermission("system:dept:tree")
    @GetMapping("/tree/data")
    public R<List<OrganizationVo>> tree(IaDepartmentxBo bo) {
        return R.ok(iaDepartmentxService.tree(bo));
    }
}
