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

import org.dromara.system.domain.bo.AcctCurrencyDictUserSortBatchBo;
import org.dromara.system.domain.bo.AcctCurrencyDictUserSortBo;
import org.dromara.system.domain.vo.AcctCurrencyDictUserSortVo;
import org.dromara.system.service.IAcctCurrencyDictUserSortService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户货币字典设置
 * 前端访问路由地址为:/system/currencyDictUserSort
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/currencyDictUserSort")
public class AcctCurrencyDictUserSortController extends BaseController {

    private final IAcctCurrencyDictUserSortService acctCurrencyDictUserSortService;

    /**
     * 查询用户货币字典设置列表
     */
    @SaCheckPermission("system:currencyDictUserSort:list")
    @GetMapping("/list")
    public TableDataInfo<AcctCurrencyDictUserSortVo> list(AcctCurrencyDictUserSortBo bo, PageQuery pageQuery) {
        return acctCurrencyDictUserSortService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户货币字典设置列表
     */
    @SaCheckPermission("system:currencyDictUserSort:export")
    @Log(title = "用户货币字典设置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AcctCurrencyDictUserSortBo bo, HttpServletResponse response) {
        List<AcctCurrencyDictUserSortVo> list = acctCurrencyDictUserSortService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户货币字典设置", AcctCurrencyDictUserSortVo.class, response);
    }

    /**
     * 获取用户货币字典设置详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:currencyDictUserSort:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<AcctCurrencyDictUserSortVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(acctCurrencyDictUserSortService.queryById(id));
    }

    /**
     * 新增用户货币字典设置
     */
    @SaCheckPermission("system:currencyDictUserSort:add")
    @Log(title = "用户货币字典设置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AcctCurrencyDictUserSortBo bo) {
        return toAjax(acctCurrencyDictUserSortService.insertByBo(bo));
    }

    /**
     * 修改用户货币字典设置
     */
    @SaCheckPermission("system:currencyDictUserSort:edit")
    @Log(title = "用户货币字典设置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AcctCurrencyDictUserSortBo bo) {
        return toAjax(acctCurrencyDictUserSortService.updateByBo(bo));
    }

    /**
     * 删除用户货币字典设置
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:currencyDictUserSort:remove")
    @Log(title = "用户货币字典设置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(acctCurrencyDictUserSortService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 批量新增用户货币字典设置
     */
    //@SaCheckPermission("system:currencyDictUserSort:batchAdd")
    @Log(title = "用户货币字典设置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/batch")
    public R<Void> batchAdd(@Validated(AddGroup.class) @RequestBody AcctCurrencyDictUserSortBatchBo bos) {

        // 返回操作结果
        return toAjax(acctCurrencyDictUserSortService.batchInsertByBos(bos));
    }
}
