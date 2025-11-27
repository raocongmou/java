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
import org.dromara.system.domain.vo.IeWindcontrolReasonDetailVo;
import org.dromara.system.domain.bo.IeWindcontrolReasonDetailBo;
import org.dromara.system.service.IIeWindcontrolReasonDetailService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风控事由明细
 * 前端访问路由地址为:/system/windcontrolReasonDetail
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/windcontrolReasonDetail")
public class IeWindcontrolReasonDetailController extends BaseController {

    private final IIeWindcontrolReasonDetailService ieWindcontrolReasonDetailService;

    /**
     * 查询风控事由明细列表
     */
    @SaCheckPermission(value = {"system:windcontrolReasonDetail:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeWindcontrolReasonDetailVo> list(IeWindcontrolReasonDetailBo bo, PageQuery pageQuery) {
        return ieWindcontrolReasonDetailService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出风控事由明细列表
     */
    @SaCheckPermission("system:windcontrolReasonDetail:export")
    @Log(title = "风控事由明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeWindcontrolReasonDetailBo bo, HttpServletResponse response) {
        List<IeWindcontrolReasonDetailVo> list = ieWindcontrolReasonDetailService.queryList(bo);
        ExcelUtil.exportExcel(list, "风控事由明细", IeWindcontrolReasonDetailVo.class, response);
    }

    /**
     * 获取风控事由明细详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:windcontrolReasonDetail:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeWindcontrolReasonDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieWindcontrolReasonDetailService.queryById(pkid));
    }

    /**
     * 新增风控事由明细
     */
    @SaCheckPermission("system:windcontrolReasonDetail:add")
    @Log(title = "风控事由明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeWindcontrolReasonDetailBo bo) {
        return toAjax(ieWindcontrolReasonDetailService.insertByBo(bo));
    }

    /**
     * 修改风控事由明细
     */
    @SaCheckPermission("system:windcontrolReasonDetail:edit")
    @Log(title = "风控事由明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeWindcontrolReasonDetailBo bo) {
        return toAjax(ieWindcontrolReasonDetailService.updateByBo(bo));
    }

    /**
     * 删除风控事由明细
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:windcontrolReasonDetail:remove")
    @Log(title = "风控事由明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieWindcontrolReasonDetailService.deleteWithValidByIds(List.of(pkids), true));
    }
}
