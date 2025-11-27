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
import org.dromara.system.domain.vo.WebCategoryVo;
import org.dromara.system.domain.bo.WebCategoryBo;
import org.dromara.system.service.IWebCategoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 产品分类
 * 前端访问路由地址为:/system/category
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/webcategory")
public class WebCategoryController extends BaseController {

    private final IWebCategoryService webCategoryService;

    /**
     * 查询产品分类列表
     */
    @SaCheckPermission(value = {"system:webproducts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<WebCategoryVo> list(WebCategoryBo bo, PageQuery pageQuery) {
        return webCategoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出产品分类列表
     */
    @SaCheckPermission("system:webproducts:export")
    @Log(title = "产品分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WebCategoryBo bo, HttpServletResponse response) {
        List<WebCategoryVo> list = webCategoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "产品分类", WebCategoryVo.class, response);
    }

    /**
     * 获取产品分类详细信息
     *
     * @param categoryId 主键
     */
    @SaCheckPermission(value = {"system:webproducts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{categoryId}")
    public R<WebCategoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long categoryId) {
        return R.ok(webCategoryService.queryById(categoryId));
    }

    /**
     * 新增产品分类
     */
    @SaCheckPermission("system:webproducts:add")
    @Log(title = "产品分类", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody WebCategoryBo bo) {
        return toAjax(webCategoryService.insertByBo(bo));
    }

    /**
     * 修改产品分类
     */
    @SaCheckPermission("system:webproducts:edit")
    @Log(title = "产品分类", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody WebCategoryBo bo) {
        return toAjax(webCategoryService.updateByBo(bo));
    }


    /**
     * 编辑状态
     */

    @SaCheckPermission("system:webproducts:edit")
    @Log(title = "产品分类", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody WebCategoryBo bo) {
        return toAjax(webCategoryService.updateStatus(bo.getCategoryId(), bo.getStatus()));
    }

    /**
     * 删除产品分类
     *
     * @param categoryIds 主键串
     */
    @SaCheckPermission("system:webproducts:remove")
    @Log(title = "产品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] categoryIds) {
        return toAjax(webCategoryService.deleteWithValidByIds(List.of(categoryIds), true));
    }
}
