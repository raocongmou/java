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
import org.dromara.system.domain.vo.IeInvoicempendingVo;
import org.dromara.system.domain.bo.IeInvoicempendingBo;
import org.dromara.system.service.IIeInvoicempendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 单证受理商品
 * 前端访问路由地址为:/system/INVOICEMpending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/INVOICEMpending")
public class IeInvoicempendingController extends BaseController {

    private final IIeInvoicempendingService ieInvoicempendingService;

    /**
     * 查询单证受理商品列表
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvoicempendingVo> list(IeInvoicempendingBo bo, PageQuery pageQuery) {
        if (bo.getObjectNo() == null){
            bo.setObjectNo("SD01");
        }
        pageQuery.setOrderByColumn("RefNo");
        pageQuery.setIsAsc("asc");
        return ieInvoicempendingService.queryPageList(bo, pageQuery);
    }




    /**
     * 导出单证受理商品列表
     */
    @SaCheckPermission("system:invpending:export")
    @Log(title = "单证受理商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoicempendingBo bo, HttpServletResponse response) {
        List<IeInvoicempendingVo> list = ieInvoicempendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "单证受理商品", IeInvoicempendingVo.class, response);
    }

    /**
     * 获取单证受理商品详细信息
     *
     * @param InvoiceMId 主键
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{InvoiceMId}")
    public R<IeInvoicempendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long InvoiceMId) {
        return R.ok(ieInvoicempendingService.queryById(InvoiceMId));
    }

    /**
     * 新增单证受理商品
     */
    @SaCheckPermission("system:invpending:add")
    @Log(title = "单证受理商品", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvoicempendingBo bo) {
        return toAjax(ieInvoicempendingService.insertByBo(bo));
    }

    /**
     * 修改单证受理商品
     */
    @SaCheckPermission("system:invpending:edit")
    @Log(title = "单证受理商品", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvoicempendingBo bo) {
        return toAjax(ieInvoicempendingService.updateByBo(bo));
    }

    /**
     * 删除单证受理商品
     *
     * @param InvoiceMIds 主键串
     */
    @SaCheckPermission("system:invpending:remove")
    @Log(title = "单证受理商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InvoiceMIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] InvoiceMIds) {
        return toAjax(ieInvoicempendingService.deleteWithValidByIds(List.of(InvoiceMIds), true));
    }
}
