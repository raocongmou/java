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
import org.dromara.system.domain.vo.IeExpressRegFormsVo;
import org.dromara.system.domain.bo.IeExpressRegFormsBo;
import org.dromara.system.service.IIeExpressRegFormsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国际快递登记
 * 前端访问路由地址为:/system/expressRegForms
 *
 * @author Xsx
 * @date 2025-02-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/expressRegForms")
public class IeExpressRegFormsController extends BaseController {

    private final IIeExpressRegFormsService ieExpressRegFormsService;

    /**
     * 查询国际快递登记列表
     */
    @SaCheckPermission(value = {"system:expressRegForms:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeExpressRegFormsVo> list(IeExpressRegFormsBo bo, PageQuery pageQuery) {
        return ieExpressRegFormsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国际快递登记列表
     */
    @SaCheckPermission("system:expressRegForms:export")
    @Log(title = "国际快递登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeExpressRegFormsBo bo, HttpServletResponse response) {
        List<IeExpressRegFormsVo> list = ieExpressRegFormsService.queryList(bo);
        ExcelUtil.exportExcel(list, "国际快递登记", IeExpressRegFormsVo.class, response);
    }

    /**
     * 获取国际快递登记详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:expressRegForms:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeExpressRegFormsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieExpressRegFormsService.queryById(pkid));
    }

    /**
     * 新增国际快递登记
     */
    @SaCheckPermission("system:expressRegForms:add")
    @Log(title = "国际快递登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody IeExpressRegFormsBo bo) throws UnsupportedEncodingException {
        return R.ok(ieExpressRegFormsService.insertByBo(bo));
    }

    /**
     * 修改国际快递登记
     */
    @SaCheckPermission("system:expressRegForms:edit")
    @Log(title = "国际快递登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Long> edit(@Validated(EditGroup.class) @RequestBody IeExpressRegFormsBo bo) {
        return R.ok(ieExpressRegFormsService.updateByBo(bo));
    }

    /**
     * 删除国际快递登记
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:expressRegForms:remove")
    @Log(title = "国际快递登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieExpressRegFormsService.deleteWithValidByIds(List.of(pkids), true));
    }
}
