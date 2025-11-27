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
import org.dromara.system.domain.vo.IeVendorsManagerVo;
import org.dromara.system.domain.bo.IeVendorsManagerBo;
import org.dromara.system.service.IIeVendorsManagerService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 启信宝主要人员
 * 前端访问路由地址为:/system/vendorsManager
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsManager")
public class IeVendorsManagerController extends BaseController {

    private final IIeVendorsManagerService ieVendorsManagerService;

    /**
     * 查询启信宝主要人员列表
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsManagerVo> list(IeVendorsManagerBo bo, PageQuery pageQuery) {
        return ieVendorsManagerService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出启信宝主要人员列表
//     */
//    @SaCheckPermission("system:vendorsGszm:export")
//    @Log(title = "启信宝主要人员", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsManagerBo bo, HttpServletResponse response) {
//        List<IeVendorsManagerVo> list = ieVendorsManagerService.queryList(bo);
//        ExcelUtil.exportExcel(list, "启信宝主要人员", IeVendorsManagerVo.class, response);
//    }

    /**
     * 获取启信宝主要人员详细信息
     *
     * @param infoid 主键
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{infoid}")
    public R<IeVendorsManagerVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long infoid) {
        return R.ok(ieVendorsManagerService.queryById(infoid));
    }

//    /**
//     * 新增启信宝主要人员
//     */
//    @SaCheckPermission("system:vendorsGszm:add")
//    @Log(title = "启信宝主要人员", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsManagerBo bo) {
//        return toAjax(ieVendorsManagerService.insertByBo(bo));
//    }
//
//    /**
//     * 修改启信宝主要人员
//     */
//    @SaCheckPermission("system:vendorsGszm:edit")
//    @Log(title = "启信宝主要人员", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsManagerBo bo) {
//        return toAjax(ieVendorsManagerService.updateByBo(bo));
//    }
//
//    /**
//     * 删除启信宝主要人员
//     *
//     * @param infoids 主键串
//     */
//    @SaCheckPermission("system:vendorsGszm:remove")
//    @Log(title = "启信宝主要人员", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{infoids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] infoids) {
//        return toAjax(ieVendorsManagerService.deleteWithValidByIds(List.of(infoids), true));
//    }
}
