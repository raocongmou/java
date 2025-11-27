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
import org.dromara.system.domain.bo.AcctCurrencycodeBo;
import org.dromara.system.domain.vo.AcctCurrencycodeVo;
import org.dromara.system.service.IAcctCurrencycodeService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 币种
 * 前端访问路由地址为:/system/CurrencyCode
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/CurrencyCode")
public class AcctCurrencycodeController extends BaseController {

    private final IAcctCurrencycodeService acctCurrencycodeService;

    /**
     * 查询币种列表
     */
    @SaCheckPermission(value = {"system:CurrencyCode:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<AcctCurrencycodeVo> list(AcctCurrencycodeBo bo, PageQuery pageQuery) {
        return acctCurrencycodeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出币种列表
     */
    @SaCheckPermission("system:CurrencyCode:export")
    @Log(title = "币种", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AcctCurrencycodeBo bo, HttpServletResponse response) {
        List<AcctCurrencycodeVo> list = acctCurrencycodeService.queryList(bo);
        ExcelUtil.exportExcel(list, "币种", AcctCurrencycodeVo.class, response);
    }

    /**
     * 获取币种详细信息
     *
     * @param currencycode 主键
     */
    @SaCheckPermission(value = {"system:CurrencyCode:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{currencycode}")
    public R<AcctCurrencycodeVo> getInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable String currencycode) {
        return R.ok(acctCurrencycodeService.queryById(currencycode));
    }

    /**
     * 新增币种
     */
    @SaCheckPermission("system:CurrencyCode:add")
    @Log(title = "币种", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AcctCurrencycodeBo bo) {
        return toAjax(acctCurrencycodeService.insertByBo(bo));
    }

    /**
     * 修改币种
     */
    @SaCheckPermission("system:CurrencyCode:edit")
    @Log(title = "币种", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AcctCurrencycodeBo bo) {
        return toAjax(acctCurrencycodeService.updateByBo(bo));
    }

    /**
     * 删除币种
     *
     * @param currencycodes 主键串
     */
    @SaCheckPermission("system:CurrencyCode:remove")
    @Log(title = "币种", businessType = BusinessType.DELETE)
    @DeleteMapping("/{currencycodes}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] currencycodes) {
        return toAjax(acctCurrencycodeService.deleteWithValidByIds(List.of(currencycodes), true));
    }
}
