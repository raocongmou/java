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
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.domain.bo.WebCompanyBo;
import org.dromara.system.service.IWebCompanyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 企业信息
 * 前端访问路由地址为:/system/company
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/webcompany")
public class WebCompanyController extends BaseController {

    private final IWebCompanyService webCompanyService;

    /**
     * 查询企业信息列表
     */
    @SaCheckPermission("system:webproducts:list")
    @GetMapping("/list")
    public TableDataInfo<WebCompanyVo> list(WebCompanyBo bo, PageQuery pageQuery) {
        return webCompanyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业信息列表
     */
    @SaCheckPermission("system:webproducts:export")
    @Log(title = "企业信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WebCompanyBo bo, HttpServletResponse response) {
        List<WebCompanyVo> list = webCompanyService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业信息", WebCompanyVo.class, response);
    }

    /**
     * 获取企业信息详细信息
     *
     * @param companyId 主键
     */
    @SaCheckPermission(value = {"system:webproducts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{companyId}")
    public R<WebCompanyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long companyId) {
        return R.ok(webCompanyService.queryById(companyId));
    }

    /**
     * 新增企业信息
     */
    @SaCheckPermission("system:webproducts:add")
    @Log(title = "企业信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@RequestBody JSONObject param) {
        return toAjax(webCompanyService.add(param));
    }

    /**
     * 修改企业信息
     */
    @SaCheckPermission("system:webproducts:edit")
    @Log(title = "企业信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@RequestBody JSONObject param) {
        return toAjax(webCompanyService.edit(param));
    }

    /**
     * 删除企业信息
     *
     * @param companyIds 主键串
     */
    @SaCheckPermission("system:webproducts:remove")
    @Log(title = "企业信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{companyIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] companyIds) {
        return toAjax(webCompanyService.deleteWithValidByIds(List.of(companyIds), true));
    }

    /**
     * 编辑状态
     */

    @SaCheckPermission("system:webproducts:edit")
    @Log(title = "产品分类", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody WebCompanyBo bo) {
        return toAjax(webCompanyService.updateStatus(bo.getCompanyId(), bo.getStatus()));
    }
}
