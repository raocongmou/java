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
import org.dromara.system.domain.vo.IeWindcontrolReasonVo;
import org.dromara.system.domain.bo.IeWindcontrolReasonBo;
import org.dromara.system.service.IIeWindcontrolReasonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风控事由
 * 前端访问路由地址为:/system/windcontrolReason
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/windcontrolReason")
public class IeWindcontrolReasonController extends BaseController {

    private final IIeWindcontrolReasonService ieWindcontrolReasonService;

    /**
     * 查询风控事由列表
     */
    @SaCheckPermission(value = {"system:windcontrolReason:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeWindcontrolReasonVo> list(IeWindcontrolReasonBo bo, PageQuery pageQuery) {
        return ieWindcontrolReasonService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出风控事由列表
     */
    @SaCheckPermission("system:windcontrolReason:export")
    @Log(title = "风控事由", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeWindcontrolReasonBo bo, HttpServletResponse response) {
        List<IeWindcontrolReasonVo> list = ieWindcontrolReasonService.queryList(bo);
        ExcelUtil.exportExcel(list, "风控事由", IeWindcontrolReasonVo.class, response);
    }

    /**
     * 获取风控事由详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:windcontrolReason:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeWindcontrolReasonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieWindcontrolReasonService.queryById(pkid));
    }

    /**
     * 新增风控事由
     */
    @SaCheckPermission("system:windcontrolReason:add")
    @Log(title = "风控事由", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeWindcontrolReasonBo bo) {
        return toAjax(ieWindcontrolReasonService.insertByBo(bo));
    }

    /**
     * 修改风控事由
     */
    @SaCheckPermission("system:windcontrolReason:edit")
    @Log(title = "风控事由", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeWindcontrolReasonBo bo) {
        return toAjax(ieWindcontrolReasonService.updateByBo(bo));
    }

    /**
     * 删除风控事由
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:windcontrolReason:remove")
    @Log(title = "风控事由", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieWindcontrolReasonService.deleteWithValidByIds(List.of(pkids), true));
    }
}
