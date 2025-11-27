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
import org.dromara.system.domain.vo.IePoinvoicem1Vo;
import org.dromara.system.domain.bo.IePoinvoicem1Bo;
import org.dromara.system.service.IIePoinvoicem1Service;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 采购发票商品表
 * 前端访问路由地址为:/system/PoinvoiceM1
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/PoinvoiceM1")
public class IePoinvoicem1Controller extends BaseController {

    private final IIePoinvoicem1Service iePoinvoicem1Service;

    /**
     * 查询采购发票商品表列表
     */
    @SaCheckPermission(value = {"system:PoinvoiceS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePoinvoicem1Vo> list(IePoinvoicem1Bo bo, PageQuery pageQuery) {
        return iePoinvoicem1Service.queryPageList(bo, pageQuery);
    }

    /**
     * 导出采购发票商品表列表
     */
    @SaCheckPermission("system:PoinvoiceS:export")
    @Log(title = "采购发票商品表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePoinvoicem1Bo bo, HttpServletResponse response) {
        List<IePoinvoicem1Vo> list = iePoinvoicem1Service.queryList(bo);
        ExcelUtil.exportExcel(list, "采购发票商品表", IePoinvoicem1Vo.class, response);
    }

    /**
     * 获取采购发票商品表详细信息
     *
     * @param POMId 主键
     */
    @SaCheckPermission(value = {"system:PoinvoiceS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{POMId}")
    public R<IePoinvoicem1Vo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long POMId) {
        return R.ok(iePoinvoicem1Service.queryById(POMId));
    }

    /**
     * 新增采购发票商品表
     */
    @SaCheckPermission("system:PoinvoiceS:add")
    @Log(title = "采购发票商品表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IePoinvoicem1Bo bo) {
        return toAjax(iePoinvoicem1Service.insertByBo(bo));
    }

    /**
     * 修改采购发票商品表
     */
    @SaCheckPermission("system:PoinvoiceS:edit")
    @Log(title = "采购发票商品表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IePoinvoicem1Bo bo) {
        return toAjax(iePoinvoicem1Service.updateByBo(bo));
    }

    /**
     * 删除采购发票商品表
     *
     * @param POMIds 主键串
     */
    @SaCheckPermission("system:PoinvoiceS:remove")
    @Log(title = "采购发票商品表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{POMIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] POMIds) {
        return toAjax(iePoinvoicem1Service.deleteWithValidByIds(List.of(POMIds), true));
    }
}
