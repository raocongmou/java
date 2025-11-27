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
import org.dromara.system.domain.vo.IePoproductmVo;
import org.dromara.system.domain.bo.IePoproductmBo;
import org.dromara.system.service.IIePoproductmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内采购合同-商品清单
 * 前端访问路由地址为:/system/POProductM
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/POProductM")
public class IePoproductmController extends BaseController {

    private final IIePoproductmService iePoproductmService;

    /**
     * 查询国内采购合同-商品清单列表
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePoproductmVo> list(IePoproductmBo bo, PageQuery pageQuery) {
        return iePoproductmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内采购合同-商品清单列表
     */
    @SaCheckPermission("system:PurchaseOrderS:export")
    @Log(title = "国内采购合同-商品清单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePoproductmBo bo, HttpServletResponse response) {
        List<IePoproductmVo> list = iePoproductmService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内采购合同-商品清单", IePoproductmVo.class, response);
    }

    /**
     * 获取国内采购合同-商品清单详细信息
     *
     * @param POProductID 主键
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{POProductID}")
    public R<IePoproductmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long POProductID) {
        return R.ok(iePoproductmService.queryById(POProductID));
    }

    /**
     * 新增国内采购合同-商品清单
     */
    @SaCheckPermission("system:PurchaseOrderS:add")
    @Log(title = "国内采购合同-商品清单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IePoproductmBo bo) {
        return toAjax(iePoproductmService.insertByBo(bo));
    }

    /**
     * 修改国内采购合同-商品清单
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同-商品清单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IePoproductmBo bo) {
        return toAjax(iePoproductmService.updateByBo(bo));
    }

    /**
     * 删除国内采购合同-商品清单
     *
     * @param POProductIDs 主键串
     */
    @SaCheckPermission("system:PurchaseOrderS:remove")
    @Log(title = "国内采购合同-商品清单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{POProductIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] POProductIDs) {
        return toAjax(iePoproductmService.deleteWithValidByIds(List.of(POProductIDs), true));
    }
}
