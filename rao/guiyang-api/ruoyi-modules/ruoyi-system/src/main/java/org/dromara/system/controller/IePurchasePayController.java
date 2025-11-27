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
import org.dromara.system.domain.vo.IePurchasePayVo;
import org.dromara.system.domain.bo.IePurchasePayBo;
import org.dromara.system.service.IIePurchasePayService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内采购合同-预计付款
 * 前端访问路由地址为:/system/purchasePay
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/purchasePay")
public class IePurchasePayController extends BaseController {

    private final IIePurchasePayService iePurchasePayService;

    /**
     * 查询国内采购合同-预计付款列表
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePurchasePayVo> list(IePurchasePayBo bo, PageQuery pageQuery) {
        return iePurchasePayService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内采购合同-预计付款列表
     */
    @SaCheckPermission("system:PurchaseOrderS:export")
    @Log(title = "国内采购合同-预计付款", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePurchasePayBo bo, HttpServletResponse response) {
        List<IePurchasePayVo> list = iePurchasePayService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内采购合同-预计付款", IePurchasePayVo.class, response);
    }

    /**
     * 获取国内采购合同-预计付款详细信息
     *
     * @param MID 主键
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{MID}")
    public R<IePurchasePayVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long MID) {
        return R.ok(iePurchasePayService.queryById(MID));
    }

    /**
     * 新增国内采购合同-预计付款
     */
    @SaCheckPermission("system:PurchaseOrderS:add")
    @Log(title = "国内采购合同-预计付款", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IePurchasePayBo bo) {
        return toAjax(iePurchasePayService.insertByBo(bo));
    }

    /**
     * 修改国内采购合同-预计付款
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同-预计付款", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IePurchasePayBo bo) {
        return toAjax(iePurchasePayService.updateByBo(bo));
    }

    /**
     * 删除国内采购合同-预计付款
     *
     * @param MIDs 主键串
     */
    @SaCheckPermission("system:PurchaseOrderS:remove")
    @Log(title = "国内采购合同-预计付款", businessType = BusinessType.DELETE)
    @DeleteMapping("/{MIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] MIDs) {
        return toAjax(iePurchasePayService.deleteWithValidByIds(List.of(MIDs), true));
    }
}
