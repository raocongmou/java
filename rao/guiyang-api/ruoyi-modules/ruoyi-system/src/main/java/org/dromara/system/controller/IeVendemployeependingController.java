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
import org.dromara.system.domain.vo.IeVendemployeependingVo;
import org.dromara.system.domain.bo.IeVendemployeependingBo;
import org.dromara.system.service.IIeVendemployeependingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品准入合作方信息
 * 前端访问路由地址为:/system/vendemployeepending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendemployeepending")
public class IeVendemployeependingController extends BaseController {

    private final IIeVendemployeependingService ieVendemployeependingService;

    /**
     * 查询商品准入合作方信息列表
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendemployeependingVo> list(IeVendemployeependingBo bo, PageQuery pageQuery) {
        return ieVendemployeependingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品准入合作方信息列表
     */
    @SaCheckPermission("system:vendorspending:export")
    @Log(title = "商品准入合作方信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendemployeependingBo bo, HttpServletResponse response) {
        List<IeVendemployeependingVo> list = ieVendemployeependingService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品准入合作方信息", IeVendemployeependingVo.class, response);
    }

    /**
     * 获取商品准入合作方信息详细信息
     *
     * @param vendorno 主键
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{vendorno}")
    public R<IeVendemployeependingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String vendorno) {
        return R.ok(ieVendemployeependingService.queryById(vendorno));
    }

    /**
     * 新增商品准入合作方信息
     */
    @SaCheckPermission("system:vendorspending:add")
    @Log(title = "商品准入合作方信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendemployeependingBo bo) {
        return toAjax(ieVendemployeependingService.insertByBo(bo));
    }

    /**
     * 修改商品准入合作方信息
     */
    @SaCheckPermission("system:vendorspending:edit")
    @Log(title = "商品准入合作方信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendemployeependingBo bo) {
        return toAjax(ieVendemployeependingService.updateByBo(bo));
    }

    /**
     * 删除商品准入合作方信息
     *
     * @param vendornos 主键串
     */
    @SaCheckPermission("system:vendorspending:remove")
    @Log(title = "商品准入合作方信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{vendornos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] vendornos) {
        return toAjax(ieVendemployeependingService.deleteWithValidByIds(List.of(vendornos), true));
    }
}
