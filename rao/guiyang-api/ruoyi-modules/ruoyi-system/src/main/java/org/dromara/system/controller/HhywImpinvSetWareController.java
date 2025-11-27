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
import org.dromara.system.domain.vo.HhywImpinvSetWareVo;
import org.dromara.system.domain.bo.HhywImpinvSetWareBo;
import org.dromara.system.service.IHhywImpinvSetWareService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 结算单出入库信息
 * 前端访问路由地址为:/system/impinvSetWare
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impinvSetWare")
public class HhywImpinvSetWareController extends BaseController {

    private final IHhywImpinvSetWareService hhywImpinvSetWareService;

    /**
     * 查询结算单出入库信息列表
     */
    @SaCheckPermission("system:impinvSettles:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpinvSetWareVo> list(HhywImpinvSetWareBo bo, PageQuery pageQuery) {
        return hhywImpinvSetWareService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出结算单出入库信息列表
     */
    @SaCheckPermission("system:impinvSettles:export")
    @Log(title = "结算单出入库信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpinvSetWareBo bo, HttpServletResponse response) {
        List<HhywImpinvSetWareVo> list = hhywImpinvSetWareService.queryList(bo);
        ExcelUtil.exportExcel(list, "结算单出入库信息", HhywImpinvSetWareVo.class, response);
    }

    /**
     * 获取结算单出入库信息详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:impinvSettles:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywImpinvSetWareVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywImpinvSetWareService.queryById(pkid));
    }

    /**
     * 新增结算单出入库信息
     */
    @SaCheckPermission("system:impinvSettles:add")
    @Log(title = "结算单出入库信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpinvSetWareBo bo) {
        return toAjax(hhywImpinvSetWareService.insertByBo(bo));
    }

    /**
     * 修改结算单出入库信息
     */
    @SaCheckPermission("system:impinvSettles:edit")
    @Log(title = "结算单出入库信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpinvSetWareBo bo) {
        return toAjax(hhywImpinvSetWareService.updateByBo(bo));
    }

    /**
     * 删除结算单出入库信息
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:impinvSettles:remove")
    @Log(title = "结算单出入库信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywImpinvSetWareService.deleteWithValidByIds(List.of(pkids), true));
    }
}
