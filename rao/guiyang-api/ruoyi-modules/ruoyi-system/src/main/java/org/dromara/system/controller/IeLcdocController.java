package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IHandiaoService;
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
import org.dromara.system.domain.vo.IeLcdocVo;
import org.dromara.system.domain.bo.IeLcdocBo;
import org.dromara.system.service.IIeLcdocService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 出口信用证
 * 前端访问路由地址为:/system/LCDoc
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/LCDoc")
public class IeLcdocController extends BaseController {

    private final IIeLcdocService ieLcdocService;
    private final IHandiaoService handiaoService;

    /**
     * 查询出口信用证列表
     */
    @SaCheckPermission("system:LCDoc:list")
    @GetMapping("/list")
    public TableDataInfo<IeLcdocVo> list(IeLcdocBo bo, PageQuery pageQuery) {
        return ieLcdocService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出出口信用证列表
     */
    @SaCheckPermission("system:LCDoc:export")
    @Log(title = "出口信用证", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeLcdocBo bo, HttpServletResponse response) {
        List<IeLcdocVo> list = ieLcdocService.queryList(bo);
        ExcelUtil.exportExcel(list, "出口信用证", IeLcdocVo.class, response);
    }

    /**
     * 获取出口信用证详细信息
     *
     * @param CreditNo 主键
     */
    @SaCheckPermission(value = {"system:LCDoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{CreditNo}")
    public R<IeLcdocVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String CreditNo) {
        return R.ok(ieLcdocService.queryById(CreditNo));
    }

    /**
     * 选择发票号
     */
    @SaCheckPermission(value = {"system:LCDoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        return handiaoService.getInvoList(bo, pageQuery);
    }

    /**
     * 新增出口信用证
     */
    @SaCheckPermission("system:LCDoc:add")
    @Log(title = "出口信用证", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IeLcdocBo> add(@Validated(AddGroup.class) @RequestBody IeLcdocBo bo) {
        ieLcdocService.insertByBo(bo);
        return R.ok(bo);
    }

    /**
     * 修改出口信用证
     */
    @SaCheckPermission("system:LCDoc:edit")
    @Log(title = "出口信用证", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IeLcdocBo> edit(@Validated(EditGroup.class) @RequestBody IeLcdocBo bo) {
        ieLcdocService.updateByBo(bo);
        return R.ok(bo);
    }

    /**
     * 删除出口信用证
     *
     * @param CreditNos 主键串
     */
    @SaCheckPermission("system:LCDoc:remove")
    @Log(title = "出口信用证", businessType = BusinessType.DELETE)
    @DeleteMapping("/{CreditNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] CreditNos) {
        return toAjax(ieLcdocService.deleteWithValidByIds(List.of(CreditNos), true));
    }
}
