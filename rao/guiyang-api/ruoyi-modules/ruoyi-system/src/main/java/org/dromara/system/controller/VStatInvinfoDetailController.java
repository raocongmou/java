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
import org.dromara.system.domain.vo.VStatInvinfoDetailVo;
import org.dromara.system.domain.bo.VStatInvinfoDetailBo;
import org.dromara.system.service.IVStatInvinfoDetailService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 报表出口单证明细
 * 前端访问路由地址为:/system/VStatInvinfoDetail
 *
 * @author Xsx
 * @date 2025-07-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/VStatInvinfoDetail")
public class VStatInvinfoDetailController extends BaseController {

    private final IVStatInvinfoDetailService vStatInvinfoDetailService;

    /**
     * 查询报表出口单证明细列表
     */
    @SaCheckPermission("system:VStatInvinfoDetail:list")
    @GetMapping("/list")
    public TableDataInfo<VStatInvinfoDetailVo> list(VStatInvinfoDetailBo bo, PageQuery pageQuery) {
        return vStatInvinfoDetailService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出报表出口单证明细列表
     */
    @SaCheckPermission("system:VStatInvinfoDetail:export")
    @Log(title = "报表出口单证明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(VStatInvinfoDetailBo bo, HttpServletResponse response) {
        List<VStatInvinfoDetailVo> list = vStatInvinfoDetailService.queryList(bo);
        ExcelUtil.exportExcel(list, "报表出口单证明细", VStatInvinfoDetailVo.class, response);
    }

    /**
     * 获取报表出口单证明细详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:VStatInvinfoDetail:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<VStatInvinfoDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(vStatInvinfoDetailService.queryById(id));
    }

    /**
     * 新增报表出口单证明细
     */
    @SaCheckPermission("system:VStatInvinfoDetail:add")
    @Log(title = "报表出口单证明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody VStatInvinfoDetailBo bo) {
        return toAjax(vStatInvinfoDetailService.insertByBo(bo));
    }

    /**
     * 修改报表出口单证明细
     */
    @SaCheckPermission("system:VStatInvinfoDetail:edit")
    @Log(title = "报表出口单证明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody VStatInvinfoDetailBo bo) {
        return toAjax(vStatInvinfoDetailService.updateByBo(bo));
    }

    /**
     * 删除报表出口单证明细
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:VStatInvinfoDetail:remove")
    @Log(title = "报表出口单证明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(vStatInvinfoDetailService.deleteWithValidByIds(List.of(ids), true));
    }
}
