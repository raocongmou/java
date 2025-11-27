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
import org.dromara.system.domain.vo.HhywImpnotics1Vo;
import org.dromara.system.domain.bo.HhywImpnotics1Bo;
import org.dromara.system.service.IHhywImpnotics1Service;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口到单辅助
 * 前端访问路由地址为:/system/impnotics1
 *
 * @author Xsx
 * @date 2025-09-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impnotics1")
public class HhywImpnotics1Controller extends BaseController {

    private final IHhywImpnotics1Service hhywImpnotics1Service;

    /**
     * 查询进口到单辅助列表
     */
    @SaCheckPermission("system:impnotics1:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpnotics1Vo> list(HhywImpnotics1Bo bo, PageQuery pageQuery) {
        return hhywImpnotics1Service.queryPageList(bo, pageQuery);
    }

    /**
     * 导出进口到单辅助列表
     */
    @SaCheckPermission("system:impnotics1:export")
    @Log(title = "进口到单辅助", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpnotics1Bo bo, HttpServletResponse response) {
        List<HhywImpnotics1Vo> list = hhywImpnotics1Service.queryList(bo);
        ExcelUtil.exportExcel(list, "进口到单辅助", HhywImpnotics1Vo.class, response);
    }

    /**
     * 获取进口到单辅助详细信息
     *
     * @param controlb 主键
     */
    @SaCheckPermission(value = {"system:impnotics1:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{controlb}")
    public R<HhywImpnotics1Vo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String controlb) {
        return R.ok(hhywImpnotics1Service.queryById(controlb));
    }

    /**
     * 新增进口到单辅助
     */
    @SaCheckPermission("system:impnotics1:add")
    @Log(title = "进口到单辅助", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpnotics1Bo bo) {
        return toAjax(hhywImpnotics1Service.insertByBo(bo));
    }

    /**
     * 修改进口到单辅助
     */
    @SaCheckPermission("system:impnotics1:edit")
    @Log(title = "进口到单辅助", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpnotics1Bo bo) {
        return toAjax(hhywImpnotics1Service.updateByBo(bo));
    }

    /**
     * 删除进口到单辅助
     *
     * @param controlbs 主键串
     */
    @SaCheckPermission("system:impnotics1:remove")
    @Log(title = "进口到单辅助", businessType = BusinessType.DELETE)
    @DeleteMapping("/{controlbs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] controlbs) {
        return toAjax(hhywImpnotics1Service.deleteWithValidByIds(List.of(controlbs), true));
    }
}
