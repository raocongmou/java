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

import org.dromara.system.domain.bo.AcctCurrencyDictBo;
import org.dromara.system.domain.vo.AcctCurrencyDictVo;
import org.dromara.system.service.IAcctCurrencyDictService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 币种字典
 * 前端访问路由地址为:/system/currencyDict
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/currencyDict")
public class AcctCurrencyDictController extends BaseController {

    private final IAcctCurrencyDictService acctCurrencyDictService;

    /**
     * 查询币种字典列表
     */
    @SaCheckPermission("system:currencyDict:list")
    @GetMapping("/list")
    public TableDataInfo<AcctCurrencyDictVo> list(AcctCurrencyDictBo bo, PageQuery pageQuery) {
        return acctCurrencyDictService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出币种字典列表
     */
    @SaCheckPermission("system:currencyDict:export")
    @Log(title = "币种字典", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AcctCurrencyDictBo bo, HttpServletResponse response) {
        List<AcctCurrencyDictVo> list = acctCurrencyDictService.queryList(bo);
        ExcelUtil.exportExcel(list, "币种字典", AcctCurrencyDictVo.class, response);
    }

    /**
     * 获取币种字典详细信息
     *
     * @param currencyCode 主键
     */
    @SaCheckPermission(value = {"system:currencyDict:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{currencyCode}")
    public R<AcctCurrencyDictVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String currencyCode) {
        return R.ok(acctCurrencyDictService.queryById(currencyCode));
    }

    /**
     * 新增币种字典
     */
    @SaCheckPermission("system:currencyDict:add")
    @Log(title = "币种字典", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AcctCurrencyDictBo bo) {
        return toAjax(acctCurrencyDictService.insertByBo(bo));
    }

    /**
     * 修改币种字典
     */
    @SaCheckPermission("system:currencyDict:edit")
    @Log(title = "币种字典", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AcctCurrencyDictBo bo) {
        return toAjax(acctCurrencyDictService.updateByBo(bo));
    }

    /**
     * 删除币种字典
     *
     * @param currencyCodes 主键串
     */
    @SaCheckPermission("system:currencyDict:remove")
    @Log(title = "币种字典", businessType = BusinessType.DELETE)
    @DeleteMapping("/{currencyCodes}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] currencyCodes) {
        return toAjax(acctCurrencyDictService.deleteWithValidByIds(List.of(currencyCodes), true));
    }

    /**
     * 查询币种字典列表
     */
    //@SaCheckPermission("system:currencyDict:list")
    @GetMapping("/datas")
    public R<List<AcctCurrencyDictVo>> datas(AcctCurrencyDictBo bo, PageQuery pageQuery) {
        return R.ok(acctCurrencyDictService.listDatas(true));
    }
}
