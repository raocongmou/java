package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IeStandarddocBo;
import org.dromara.system.domain.vo.IeStandarddocVo;
import org.dromara.system.service.IIeStandarddocService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 单据编号表
 * 前端访问路由地址为:/system/StandardDoc
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/StandardDoc")
public class IeStandarddocController extends BaseController {

    private final IIeStandarddocService ieStandarddocService;

    /**
     * 查询单据编号表列表
     */
    @SaCheckPermission(value = {"system:StandardDoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeStandarddocVo> list(IeStandarddocBo bo, PageQuery pageQuery) {
        return ieStandarddocService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出单据编号表列表
     */
    @SaCheckPermission("system:StandardDoc:export")
    @Log(title = "单据编号表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeStandarddocBo bo, HttpServletResponse response) {
        List<IeStandarddocVo> list = ieStandarddocService.queryList(bo);
        ExcelUtil.exportExcel(list, "单据编号表", IeStandarddocVo.class, response);
    }

    /**
     * 获取单据编号表详细信息
     *
     * @param ObjectNo 主键
     */
    @SaCheckPermission(value = {"system:StandardDoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ObjectNo}")
    public R<IeStandarddocVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String ObjectNo) {
        return R.ok(ieStandarddocService.queryById(ObjectNo));
    }

    /**
     * 新增单据编号表
     */
    @SaCheckPermission("system:StandardDoc:add")
    @Log(title = "单据编号表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeStandarddocBo bo) {
        return toAjax(ieStandarddocService.insertByBo(bo));
    }

    /**
     * 修改单据编号表
     */
    @SaCheckPermission("system:StandardDoc:edit")
    @Log(title = "单据编号表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeStandarddocBo bo) {
        return toAjax(ieStandarddocService.updateByBo(bo));
    }

    /**
     * 删除单据编号表
     *
     * @param ObjectNos 主键串
     */
    @SaCheckPermission("system:StandardDoc:remove")
    @Log(title = "单据编号表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ObjectNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] ObjectNos) {
        return toAjax(ieStandarddocService.deleteWithValidByIds(List.of(ObjectNos), true));
    }



}
