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
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.bo.IeAuditgroupmemberBo;
import org.dromara.system.service.IIeAuditgroupmemberService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 审批组详情
 * 前端访问路由地址为:/system/auditgroupmember
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/auditgroupmember")
public class IeAuditgroupmemberController extends BaseController {

    private final IIeAuditgroupmemberService ieAuditgroupmemberService;

    /**
     * 查询审批组详情列表
     */
    @SaCheckPermission(value = {"system:auditgroupmember:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeAuditgroupmemberVo> list(IeAuditgroupmemberBo bo, PageQuery pageQuery) {
        return ieAuditgroupmemberService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出审批组详情列表
     */
    @SaCheckPermission("system:auditgroupmember:export")
    @Log(title = "审批组详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeAuditgroupmemberBo bo, HttpServletResponse response) {
        List<IeAuditgroupmemberVo> list = ieAuditgroupmemberService.queryList(bo);
        ExcelUtil.exportExcel(list, "审批组详情", IeAuditgroupmemberVo.class, response);
    }

    /**
     * 获取审批组详情详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:auditgroupmember:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeAuditgroupmemberVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieAuditgroupmemberService.queryById(pkid));
    }

    /**
     * 新增审批组详情
     */
    @SaCheckPermission("system:auditgroupmember:add")
    @Log(title = "审批组详情", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeAuditgroupmemberBo bo) {
        return toAjax(ieAuditgroupmemberService.insertByBo(bo));
    }

    /**
     * 修改审批组详情
     */
    @SaCheckPermission("system:auditgroupmember:edit")
    @Log(title = "审批组详情", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeAuditgroupmemberBo bo) {
        return toAjax(ieAuditgroupmemberService.updateByBo(bo));
    }

    /**
     * 删除审批组详情
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:auditgroupmember:remove")
    @Log(title = "审批组详情", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieAuditgroupmemberService.deleteWithValidByIds(List.of(pkids), true));
    }
}
