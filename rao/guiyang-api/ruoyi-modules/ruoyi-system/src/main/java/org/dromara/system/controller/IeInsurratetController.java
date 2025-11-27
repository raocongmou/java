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
import org.dromara.system.domain.vo.IeInsurratetVo;
import org.dromara.system.domain.bo.IeInsurratetBo;
import org.dromara.system.service.IIeInsurratetService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 保险公司保险费率
 * 前端访问路由地址为:/system/InsurRateT
 *
 * @author skype
 * @date 2025-03-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/InsurRateT")
public class IeInsurratetController extends BaseController {

    private final IIeInsurratetService ieInsurratetService;

    /**
     * 查询保险公司保险费率列表
     */
    @SaCheckPermission(value = {"system:InsurRateT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInsurratetVo> list(IeInsurratetBo bo, PageQuery pageQuery) {
        return ieInsurratetService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出保险公司保险费率列表
     */
    @SaCheckPermission("system:InsurRateT:export")
    @Log(title = "保险公司保险费率", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInsurratetBo bo, HttpServletResponse response) {
        List<IeInsurratetVo> list = ieInsurratetService.queryList(bo);
        ExcelUtil.exportExcel(list, "保险公司保险费率", IeInsurratetVo.class, response);
    }

    /**
     * 获取保险公司保险费率详细信息
     *
     * @param InsurRateID 主键
     */
    @SaCheckPermission(value = {"system:InsurRateT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{InsurRateID}")
    public R<IeInsurratetVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long InsurRateID) {
        return R.ok(ieInsurratetService.queryById(InsurRateID));
    }

    /**
     * 新增保险公司保险费率
     */
    @SaCheckPermission("system:InsurRateT:add")
    @Log(title = "保险公司保险费率", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInsurratetBo bo) {
        return toAjax(ieInsurratetService.insertByBo(bo));
    }

    /**
     * 修改保险公司保险费率
     */
    @SaCheckPermission("system:InsurRateT:edit")
    @Log(title = "保险公司保险费率", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInsurratetBo bo) {
        return toAjax(ieInsurratetService.updateByBo(bo));
    }

    /**
     * 删除保险公司保险费率
     *
     * @param InsurRateIDs 主键串
     */
    @SaCheckPermission("system:InsurRateT:remove")
    @Log(title = "保险公司保险费率", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InsurRateIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] InsurRateIDs) {
        return toAjax(ieInsurratetService.deleteWithValidByIds(List.of(InsurRateIDs), true));
    }
}
