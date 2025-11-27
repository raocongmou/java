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
import org.dromara.system.domain.vo.IeVendorsTaxVo;
import org.dromara.system.domain.bo.IeVendorsTaxBo;
import org.dromara.system.service.IIeVendorsTaxService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 启信宝税务信息
 * 前端访问路由地址为:/system/vendorsTax
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsTax")
public class IeVendorsTaxController extends BaseController {

    private final IIeVendorsTaxService ieVendorsTaxService;

    /**
     * 查询启信宝税务信息列表
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsTaxVo> list(IeVendorsTaxBo bo, PageQuery pageQuery) {
        return ieVendorsTaxService.queryPageList(bo, pageQuery);
    }
//
//    /**
//     * 导出启信宝税务信息列表
//     */
//    @SaCheckPermission("system:vendorsGszm:export")
//    @Log(title = "启信宝税务信息", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsTaxBo bo, HttpServletResponse response) {
//        List<IeVendorsTaxVo> list = ieVendorsTaxService.queryList(bo);
//        ExcelUtil.exportExcel(list, "启信宝税务信息", IeVendorsTaxVo.class, response);
//    }

    /**
     * 获取启信宝税务信息详细信息
     *
     * @param infoid 主键
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{infoid}")
    public R<IeVendorsTaxVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long infoid) {
        return R.ok(ieVendorsTaxService.queryById(infoid));
    }

//    /**
//     * 新增启信宝税务信息
//     */
//    @SaCheckPermission("system:vendorsGszm:add")
//    @Log(title = "启信宝税务信息", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsTaxBo bo) {
//        return toAjax(ieVendorsTaxService.insertByBo(bo));
//    }
//
//    /**
//     * 修改启信宝税务信息
//     */
//    @SaCheckPermission("system:vendorsGszm:edit")
//    @Log(title = "启信宝税务信息", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsTaxBo bo) {
//        return toAjax(ieVendorsTaxService.updateByBo(bo));
//    }
//
//    /**
//     * 删除启信宝税务信息
//     *
//     * @param infoids 主键串
//     */
//    @SaCheckPermission("system:vendorsGszm:remove")
//    @Log(title = "启信宝税务信息", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{infoids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] infoids) {
//        return toAjax(ieVendorsTaxService.deleteWithValidByIds(List.of(infoids), true));
//    }
}
