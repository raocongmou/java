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
import org.dromara.system.domain.vo.SysCompanyVo;
import org.dromara.system.domain.bo.SysCompanyBo;
import org.dromara.system.service.ISysCompanyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公司
 * 前端访问路由地址为:/system/company
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/company")
public class SysCompanyController extends BaseController {

    private final ISysCompanyService sysCompanyService;

    /**
     * 查询公司列表
     */
    @SaCheckPermission(value = {"system:company:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysCompanyVo> list(SysCompanyBo bo, PageQuery pageQuery) {
        return sysCompanyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公司列表
     */
    @SaCheckPermission("system:company:export")
    @Log(title = "公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysCompanyBo bo, HttpServletResponse response) {
        List<SysCompanyVo> list = sysCompanyService.queryList(bo);
        ExcelUtil.exportExcel(list, "公司", SysCompanyVo.class, response);
    }

    /**
     * 获取公司详细信息
     *
     * @param companyId 主键
     */
    @SaCheckPermission(value = {"system:company:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{companyId}")
    public R<SysCompanyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long companyId) {
        return R.ok(sysCompanyService.queryById(companyId));
    }

    /**
     * 新增公司
     */
    @SaCheckPermission("system:company:add")
    @Log(title = "公司", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysCompanyBo bo) {
        return toAjax(sysCompanyService.insertByBo(bo));
    }

    /**
     * 修改公司
     */
    @SaCheckPermission("system:company:edit")
    @Log(title = "公司", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysCompanyBo bo) {
        return toAjax(sysCompanyService.updateByBo(bo));
    }

    /**
     * 删除公司
     *
     * @param companyIds 主键串
     */
    @SaCheckPermission("system:company:remove")
    @Log(title = "公司", businessType = BusinessType.DELETE)
    @DeleteMapping("/{companyIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] companyIds) {
        return toAjax(sysCompanyService.deleteWithValidByIds(List.of(companyIds), true));
    }
}
