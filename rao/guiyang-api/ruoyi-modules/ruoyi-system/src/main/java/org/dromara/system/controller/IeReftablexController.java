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
import org.dromara.system.domain.vo.IeReftablexVo;
import org.dromara.system.domain.bo.IeReftablexBo;
import org.dromara.system.service.IIeReftablexService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 业务基础数据主
 * 前端访问路由地址为:/system/RefTableX
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/RefTableX")
public class IeReftablexController extends BaseController {

    private final IIeReftablexService ieReftablexService;

    /**
     * 查询业务基础数据主列表
     */
    @SaCheckPermission(value = {"system:RefTableX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeReftablexVo> list(IeReftablexBo bo, PageQuery pageQuery) {
        return ieReftablexService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出业务基础数据主列表
     */
    @SaCheckPermission("system:RefTableX:export")
    @Log(title = "业务基础数据主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeReftablexBo bo, HttpServletResponse response) {
        List<IeReftablexVo> list = ieReftablexService.queryList(bo);
        ExcelUtil.exportExcel(list, "业务基础数据主", IeReftablexVo.class, response);
    }

    /**
     * 获取业务基础数据主详细信息
     *
     * @param RefID 主键
     */
    @SaCheckPermission(value = {"system:RefTableX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{RefID}")
    public R<IeReftablexVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long RefID) {
        return R.ok(ieReftablexService.queryById(RefID));
    }

    /**
     * 新增业务基础数据主
     */
    @SaCheckPermission("system:RefTableX:add")
    @Log(title = "业务基础数据主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeReftablexBo bo) {
        return toAjax(ieReftablexService.insertByBo(bo));
    }

    /**
     * 修改业务基础数据主
     */
    @SaCheckPermission("system:RefTableX:edit")
    @Log(title = "业务基础数据主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeReftablexBo bo) {
        return toAjax(ieReftablexService.updateByBo(bo));
    }

    /**
     * 删除业务基础数据主
     *
     * @param RefIDs 主键串
     */
    @SaCheckPermission("system:RefTableX:remove")
    @Log(title = "业务基础数据主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{RefIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] RefIDs) {
        return toAjax(ieReftablexService.deleteWithValidByIds(List.of(RefIDs), true));
    }
}
