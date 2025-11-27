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
import org.dromara.system.domain.vo.IeVendorsBaseVo;
import org.dromara.system.domain.bo.IeVendorsBaseBo;
import org.dromara.system.service.IIeVendorsBaseService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 启信宝经营信息
 * 前端访问路由地址为:/system/vendorsBase
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsBase")
public class IeVendorsBaseController extends BaseController {

    private final IIeVendorsBaseService ieVendorsBaseService;

    /**
     * 查询启信宝经营信息列表
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsBaseVo> list(IeVendorsBaseBo bo, PageQuery pageQuery) {
        return ieVendorsBaseService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出启信宝经营信息列表
//     */
//    @SaCheckPermission("system:vendorsGszm:export")
//    @Log(title = "启信宝经营信息", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsBaseBo bo, HttpServletResponse response) {
//        List<IeVendorsBaseVo> list = ieVendorsBaseService.queryList(bo);
//        ExcelUtil.exportExcel(list, "启信宝经营信息", IeVendorsBaseVo.class, response);
//    }

    /**
     * 获取启信宝经营信息详细信息
     *
     * @param infoid 主键
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{infoid}")
    public R<IeVendorsBaseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long infoid) {
        return R.ok(ieVendorsBaseService.queryById(infoid));
    }

//    /**
//     * 新增启信宝经营信息
//     */
//    @SaCheckPermission("system:vendorsGszm:add")
//    @Log(title = "启信宝经营信息", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsBaseBo bo) {
//        return toAjax(ieVendorsBaseService.insertByBo(bo));
//    }
//
//    /**
//     * 修改启信宝经营信息
//     */
//    @SaCheckPermission("system:vendorsGszm:edit")
//    @Log(title = "启信宝经营信息", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsBaseBo bo) {
//        return toAjax(ieVendorsBaseService.updateByBo(bo));
//    }
//
//    /**
//     * 删除启信宝经营信息
//     *
//     * @param infoids 主键串
//     */
//    @SaCheckPermission("system:vendorsGszm:remove")
//    @Log(title = "启信宝经营信息", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{infoids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] infoids) {
//        return toAjax(ieVendorsBaseService.deleteWithValidByIds(List.of(infoids), true));
//    }
}
