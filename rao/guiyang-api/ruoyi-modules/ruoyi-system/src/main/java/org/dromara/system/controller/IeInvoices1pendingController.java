package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.IeInvoices1Vo;
import org.dromara.system.tools.CommTools;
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
import org.dromara.system.domain.vo.IeInvoices1pendingVo;
import org.dromara.system.domain.bo.IeInvoices1pendingBo;
import org.dromara.system.service.IIeInvoices1pendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 单证受理额外信息
 * 前端访问路由地址为:/system/Invoices1pending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/Invoices1pending")
public class IeInvoices1pendingController extends BaseController {

    private final IIeInvoices1pendingService ieInvoices1pendingService;

    /**
     * 查询单证受理额外信息列表
     */
    @SaCheckPermission("system:invpending:list")
    @GetMapping("/list")
    public TableDataInfo<IeInvoices1pendingVo> list(IeInvoices1pendingBo bo, PageQuery pageQuery) {
        return ieInvoices1pendingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出单证受理额外信息列表
     */
    @SaCheckPermission("system:invpending:export")
    @Log(title = "单证受理额外信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoices1pendingBo bo, HttpServletResponse response) {
        List<IeInvoices1pendingVo> list = ieInvoices1pendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "单证受理额外信息", IeInvoices1pendingVo.class, response);
    }



    /**
     * 新增单证受理额外信息
     */
    @SaCheckPermission("system:invpending:add")
    @Log(title = "单证受理额外信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvoices1pendingBo bo) {
        return toAjax(ieInvoices1pendingService.insertByBo(bo));
    }

    /**
     * 修改单证受理额外信息
     */
    @SaCheckPermission("system:invpending:edit")
    @Log(title = "单证受理额外信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvoices1pendingBo bo) {
        return toAjax(ieInvoices1pendingService.updateByBo(bo));
    }

    /**
     * 删除单证受理额外信息
     *
     * @param InvoiceNos 主键串
     */
    @SaCheckPermission("system:invpending:remove")
    @Log(title = "单证受理额外信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InvoiceNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] InvoiceNos) {
        return toAjax(ieInvoices1pendingService.deleteWithValidByIds(List.of(InvoiceNos), true));
    }


    /**
     * 获取出口单证附加信息详细信息
     *
     * @param invsid 主键
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getIeInvoices1")
    public R<IeInvoices1pendingVo> getIeInvoices1(@NotNull(message = "主键不能为空")
                                    @RequestParam("invsid") Integer invsid) {
        return R.ok(CommTools.clearStrBlankone(ieInvoices1pendingService.queryByUniqueid(invsid)));
    }
}
