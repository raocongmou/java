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
import org.dromara.system.domain.vo.HhywIsinvoicemVo;
import org.dromara.system.domain.bo.HhywIsinvoicemBo;
import org.dromara.system.service.IHhywIsinvoicemService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内销售开票主表
 * 前端访问路由地址为:/system/isinvoicem
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/isinvoicem")
public class HhywIsinvoicemController extends BaseController {

    private final IHhywIsinvoicemService hhywIsinvoicemService;

    /**
     * 查询国内销售开票主表列表
     */
    @SaCheckPermission("system:isinvoices:list")
    @GetMapping("/list")
    public TableDataInfo<HhywIsinvoicemVo> list(HhywIsinvoicemBo bo, PageQuery pageQuery) {
        return hhywIsinvoicemService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内销售开票主表列表
     */
    @SaCheckPermission("system:isinvoices:export")
    @Log(title = "国内销售开票主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywIsinvoicemBo bo, HttpServletResponse response) {
        List<HhywIsinvoicemVo> list = hhywIsinvoicemService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内销售开票主表", HhywIsinvoicemVo.class, response);
    }

    /**
     * 获取国内销售开票主表详细信息
     *
     * @param ISMId 主键
     */
    @SaCheckPermission(value = {"system:isinvoices:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ISMId}")
    public R<HhywIsinvoicemVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long ISMId) {
        return R.ok(hhywIsinvoicemService.queryById(ISMId));
    }

    /**
     * 新增国内销售开票主表
     */
    @SaCheckPermission("system:isinvoices:add")
    @Log(title = "国内销售开票主表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywIsinvoicemBo bo) {
        return toAjax(hhywIsinvoicemService.insertByBo(bo));
    }

    /**
     * 修改国内销售开票主表
     */
    @SaCheckPermission("system:isinvoices:edit")
    @Log(title = "国内销售开票主表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywIsinvoicemBo bo) {
        return toAjax(hhywIsinvoicemService.updateByBo(bo));
    }

    /**
     * 删除国内销售开票商品表
     *
     * @param ISMIds 主键串
     */
    @SaCheckPermission("system:isinvoices:remove")
    @Log(title = "国内销售开票主表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ISMIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ISMIds) {
        return toAjax(hhywIsinvoicemService.deleteWithValidByIds(List.of(ISMIds), true));
    }

}
