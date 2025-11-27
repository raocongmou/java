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
import org.dromara.system.domain.vo.IeVendorsGszmVo;
import org.dromara.system.domain.bo.IeVendorsGszmBo;
import org.dromara.system.service.IIeVendorsGszmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 启信宝主
 * 前端访问路由地址为:/system/vendorsGszm
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsGszm")
public class IeVendorsGszmController extends BaseController {

    private final IIeVendorsGszmService ieVendorsGszmService;

    /**
     * 查询启信宝主列表
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsGszmVo> list(IeVendorsGszmBo bo, PageQuery pageQuery) {
        return ieVendorsGszmService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出启信宝主列表
//     */
//    @SaCheckPermission("system:vendorsGszm:export")
//    @Log(title = "启信宝主", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsGszmBo bo, HttpServletResponse response) {
//        List<IeVendorsGszmVo> list = ieVendorsGszmService.queryList(bo);
//        ExcelUtil.exportExcel(list, "启信宝主", IeVendorsGszmVo.class, response);
//    }

    /**
     * 获取启信宝主详细信息
     *
     * @param eid 主键
     */
    @SaCheckPermission(value = {"system:vendorsGszm:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{eid}")
    public R<IeVendorsGszmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String eid) {
        return R.ok(ieVendorsGszmService.queryById(eid));
    }

//    /**
//     * 新增启信宝主
//     */
//    @SaCheckPermission("system:vendorsGszm:add")
//    @Log(title = "启信宝主", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsGszmBo bo) {
//        return toAjax(ieVendorsGszmService.insertByBo(bo));
//    }
//
//    /**
//     * 修改启信宝主
//     */
//    @SaCheckPermission("system:vendorsGszm:edit")
//    @Log(title = "启信宝主", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsGszmBo bo) {
//        return toAjax(ieVendorsGszmService.updateByBo(bo));
//    }
//
//    /**
//     * 删除启信宝主
//     *
//     * @param eids 主键串
//     */
//    @SaCheckPermission("system:vendorsGszm:remove")
//    @Log(title = "启信宝主", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{eids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable String[] eids) {
//        return toAjax(ieVendorsGszmService.deleteWithValidByIds(List.of(eids), true));
//    }
}
