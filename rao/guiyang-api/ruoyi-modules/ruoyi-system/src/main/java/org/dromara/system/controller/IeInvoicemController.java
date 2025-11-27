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
import org.dromara.system.domain.bo.IeInvoicemBo;
import org.dromara.system.domain.vo.IeInvoicemVo;
import org.dromara.system.service.IIeInvoicemService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * 出口单证商品明细
 * 前端访问路由地址为:/system/INVOICEM
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/INVOICEM")
public class IeInvoicemController extends BaseController {

    private final IIeInvoicemService ieInvoicemService;

    /**
     * 查询出口单证商品明细列表
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HashMap<String, Object>> list(IeInvoicemBo bo, PageQuery pageQuery) {
        if (bo.getObjectNo() == null){
            bo.setObjectNo("SD01");
        }
        pageQuery.setOrderByColumn("RefNo");
        pageQuery.setIsAsc("asc");
        pageQuery.setPageSize(-1);
        return ieInvoicemService.queryPageList(bo, pageQuery);
    }



    /**
     * 导出出口单证商品明细列表
     */
    @SaCheckPermission("system:INVOICES:export")
    @Log(title = "出口单证商品明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoicemBo bo, HttpServletResponse response) {
        List<IeInvoicemVo> list = ieInvoicemService.queryList(bo);
        ExcelUtil.exportExcel(list, "出口单证商品明细", IeInvoicemVo.class, response);
    }

    /**
     * 获取出口单证商品明细详细信息
     *
     * @param InvoiceMId 主键
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{InvoiceMId}")
    public R<IeInvoicemVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long InvoiceMId) {
        return R.ok(ieInvoicemService.queryById(InvoiceMId));
    }

    /**
     * 新增出口单证商品明细
     */
    @SaCheckPermission("system:INVOICES:add")
    @Log(title = "出口单证商品明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvoicemBo bo) {
        return toAjax(ieInvoicemService.insertByBo(bo));
    }

    /**
     * 修改出口单证商品明细
     */
    @SaCheckPermission("system:INVOICES:edit")
    @Log(title = "出口单证商品明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvoicemBo bo) {
        return toAjax(ieInvoicemService.updateByBo(bo));
    }

    /**
     * 删除出口单证商品明细
     *
     * @param InvoiceMIds 主键串
     */
    @SaCheckPermission("system:INVOICES:remove")
    @Log(title = "出口单证商品明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InvoiceMIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] InvoiceMIds) {
        return toAjax(ieInvoicemService.deleteWithValidByIds(List.of(InvoiceMIds), true));
    }


    /**
     * 判断是否 涉及军民两用物资
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/checkIsJMLY")
    public R<String> checkIsJMLY(IeInvoicemBo bo) {
        return R.ok(ieInvoicemService.checkIsJMLY(bo));
    }

}
