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
import org.dromara.system.domain.vo.HhywImpinvSetPdtVo;
import org.dromara.system.domain.bo.HhywImpinvSetPdtBo;
import org.dromara.system.service.IHhywImpinvSetPdtService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 结算单进口商品表
 * 前端访问路由地址为:/system/impinvSetPdt
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impinvSetPdt")
public class HhywImpinvSetPdtController extends BaseController {

    private final IHhywImpinvSetPdtService hhywImpinvSetPdtService;

    /**
     * 查询结算单进口商品表列表
     */
    @SaCheckPermission("system:impinvSettles:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpinvSetPdtVo> list(HhywImpinvSetPdtBo bo, PageQuery pageQuery) {
        return hhywImpinvSetPdtService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出结算单进口商品表列表
     */
    @SaCheckPermission("system:impinvSettles:export")
    @Log(title = "结算单进口商品表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpinvSetPdtBo bo, HttpServletResponse response) {
        List<HhywImpinvSetPdtVo> list = hhywImpinvSetPdtService.queryList(bo);
        ExcelUtil.exportExcel(list, "结算单进口商品表", HhywImpinvSetPdtVo.class, response);
    }

    /**
     * 获取结算单进口商品表详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:impinvSettles:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywImpinvSetPdtVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywImpinvSetPdtService.queryById(pkid));
    }

    /**
     * 新增结算单进口商品表
     */
    @SaCheckPermission("system:impinvSettles:add")
    @Log(title = "结算单进口商品表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpinvSetPdtBo bo) {
        return toAjax(hhywImpinvSetPdtService.insertByBo(bo));
    }

    /**
     * 修改结算单进口商品表
     */
    @SaCheckPermission("system:impinvSettles:edit")
    @Log(title = "结算单进口商品表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpinvSetPdtBo bo) {
        return toAjax(hhywImpinvSetPdtService.updateByBo(bo));
    }

    /**
     * 删除结算单进口商品表
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:impinvSettles:remove")
    @Log(title = "结算单进口商品表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywImpinvSetPdtService.deleteWithValidByIds(List.of(pkids), true));
    }
}
