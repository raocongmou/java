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
import org.dromara.system.domain.vo.IeVendorsExceptionVo;
import org.dromara.system.domain.bo.IeVendorsExceptionBo;
import org.dromara.system.service.IIeVendorsExceptionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 启信宝融资情况
 * 前端访问路由地址为:/system/vendorsException
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsException")
public class IeVendorsExceptionController extends BaseController {

    private final IIeVendorsExceptionService ieVendorsExceptionService;

    /**
     * 查询启信宝融资情况列表
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsExceptionVo> list(IeVendorsExceptionBo bo, PageQuery pageQuery) {
        return ieVendorsExceptionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出启信宝融资情况列表
     */
    @SaCheckPermission("system:vendorsGszm:export")
    @Log(title = "启信宝融资情况", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendorsExceptionBo bo, HttpServletResponse response) {
        List<IeVendorsExceptionVo> list = ieVendorsExceptionService.queryList(bo);
        ExcelUtil.exportExcel(list, "启信宝融资情况", IeVendorsExceptionVo.class, response);
    }

    /**
     * 获取启信宝融资情况详细信息
     *
     * @param infoid 主键
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{infoid}")
    public R<IeVendorsExceptionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long infoid) {
        return R.ok(ieVendorsExceptionService.queryById(infoid));
    }

    /**
     * 新增启信宝融资情况
     */
    @SaCheckPermission("system:vendorsGszm:add")
    @Log(title = "启信宝融资情况", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsExceptionBo bo) {
        return toAjax(ieVendorsExceptionService.insertByBo(bo));
    }

    /**
     * 修改启信宝融资情况
     */
    @SaCheckPermission("system:vendorsGszm:edit")
    @Log(title = "启信宝融资情况", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsExceptionBo bo) {
        return toAjax(ieVendorsExceptionService.updateByBo(bo));
    }

    /**
     * 删除启信宝融资情况
     *
     * @param infoids 主键串
     */
    @SaCheckPermission("system:vendorsGszm:remove")
    @Log(title = "启信宝融资情况", businessType = BusinessType.DELETE)
    @DeleteMapping("/{infoids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] infoids) {
        return toAjax(ieVendorsExceptionService.deleteWithValidByIds(List.of(infoids), true));
    }
}
