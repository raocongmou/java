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
import org.dromara.system.domain.bo.IeInvoiceAttach1Bo;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;
import org.dromara.system.service.IIeInvoiceAttach1Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 单证单据打印
 * 前端访问路由地址为:/system/invoiceAttach1
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/invoiceAttach1")
public class IeInvoiceAttach1Controller extends BaseController {

    private final IIeInvoiceAttach1Service ieInvoiceAttach1Service;

    /**
     * 查询单证单据打印列表
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvoiceAttach1Vo> list(IeInvoiceAttach1Bo bo, PageQuery pageQuery) {

        return ieInvoiceAttach1Service.queryPageList(bo, pageQuery);
    }


    /**
     * 查询单证单据打印列表 根据invoiceno
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/listByNo")
    public TableDataInfo<IeInvoiceAttach1Vo> listByNo(IeInvoiceAttach1Bo bo) {

        return TableDataInfo.build(ieInvoiceAttach1Service.queryList(bo));
    }



    /**
     * 导出单证单据打印列表
     */
    @SaCheckPermission("system:INVOICES:export")
    @Log(title = "单证单据打印", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoiceAttach1Bo bo, HttpServletResponse response) {
        List<IeInvoiceAttach1Vo> list = ieInvoiceAttach1Service.queryList(bo);
        ExcelUtil.exportExcel(list, "单证单据打印", IeInvoiceAttach1Vo.class, response);
    }

    /**
     * 获取单证单据打印详细信息
     *
     * @param attchid 主键
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{attchid}")
    public R<IeInvoiceAttach1Vo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long attchid) {
        return R.ok(ieInvoiceAttach1Service.queryById(attchid));
    }

    /**
     * 新增单证单据打印
     */
    @SaCheckPermission("system:INVOICES:add")
    @Log(title = "单证单据打印", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvoiceAttach1Bo bo) {
        return toAjax(ieInvoiceAttach1Service.insertByBo(bo));
    }

    /**
     * 修改单证单据打印
     */
    @SaCheckPermission("system:INVOICES:edit")
    @Log(title = "单证单据打印", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvoiceAttach1Bo bo) {
        return toAjax(ieInvoiceAttach1Service.updateByBo(bo));
    }

    /**
     * 删除单证单据打印
     *
     * @param attchids 主键串
     */
    @SaCheckPermission("system:INVOICES:remove")
    @Log(title = "单证单据打印", businessType = BusinessType.DELETE)
    @DeleteMapping("/{attchids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] attchids) {
        return toAjax(ieInvoiceAttach1Service.deleteWithValidByIds(List.of(attchids), true));
    }
}
