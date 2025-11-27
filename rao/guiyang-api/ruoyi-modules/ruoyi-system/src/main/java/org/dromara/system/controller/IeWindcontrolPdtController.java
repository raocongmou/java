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
import org.dromara.system.domain.vo.IeWindcontrolPdtVo;
import org.dromara.system.domain.bo.IeWindcontrolPdtBo;
import org.dromara.system.service.IIeWindcontrolPdtService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风控商品大类
 * 前端访问路由地址为:/system/windcontrolPdt
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/windcontrolPdt")
public class IeWindcontrolPdtController extends BaseController {

    private final IIeWindcontrolPdtService ieWindcontrolPdtService;

    /**
     * 查询风控商品大类列表
     */
//    @SaCheckPermission(value = {"system:windcontrolPdt:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeWindcontrolPdtVo> list(IeWindcontrolPdtBo bo, PageQuery pageQuery) {
        return ieWindcontrolPdtService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出风控商品大类列表
     */
    @SaCheckPermission("system:windcontrolPdt:export")
    @Log(title = "风控商品大类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeWindcontrolPdtBo bo, HttpServletResponse response) {
        List<IeWindcontrolPdtVo> list = ieWindcontrolPdtService.queryList(bo);
        ExcelUtil.exportExcel(list, "风控商品大类", IeWindcontrolPdtVo.class, response);
    }

    /**
     * 获取风控商品大类详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:windcontrolPdt:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeWindcontrolPdtVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieWindcontrolPdtService.queryById(pkid));
    }

    /**
     * 新增风控商品大类
     */
    @SaCheckPermission("system:windcontrolPdt:add")
    @Log(title = "风控商品大类", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeWindcontrolPdtBo bo) {
        return toAjax(ieWindcontrolPdtService.insertByBo(bo));
    }

    /**
     * 修改风控商品大类
     */
    @SaCheckPermission("system:windcontrolPdt:edit")
    @Log(title = "风控商品大类", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeWindcontrolPdtBo bo) {
        return toAjax(ieWindcontrolPdtService.updateByBo(bo));
    }

    /**
     * 删除风控商品大类
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:windcontrolPdt:remove")
    @Log(title = "风控商品大类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieWindcontrolPdtService.deleteWithValidByIds(List.of(pkids), true));
    }
}
