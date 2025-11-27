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
import org.dromara.system.domain.vo.HhywImpnoticmVo;
import org.dromara.system.domain.bo.HhywImpnoticmBo;
import org.dromara.system.service.IHhywImpnoticmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品明细表
 * 前端访问路由地址为:/system/impnoticm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impnoticm")
public class HhywImpnoticmController extends BaseController {

    private final IHhywImpnoticmService hhywImpnoticmService;

    /**
     * 查询商品明细表列表
     */
    @SaCheckPermission("system:impnotics:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpnoticmVo> list(HhywImpnoticmBo bo, PageQuery pageQuery) {
        return hhywImpnoticmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品明细表列表
     */
    @SaCheckPermission("system:impnotics:export")
    @Log(title = "商品明细表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpnoticmBo bo, HttpServletResponse response) {
        List<HhywImpnoticmVo> list = hhywImpnoticmService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品明细表", HhywImpnoticmVo.class, response);
    }

    /**
     * 获取商品明细表详细信息
     *
     * @param impnoticmid 主键
     */
    @SaCheckPermission(value = {"system:impnotics:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{impnoticmid}")
    public R<HhywImpnoticmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long impnoticmid) {
        return R.ok(hhywImpnoticmService.queryById(impnoticmid));
    }

    /**
     * 新增商品明细表
     */
    @SaCheckPermission("system:impnotics:add")
    @Log(title = "商品明细表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpnoticmBo bo) {
        return toAjax(hhywImpnoticmService.insertByBo(bo));
    }

    /**
     * 修改商品明细表
     */
    @SaCheckPermission("system:impnotics:edit")
    @Log(title = "商品明细表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpnoticmBo bo) {
        return toAjax(hhywImpnoticmService.updateByBo(bo));
    }

    /**
     * 删除商品明细表
     *
     * @param impnoticmids 主键串
     */
    @SaCheckPermission("system:impnotics:remove")
    @Log(title = "商品明细表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{impnoticmids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] impnoticmids) {
        return toAjax(hhywImpnoticmService.deleteWithValidByIds(List.of(impnoticmids), true));
    }
}
