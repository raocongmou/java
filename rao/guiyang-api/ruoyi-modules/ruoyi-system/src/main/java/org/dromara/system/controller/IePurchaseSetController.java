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
import org.dromara.system.domain.vo.IePurchaseSetVo;
import org.dromara.system.domain.bo.IePurchaseSetBo;
import org.dromara.system.service.IIePurchaseSetService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内采购合同-预计收汇
 * 前端访问路由地址为:/system/purchaseSet
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/purchaseSet")
public class IePurchaseSetController extends BaseController {

    private final IIePurchaseSetService iePurchaseSetService;

    /**
     * 查询国内采购合同-预计收汇列表
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePurchaseSetVo> list(IePurchaseSetBo bo, PageQuery pageQuery) {
        return iePurchaseSetService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内采购合同-预计收汇列表
     */
    @SaCheckPermission("system:PurchaseOrderS:export")
    @Log(title = "国内采购合同-预计收汇", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePurchaseSetBo bo, HttpServletResponse response) {
        List<IePurchaseSetVo> list = iePurchaseSetService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内采购合同-预计收汇", IePurchaseSetVo.class, response);
    }

    /**
     * 获取国内采购合同-预计收汇详细信息
     *
     * @param MID 主键
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{MID}")
    public R<IePurchaseSetVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long MID) {
        return R.ok(iePurchaseSetService.queryById(MID));
    }

    /**
     * 新增国内采购合同-预计收汇
     */
    @SaCheckPermission("system:PurchaseOrderS:add")
    @Log(title = "国内采购合同-预计收汇", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IePurchaseSetBo bo) {
        return toAjax(iePurchaseSetService.insertByBo(bo));
    }

    /**
     * 修改国内采购合同-预计收汇
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同-预计收汇", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IePurchaseSetBo bo) {
        return toAjax(iePurchaseSetService.updateByBo(bo));
    }

    /**
     * 删除国内采购合同-预计收汇
     *
     * @param MIDs 主键串
     */
    @SaCheckPermission("system:PurchaseOrderS:remove")
    @Log(title = "国内采购合同-预计收汇", businessType = BusinessType.DELETE)
    @DeleteMapping("/{MIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] MIDs) {
        return toAjax(iePurchaseSetService.deleteWithValidByIds(List.of(MIDs), true));
    }
}
