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
import org.dromara.system.domain.vo.HhywImpinvSetRecVo;
import org.dromara.system.domain.bo.HhywImpinvSetRecBo;
import org.dromara.system.service.IHhywImpinvSetRecService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 结算单收款信息
 * 前端访问路由地址为:/system/impinvSetRec
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impinvSetRec")
public class HhywImpinvSetRecController extends BaseController {

    private final IHhywImpinvSetRecService hhywImpinvSetRecService;

    /**
     * 查询结算单收款信息列表
     */
    @SaCheckPermission("system:impinvSettles:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpinvSetRecVo> list(HhywImpinvSetRecBo bo, PageQuery pageQuery) {
        return hhywImpinvSetRecService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出结算单收款信息列表
     */
    @SaCheckPermission("system:impinvSettles:export")
    @Log(title = "结算单收款信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpinvSetRecBo bo, HttpServletResponse response) {
        List<HhywImpinvSetRecVo> list = hhywImpinvSetRecService.queryList(bo);
        ExcelUtil.exportExcel(list, "结算单收款信息", HhywImpinvSetRecVo.class, response);
    }

    /**
     * 获取结算单收款信息详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:impinvSettles:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywImpinvSetRecVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywImpinvSetRecService.queryById(pkid));
    }

    /**
     * 新增结算单收款信息
     */
    @SaCheckPermission("system:impinvSettles:add")
    @Log(title = "结算单收款信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpinvSetRecBo bo) {
        return toAjax(hhywImpinvSetRecService.insertByBo(bo));
    }

    /**
     * 修改结算单收款信息
     */
    @SaCheckPermission("system:impinvSettles:edit")
    @Log(title = "结算单收款信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpinvSetRecBo bo) {
        return toAjax(hhywImpinvSetRecService.updateByBo(bo));
    }

    /**
     * 删除结算单收款信息
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:impinvSettles:remove")
    @Log(title = "结算单收款信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywImpinvSetRecService.deleteWithValidByIds(List.of(pkids), true));
    }
}
