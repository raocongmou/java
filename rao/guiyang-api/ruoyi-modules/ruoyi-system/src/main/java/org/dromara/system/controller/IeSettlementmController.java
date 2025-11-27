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
import org.dromara.system.domain.vo.IeSettlementmVo;
import org.dromara.system.domain.bo.IeSettlementmBo;
import org.dromara.system.service.IIeSettlementmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 【请填写功能名称】
 * 前端访问路由地址为:/system/settlementM
 *
 * @author Xsx
 * @date 2025-01-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/settlementM")
public class IeSettlementmController extends BaseController {

    private final IIeSettlementmService ieSettlementmService;

    /**
     * 查询【请填写功能名称】列表
     */
    @SaCheckPermission(value = {"system:settlementM:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeSettlementmVo> list(IeSettlementmBo bo, PageQuery pageQuery) {
        return ieSettlementmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @SaCheckPermission("system:settlementM:export")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeSettlementmBo bo, HttpServletResponse response) {
        List<IeSettlementmVo> list = ieSettlementmService.queryList(bo);
        ExcelUtil.exportExcel(list, "【请填写功能名称】", IeSettlementmVo.class, response);
    }

    /**
     * 获取【请填写功能名称】详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:settlementM:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeSettlementmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieSettlementmService.queryById(pkid));
    }

    /**
     * 新增【请填写功能名称】
     */
    @SaCheckPermission("system:settlementM:add")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeSettlementmBo bo) {
        return toAjax(ieSettlementmService.insertByBo(bo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @SaCheckPermission("system:settlementM:edit")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeSettlementmBo bo) {
        return toAjax(ieSettlementmService.updateByBo(bo));
    }

    /**
     * 删除【请填写功能名称】
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:settlementM:remove")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieSettlementmService.deleteWithValidByIds(List.of(pkids), true));
    }
}
