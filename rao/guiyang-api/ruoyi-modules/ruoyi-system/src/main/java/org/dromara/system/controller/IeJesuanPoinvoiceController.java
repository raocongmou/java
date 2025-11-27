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
import org.dromara.system.domain.vo.IeJesuanPoinvoiceVo;
import org.dromara.system.domain.bo.IeJesuanPoinvoiceBo;
import org.dromara.system.service.IIeJesuanPoinvoiceService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 结算单开票信息
 * 前端访问路由地址为:/system/jesuanPoinvoice
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/jesuanPoinvoice")
public class IeJesuanPoinvoiceController extends BaseController {

    private final IIeJesuanPoinvoiceService ieJesuanPoinvoiceService;

    /**
     * 查询结算单开票信息列表
     */
    @SaCheckPermission(value = {"system:jesuanPoinvoice:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeJesuanPoinvoiceVo> list(IeJesuanPoinvoiceBo bo, PageQuery pageQuery) {
        return ieJesuanPoinvoiceService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出结算单开票信息列表
     */
    @SaCheckPermission("system:jesuanPoinvoice:export")
    @Log(title = "结算单开票信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeJesuanPoinvoiceBo bo, HttpServletResponse response) {
        List<IeJesuanPoinvoiceVo> list = ieJesuanPoinvoiceService.queryList(bo);
        ExcelUtil.exportExcel(list, "结算单开票信息", IeJesuanPoinvoiceVo.class, response);
    }

    /**
     * 获取结算单开票信息详细信息
     *
     * @param MID 主键
     */
    @SaCheckPermission(value = {"system:jesuanPoinvoice:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{MID}")
    public R<IeJesuanPoinvoiceVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long MID) {
        return R.ok(ieJesuanPoinvoiceService.queryById(MID));
    }

    /**
     * 新增结算单开票信息
     */
    @SaCheckPermission("system:jesuanPoinvoice:add")
    @Log(title = "结算单开票信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeJesuanPoinvoiceBo bo) {
        return toAjax(ieJesuanPoinvoiceService.insertByBo(bo));
    }

    /**
     * 修改结算单开票信息
     */
    @SaCheckPermission("system:jesuanPoinvoice:edit")
    @Log(title = "结算单开票信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeJesuanPoinvoiceBo bo) {
        return toAjax(ieJesuanPoinvoiceService.updateByBo(bo));
    }

    /**
     * 删除结算单开票信息
     *
     * @param MIDs 主键串
     */
    @SaCheckPermission("system:jesuanPoinvoice:remove")
    @Log(title = "结算单开票信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{MIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] MIDs) {
        return toAjax(ieJesuanPoinvoiceService.deleteWithValidByIds(List.of(MIDs), true));
    }
}
