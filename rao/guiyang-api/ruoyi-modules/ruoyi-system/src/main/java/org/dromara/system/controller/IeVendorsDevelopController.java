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
import org.dromara.system.domain.vo.IeVendorsDevelopVo;
import org.dromara.system.domain.bo.IeVendorsDevelopBo;
import org.dromara.system.service.IIeVendorsDevelopService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 启信宝对外投资
 * 前端访问路由地址为:/system/vendorsDevelop
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsDevelop")
public class IeVendorsDevelopController extends BaseController {

    private final IIeVendorsDevelopService ieVendorsDevelopService;

    /**
     * 查询启信宝对外投资列表
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsDevelopVo> list(IeVendorsDevelopBo bo, PageQuery pageQuery) {
        return ieVendorsDevelopService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出启信宝对外投资列表
//     */
//    @SaCheckPermission("system:vendorsGszm:export")
//    @Log(title = "启信宝对外投资", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsDevelopBo bo, HttpServletResponse response) {
//        List<IeVendorsDevelopVo> list = ieVendorsDevelopService.queryList(bo);
//        ExcelUtil.exportExcel(list, "启信宝对外投资", IeVendorsDevelopVo.class, response);
//    }

    /**
     * 获取启信宝对外投资详细信息
     *
     * @param infoid 主键
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{infoid}")
    public R<IeVendorsDevelopVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long infoid) {
        return R.ok(ieVendorsDevelopService.queryById(infoid));
    }

//    /**
//     * 新增启信宝对外投资
//     */
//    @SaCheckPermission("system:vendorsGszm:add")
//    @Log(title = "启信宝对外投资", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsDevelopBo bo) {
//        return toAjax(ieVendorsDevelopService.insertByBo(bo));
//    }
//
//    /**
//     * 修改启信宝对外投资
//     */
//    @SaCheckPermission("system:vendorsGszm:edit")
//    @Log(title = "启信宝对外投资", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsDevelopBo bo) {
//        return toAjax(ieVendorsDevelopService.updateByBo(bo));
//    }
//
//    /**
//     * 删除启信宝对外投资
//     *
//     * @param infoids 主键串
//     */
//    @SaCheckPermission("system:vendorsGszm:remove")
//    @Log(title = "启信宝对外投资", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{infoids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] infoids) {
//        return toAjax(ieVendorsDevelopService.deleteWithValidByIds(List.of(infoids), true));
//    }
}
