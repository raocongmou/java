package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.system.domain.bo.IeWindcontrolAttentionBo;
import org.dromara.system.domain.vo.IeWindcontrolAttentionVo;
import org.dromara.system.service.IIeWindcontrolAttentionService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 持续关注
 * 前端访问路由地址为:/system/windcontrolAttention
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/windcontrolAttention")
public class IeWindcontrolAttentionController extends BaseController {

    private final IIeWindcontrolAttentionService ieWindcontrolAttentionService;

    /**
     * 查询持续关注列表
     */
    @SaCheckPermission("system:windcontrolAttention:query")
    @GetMapping("/list")
    public TableDataInfo<IeWindcontrolAttentionVo> list(IeWindcontrolAttentionBo bo, PageQuery pageQuery) {
        return ieWindcontrolAttentionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出持续关注列表
     */
    @SaCheckPermission("system:windcontrolAttention:export")
    @Log(title = "持续关注", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeWindcontrolAttentionBo bo, HttpServletResponse response) {
        List<IeWindcontrolAttentionVo> list = ieWindcontrolAttentionService.queryList(bo);
        ExcelUtil.exportExcel(list, "持续关注", IeWindcontrolAttentionVo.class, response);
    }

    /**
     * 获取持续关注详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission("system:windcontrolAttention:query")
    @GetMapping("/{pkid}")
    public R<IeWindcontrolAttentionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieWindcontrolAttentionService.queryById(pkid));
    }

    /**
     * 新增持续关注
     */
    @SaCheckPermission("system:windcontrolAttention:add")
    @Log(title = "持续关注", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeWindcontrolAttentionBo bo) {
        return toAjax(ieWindcontrolAttentionService.insertByBo(bo));
    }

    /**
     * 修改持续关注
     */
    @SaCheckPermission("system:windcontrolAttention:edit")
    @Log(title = "持续关注", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeWindcontrolAttentionBo bo) {
        return toAjax(ieWindcontrolAttentionService.updateByBo(bo));
    }

    /**
     * 删除持续关注
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:windcontrolAttention:remove")
    @Log(title = "持续关注", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieWindcontrolAttentionService.deleteWithValidByIds(List.of(pkids), true));
    }
}
