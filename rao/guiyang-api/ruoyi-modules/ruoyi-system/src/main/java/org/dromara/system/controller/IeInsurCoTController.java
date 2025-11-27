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
import org.dromara.system.domain.vo.IeInsurCoTVo;
import org.dromara.system.domain.bo.IeInsurCoTBo;
import org.dromara.system.service.IIeInsurCoTService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 保险公司
 * 前端访问路由地址为:/system/InsurCoT
 *
 * @author skype
 * @date 2025-02-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/InsurCoT")
public class IeInsurCoTController extends BaseController {

    private final IIeInsurCoTService ieInsurCoTService;

    /**
     * 查询保险公司列表
     */
    @SaCheckPermission(value = {"system:InsurCoT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInsurCoTVo> list(IeInsurCoTBo bo, PageQuery pageQuery) {
        return ieInsurCoTService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出保险公司列表
     */
    @SaCheckPermission("system:InsurCoT:export")
    @Log(title = "保险公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInsurCoTBo bo, HttpServletResponse response) {
        List<IeInsurCoTVo> list = ieInsurCoTService.queryList(bo);
        ExcelUtil.exportExcel(list, "保险公司", IeInsurCoTVo.class, response);
    }

    /**
     * 获取保险公司详细信息
     *
     * @param InsurCoNo 主键
     */
    @SaCheckPermission(value = {"system:InsurCoT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{InsurCoNo}")
    public R<IeInsurCoTVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String InsurCoNo) {
        return R.ok(ieInsurCoTService.queryById(InsurCoNo));
    }

    /**
     * 新增保险公司
     */
    @SaCheckPermission("system:InsurCoT:add")
    @Log(title = "保险公司", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<String> add(@Validated(AddGroup.class) @RequestBody IeInsurCoTBo bo) {
        return R.ok("新增成功",ieInsurCoTService.insertByBo(bo));
    }

    /**
     * 修改保险公司
     */
    @SaCheckPermission("system:InsurCoT:edit")
    @Log(title = "保险公司", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<String> edit(@Validated(EditGroup.class) @RequestBody IeInsurCoTBo bo) {
        return R.ok("修改成功",ieInsurCoTService.updateByBo(bo));
    }

    /**
     * 删除保险公司
     *
     * @param InsurCoNos 主键串
     */
    @SaCheckPermission("system:InsurCoT:remove")
    @Log(title = "保险公司", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InsurCoNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] InsurCoNos) {
        return toAjax(ieInsurCoTService.deleteWithValidByIds(List.of(InsurCoNos), true));
    }
}
