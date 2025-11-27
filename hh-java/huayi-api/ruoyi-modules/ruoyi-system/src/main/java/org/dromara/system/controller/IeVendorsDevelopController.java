package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IeVendorsDevelopBo;
import org.dromara.system.domain.vo.IeVendorsDevelopVo;
import org.dromara.system.service.IIeVendorsDevelopService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @SaCheckPermission("system:vendorsGszm:query")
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
    @SaCheckPermission("system:vendorsGszm:query")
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
