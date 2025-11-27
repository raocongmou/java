package org.dromara.system.controller;

import java.io.UnsupportedEncodingException;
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
import org.dromara.system.domain.vo.IePolicyRegFormsVo;
import org.dromara.system.domain.bo.IePolicyRegFormsBo;
import org.dromara.system.service.IIePolicyRegFormsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 保单登记
 * 前端访问路由地址为:/system/policyRegForms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/policyRegForms")
public class IePolicyRegFormsController extends BaseController {

    private final IIePolicyRegFormsService iePolicyRegFormsService;

    /**
     * 查询保单登记列表
     */
    @SaCheckPermission(value = {"system:policyRegForms:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePolicyRegFormsVo> list(IePolicyRegFormsBo bo, PageQuery pageQuery) {
        return iePolicyRegFormsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出保单登记列表
     */
    @SaCheckPermission("system:policyRegForms:export")
    @Log(title = "保单登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePolicyRegFormsBo bo, HttpServletResponse response) {
        List<IePolicyRegFormsVo> list = iePolicyRegFormsService.queryList(bo);
        ExcelUtil.exportExcel(list, "保单登记", IePolicyRegFormsVo.class, response);
    }

    /**
     * 获取保单登记详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:policyRegForms:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IePolicyRegFormsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(iePolicyRegFormsService.queryById(pkid));
    }

    /**
     * 新增保单登记
     */
    @SaCheckPermission("system:policyRegForms:add")
    @Log(title = "保单登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody IePolicyRegFormsBo bo) throws UnsupportedEncodingException {
        return R.ok(iePolicyRegFormsService.insertByBo(bo));
    }

    /**
     * 修改保单登记
     */
    @SaCheckPermission("system:policyRegForms:edit")
    @Log(title = "保单登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Long> edit(@Validated(EditGroup.class) @RequestBody IePolicyRegFormsBo bo) {
        return R.ok(iePolicyRegFormsService.updateByBo(bo));
    }

    /**
     * 删除保单登记
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:policyRegForms:remove")
    @Log(title = "保单登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(iePolicyRegFormsService.deleteWithValidByIds(List.of(pkids), true));
    }
}
