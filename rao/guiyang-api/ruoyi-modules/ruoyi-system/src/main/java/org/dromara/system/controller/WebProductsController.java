package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.bo.WebCategoryBo;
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
import org.dromara.system.domain.vo.WebProductsVo;
import org.dromara.system.domain.bo.WebProductsBo;
import org.dromara.system.service.IWebProductsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 产品主
 * 前端访问路由地址为:/system/products
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/webproducts")
public class WebProductsController extends BaseController {

    private final IWebProductsService webProductsService;

    /**
     * 查询产品主列表
     */
    @SaCheckPermission("system:webproducts:list")
    @GetMapping("/list")
    public TableDataInfo<WebProductsVo> list(WebProductsBo bo, PageQuery pageQuery) {
        return webProductsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出产品主列表
     */
    @SaCheckPermission("system:webproducts:export")
    @Log(title = "产品主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WebProductsBo bo, HttpServletResponse response) {
        List<WebProductsVo> list = webProductsService.queryList(bo);
        ExcelUtil.exportExcel(list, "产品主", WebProductsVo.class, response);
    }

    /**
     * 获取产品主详细信息
     *
     * @param productsId 主键
     */
    @SaCheckPermission(value = {"system:webproducts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{productsId}")
    public R<WebProductsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long productsId) {
        return R.ok(webProductsService.queryById(productsId));
    }

    /**
     * 新增产品主
     */
    @SaCheckPermission("system:webproducts:add")
    @Log(title = "产品主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@RequestBody JSONObject param) {
        return toAjax(webProductsService.add(param));
    }

    /**
     * 修改产品主
     */
    @SaCheckPermission("system:webproducts:edit")
    @Log(title = "产品主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@RequestBody JSONObject param) {
        return toAjax(webProductsService.edit(param));
    }

    /**
     * 删除产品主
     *
     * @param productsIds 主键串
     */
    @SaCheckPermission("system:webproducts:remove")
    @Log(title = "产品主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{productsIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] productsIds) {
        return toAjax(webProductsService.deleteWithValidByIds(List.of(productsIds), true));
    }


    /**
     * 编辑状态
     */
    @SaCheckPermission("system:webproducts:edit")
    @Log(title = "产品分类", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody WebProductsBo bo) {
        return toAjax(webProductsService.updateStatus(bo.getProductsId(), bo.getStatus()));
    }
}
