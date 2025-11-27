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
import org.dromara.system.domain.vo.IeLegaldocVo;
import org.dromara.system.domain.bo.IeLegaldocBo;
import org.dromara.system.service.IIeLegaldocService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 条款
 * 前端访问路由地址为:/system/LegalDoc
 *
 * @author Xsx
 * @date 2025-02-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/LegalDoc")
public class IeLegaldocController extends BaseController {

    private final IIeLegaldocService ieLegaldocService;

    /**
     * 查询条款列表
     */
    @SaCheckPermission(value = {"system:LegalDoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeLegaldocVo> list(IeLegaldocBo bo, PageQuery pageQuery) {
        return ieLegaldocService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出条款列表
     */
    @SaCheckPermission("system:LegalDoc:export")
    @Log(title = "条款", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeLegaldocBo bo, HttpServletResponse response) {
        List<IeLegaldocVo> list = ieLegaldocService.queryList(bo);
        ExcelUtil.exportExcel(list, "条款", IeLegaldocVo.class, response);
    }

    /**
     * 获取条款详细信息
     *
     * @param LglDocId 主键
     */
    @SaCheckPermission(value = {"system:LegalDoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{LglDocId}")
    public R<IeLegaldocVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long LglDocId) {
        return R.ok(ieLegaldocService.queryById(LglDocId));
    }

    /**
     * 新增条款
     */
    @SaCheckPermission("system:LegalDoc:add")
    @Log(title = "条款", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeLegaldocBo bo) {
        return toAjax(ieLegaldocService.insertByBo(bo));
    }

    /**
     * 修改条款
     */
    @SaCheckPermission("system:LegalDoc:edit")
    @Log(title = "条款", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeLegaldocBo bo) {
        return toAjax(ieLegaldocService.updateByBo(bo));
    }

    /**
     * 删除条款
     *
     * @param LglDocIds 主键串
     */
    @SaCheckPermission("system:LegalDoc:remove")
    @Log(title = "条款", businessType = BusinessType.DELETE)
    @DeleteMapping("/{LglDocIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] LglDocIds) {
        return toAjax(ieLegaldocService.deleteWithValidByIds(List.of(LglDocIds), true));
    }
}
