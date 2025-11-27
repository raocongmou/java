package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.AcctExchangerateBo;
import org.dromara.system.domain.vo.AcctExchangerateVo;
import org.dromara.system.service.IAcctExchangerateService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * 汇率
 * 前端访问路由地址为:/system/ExchangeRate
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ExchangeRate")
public class AcctExchangerateController extends BaseController {

    private final IAcctExchangerateService acctExchangerateService;

    /**
     * 查询汇率列表
     */
    @SaCheckPermission(value = {"system:ExchangeRate:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<AcctExchangerateVo> list(AcctExchangerateBo bo, PageQuery pageQuery) {
        return acctExchangerateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出汇率列表
     */
    @SaCheckPermission("system:ExchangeRate:export")
    @Log(title = "汇率", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AcctExchangerateBo bo, HttpServletResponse response) {
        List<AcctExchangerateVo> list = acctExchangerateService.queryList(bo);
        ExcelUtil.exportExcel(list, "汇率", AcctExchangerateVo.class, response);
    }

    /**
     * 获取汇率详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:ExchangeRate:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<AcctExchangerateVo> getInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable Long pkid) {
        return R.ok(acctExchangerateService.queryById(pkid));
    }

    /**
     * 根据币种编号，获取最新的汇率
     * @param currencycode
     * @return
     */
    @SaCheckPermission(value = {"system:ExchangeRate:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getexclast/{currencycode}")
    public R<HashMap<String, Object>> getInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable String currencycode) {
        if (StringUtils.isBlank(currencycode)){
            R.fail("无效的code");
        }
        return R.ok(acctExchangerateService.queryBycode(currencycode));
    }




    /**
     * 新增汇率
     */
    @SaCheckPermission("system:ExchangeRate:add")
    @Log(title = "汇率", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AcctExchangerateBo bo) {
        return toAjax(acctExchangerateService.insertByBo(bo));
    }

    /**
     * 修改汇率
     */
    @SaCheckPermission("system:ExchangeRate:edit")
    @Log(title = "汇率", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AcctExchangerateBo bo) {
        return toAjax(acctExchangerateService.updateByBo(bo));
    }

    /**
     * 删除汇率
     *
     * @param currencycodes 主键串
     */
    @SaCheckPermission("system:ExchangeRate:remove")
    @Log(title = "汇率", businessType = BusinessType.DELETE)
    @DeleteMapping("/{currencycodes}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] currencycodes) {
        return toAjax(acctExchangerateService.deleteWithValidByIds(List.of(currencycodes), true));
    }

    /**
     * 同步汇率数据
     */
    @SaCheckPermission("system:CurrencyCode:list")
    @GetMapping("/rate/refeash")
    public R<Void> refeash() {
        return toAjax(acctExchangerateService.refeash());
    }
}
