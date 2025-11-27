package org.dromara.system.controller;

import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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
import org.dromara.system.domain.vo.InvAmountRateVo;
import org.dromara.system.domain.bo.InvAmountRateBo;
import org.dromara.system.service.IInvAmountRateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 货物资金比
 * 前端访问路由地址为:/system/invAmountRate
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/invAmountRate")
public class InvAmountRateController extends BaseController {

    private final IInvAmountRateService invAmountRateService;

    /**
     * 查询货物资金比列表 - 业务部tab
     */
    @SaCheckPermission(value = {"system:InvAmountRate:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<JSONObject> list(@RequestParam Map<String, Object> bomap, PageQuery pageQuery) {
        JSONObject bo = JSONUtil.parseObj(bomap);
        return invAmountRateService.queryYewu(bo, pageQuery);
    }

    /**
     * 查询货物资金比列表 - 客户tab

     */
    @SaCheckPermission(value = {"system:InvAmountRate:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/kehuinfolist")
    public TableDataInfo<JSONObject> kehuinfolist(@RequestParam Map<String, Object> bomap, PageQuery pageQuery) {
        JSONObject bo = JSONUtil.parseObj(bomap);
        return invAmountRateService.queryKehu(bo, pageQuery);
    }

    /**
     * 导出货物资金比列表
     */
    @SaCheckPermission("system:InvAmountRate:export")
    @Log(title = "货物资金比", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(InvAmountRateBo bo, HttpServletResponse response) {
        List<InvAmountRateVo> list = invAmountRateService.queryList(bo);
        ExcelUtil.exportExcel(list, "货物资金比", InvAmountRateVo.class, response);
    }

    /**
     * 获取货物资金比详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:InvAmountRate:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<InvAmountRateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(invAmountRateService.queryById(id));
    }

    /**
     * 新增货物资金比
     */
    @SaCheckPermission("system:InvAmountRate:add")
    @Log(title = "货物资金比", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody InvAmountRateBo bo) {
        return toAjax(invAmountRateService.insertByBo(bo));
    }

    /**
     * 修改货物资金比
     */
    @SaCheckPermission("system:InvAmountRate:edit")
    @Log(title = "货物资金比", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody InvAmountRateBo bo) {
        return toAjax(invAmountRateService.updateByBo(bo));
    }

    /**
     * 删除货物资金比
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:InvAmountRate:remove")
    @Log(title = "货物资金比", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(invAmountRateService.deleteWithValidByIds(List.of(ids), true));
    }
}
