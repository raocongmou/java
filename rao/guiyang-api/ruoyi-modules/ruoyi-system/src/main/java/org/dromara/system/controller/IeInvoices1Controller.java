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
import org.dromara.system.domain.bo.IeInvoices1Bo;
import org.dromara.system.domain.vo.IeInvoices1Vo;
import org.dromara.system.service.IIeInvoices1Service;
import org.dromara.system.tools.CommTools;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 出口单证附加信息
 * 前端访问路由地址为:/system/Invoices1
 *
 * @author Xsx
 * @date 2025-01-07
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/Invoices1")
public class IeInvoices1Controller extends BaseController {

    private final IIeInvoices1Service ieInvoices1Service;

    /**
     * 查询出口单证附加信息列表
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvoices1Vo> list(IeInvoices1Bo bo, PageQuery pageQuery) {
        return ieInvoices1Service.queryPageList(bo, pageQuery);
    }

    /**
     * 导出出口单证附加信息列表
     */
    @SaCheckPermission("system:INVOICES:export")
    @Log(title = "出口单证附加信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoices1Bo bo, HttpServletResponse response) {
        List<IeInvoices1Vo> list = ieInvoices1Service.queryList(bo);
        ExcelUtil.exportExcel(list, "出口单证附加信息", IeInvoices1Vo.class, response);
    }

    /**
     * 获取出口单证附加信息详细信息
     *
     * @param InvoiceNo 主键
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getIeInvoices1")
    public R<IeInvoices1Vo> getInfo(@NotNull(message = "主键不能为空")
                                        @RequestParam("InvoiceNo") String InvoiceNo) {
        return R.ok(CommTools.clearStrBlankone(ieInvoices1Service.queryByNo(InvoiceNo)));
    }



    /**
     * 新增出口单证附加信息
     */
    @SaCheckPermission("system:INVOICES:add")
    @Log(title = "出口单证附加信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvoices1Bo bo) {
        return toAjax(ieInvoices1Service.insertByBo(bo));
    }

    /**
     * 修改出口单证附加信息
     */
    @SaCheckPermission("system:INVOICES:edit")
    @Log(title = "出口单证附加信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvoices1Bo bo) {
        return toAjax(ieInvoices1Service.updateByBo(bo));
    }

    /**
     * 删除出口单证附加信息
     *
     * @param InvoiceNos 主键串
     */
    @SaCheckPermission("system:INVOICES:remove")
    @Log(title = "出口单证附加信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InvoiceNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] InvoiceNos) {
        return toAjax(ieInvoices1Service.deleteWithValidByIds(List.of(InvoiceNos), true));
    }
}
