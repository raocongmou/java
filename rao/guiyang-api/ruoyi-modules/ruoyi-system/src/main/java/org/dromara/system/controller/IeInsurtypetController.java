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
import org.dromara.system.domain.vo.IeInsurtypetVo;
import org.dromara.system.domain.bo.IeInsurtypetBo;
import org.dromara.system.service.IIeInsurtypetService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 保险险种管理
 * 前端访问路由地址为:/system/InsurTypeT
 *
 * @author skype
 * @date 2025-03-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/InsurTypeT")
public class IeInsurtypetController extends BaseController {

    private final IIeInsurtypetService ieInsurtypetService;

    /**
     * 查询保险险种管理列表
     */
    @SaCheckPermission(value = {"system:InsurCoT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInsurtypetVo> list(IeInsurtypetBo bo, PageQuery pageQuery) {
        return ieInsurtypetService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出保险险种管理列表
     */
    @SaCheckPermission("system:InsurCoT:export")
    @Log(title = "保险险种管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInsurtypetBo bo, HttpServletResponse response) {
        List<IeInsurtypetVo> list = ieInsurtypetService.queryList(bo);
        ExcelUtil.exportExcel(list, "保险险种管理", IeInsurtypetVo.class, response);
    }

    /**
     * 获取保险险种管理详细信息
     *
     * @param InsurType 主键
     */
    @SaCheckPermission(value = {"system:InsurCoT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{InsurType}")
    public R<IeInsurtypetVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String InsurType) {
        return R.ok(ieInsurtypetService.queryById(InsurType));
    }

    /**
     * 新增保险险种管理
     */
    @SaCheckPermission("system:InsurCoT:add")
    @Log(title = "保险险种管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInsurtypetBo bo) {
        return toAjax(ieInsurtypetService.insertByBo(bo));
    }

    /**
     * 修改保险险种管理
     */
    @SaCheckPermission("system:InsurCoT:edit")
    @Log(title = "保险险种管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInsurtypetBo bo) {
        return toAjax(ieInsurtypetService.updateByBo(bo));
    }

    /**
     * 删除保险险种管理
     *
     * @param InsurTypes 主键串
     */
    @SaCheckPermission("system:InsurCoT:remove")
    @Log(title = "保险险种管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InsurTypes}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] InsurTypes) {
        return toAjax(ieInsurtypetService.deleteWithValidByIds(List.of(InsurTypes), true));
    }
}
