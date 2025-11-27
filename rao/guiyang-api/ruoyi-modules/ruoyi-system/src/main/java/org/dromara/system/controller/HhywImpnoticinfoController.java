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
import org.dromara.system.domain.vo.HhywImpnoticinfoVo;
import org.dromara.system.domain.bo.HhywImpnoticinfoBo;
import org.dromara.system.service.IHhywImpnoticinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 联系信息明细表
 * 前端访问路由地址为:/system/impnoticinfo
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impnoticinfo")
public class HhywImpnoticinfoController extends BaseController {

    private final IHhywImpnoticinfoService hhywImpnoticinfoService;

    /**
     * 查询联系信息明细表列表
     */
    @SaCheckPermission("system:impnotics:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpnoticinfoVo> list(HhywImpnoticinfoBo bo, PageQuery pageQuery) {
        return hhywImpnoticinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出联系信息明细表列表
     */
    @SaCheckPermission("system:impnotics:export")
    @Log(title = "联系信息明细表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpnoticinfoBo bo, HttpServletResponse response) {
        List<HhywImpnoticinfoVo> list = hhywImpnoticinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "联系信息明细表", HhywImpnoticinfoVo.class, response);
    }

    /**
     * 获取联系信息明细表详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:impnotics:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywImpnoticinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywImpnoticinfoService.queryById(pkid));
    }

    /**
     * 新增联系信息明细表
     */
    @SaCheckPermission("system:impnotics:add")
    @Log(title = "联系信息明细表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpnoticinfoBo bo) {
        return toAjax(hhywImpnoticinfoService.insertByBo(bo));
    }

    /**
     * 修改联系信息明细表
     */
    @SaCheckPermission("system:impnotics:edit")
    @Log(title = "联系信息明细表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpnoticinfoBo bo) {
        return toAjax(hhywImpnoticinfoService.updateByBo(bo));
    }

    /**
     * 删除联系信息明细表
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:impnotics:remove")
    @Log(title = "联系信息明细表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywImpnoticinfoService.deleteWithValidByIds(List.of(pkids), true));
    }
}
