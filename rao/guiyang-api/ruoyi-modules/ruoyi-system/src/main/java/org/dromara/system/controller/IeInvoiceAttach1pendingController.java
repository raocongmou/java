package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.bo.IeInvoiceAttach1Bo;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;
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
import org.dromara.system.domain.vo.IeInvoiceAttach1pendingVo;
import org.dromara.system.domain.bo.IeInvoiceAttach1pendingBo;
import org.dromara.system.service.IIeInvoiceAttach1pendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 单据打印
 * 前端访问路由地址为:/system/invoiceAttach1pending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/invoiceAttach1pending")
public class IeInvoiceAttach1pendingController extends BaseController {

    private final IIeInvoiceAttach1pendingService ieInvoiceAttach1pendingService;

    /**
     * 查询单据打印列表
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvoiceAttach1pendingVo> list(IeInvoiceAttach1pendingBo bo, PageQuery pageQuery) {
        return ieInvoiceAttach1pendingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出单据打印列表
     */
    @SaCheckPermission("system:invpending:export")
    @Log(title = "单据打印", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoiceAttach1pendingBo bo, HttpServletResponse response) {
        List<IeInvoiceAttach1pendingVo> list = ieInvoiceAttach1pendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "单据打印", IeInvoiceAttach1pendingVo.class, response);
    }

    /**
     * 获取单据打印详细信息
     *
     * @param attchid 主键
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{attchid}")
    public R<IeInvoiceAttach1pendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long attchid) {
        return R.ok(ieInvoiceAttach1pendingService.queryById(attchid));
    }

    /**
     * 新增单据打印
     */
    @SaCheckPermission("system:invpending:add")
    @Log(title = "单据打印", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvoiceAttach1pendingBo bo) {
        return toAjax(ieInvoiceAttach1pendingService.insertByBo(bo));
    }

    /**
     * 修改单据打印
     */
    @SaCheckPermission("system:invpending:edit")
    @Log(title = "单据打印", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvoiceAttach1pendingBo bo) {
        return toAjax(ieInvoiceAttach1pendingService.updateByBo(bo));
    }

    /**
     * 删除单据打印
     *
     * @param attchids 主键串
     */
    @SaCheckPermission("system:invpending:remove")
    @Log(title = "单据打印", businessType = BusinessType.DELETE)
    @DeleteMapping("/{attchids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] attchids) {
        return toAjax(ieInvoiceAttach1pendingService.deleteWithValidByIds(List.of(attchids), true));
    }

    /**
     * 查询单证单据打印列表 根据invoiceno
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/listByNo")
    public TableDataInfo<IeInvoiceAttach1pendingVo> listByNo(IeInvoiceAttach1pendingBo bo) {

        return TableDataInfo.build(ieInvoiceAttach1pendingService.queryList(bo));
    }
}
