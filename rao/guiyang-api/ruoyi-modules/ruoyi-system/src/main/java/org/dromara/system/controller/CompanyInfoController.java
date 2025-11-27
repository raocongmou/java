package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.CompanyInfoBo;
import org.dromara.system.domain.vo.CompanyInfoVo;
import org.dromara.system.service.ICompanyInfoService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 【公司联系信息】
 * 前端访问路由地址为:/system/info
 *
 * @author LionLi
 * @date 2025-08-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/company/info")
public class CompanyInfoController extends BaseController {

    private final ICompanyInfoService companyInfoService;

    /**
     * 查询【公司联系信息】列表
     */
    @SaCheckPermission(value = {"system:cmpytinfot:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<CompanyInfoVo> list(CompanyInfoBo bo, PageQuery pageQuery) {
        return companyInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【公司联系信息】列表
     */
    @SaCheckPermission("system:cmpytinfot:export")
    @Log(title = "【公司联系信息】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CompanyInfoBo bo, HttpServletResponse response) {
        List<CompanyInfoVo> list = companyInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "【公司联系信息】", CompanyInfoVo.class, response);
    }

    /**
     * 获取【公司联系信息】详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:cmpytinfot:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<CompanyInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(companyInfoService.queryById(id));
    }

    /**
     * 新增【公司联系信息】
     */
    @SaCheckPermission("system:cmpytinfot:add")
    @Log(title = "【公司联系信息】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CompanyInfoBo bo) {
        return toAjax(companyInfoService.insertByBo(bo));
    }

    /**
     * 修改【公司联系信息】
     */
    @SaCheckPermission("system:cmpytinfot:edit")
    @Log(title = "【公司联系信息】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyInfoBo bo) {
        return toAjax(companyInfoService.updateByBo(bo));
    }

    /**
     * 删除【公司联系信息】
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:cmpytinfot:remove")
    @Log(title = "【公司联系信息】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        companyInfoService.deleteWithValidByIds(List.of(ids), true);
        return R.ok();
    }
}
