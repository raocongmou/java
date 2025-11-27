package org.dromara.system.controller;

import java.io.UnsupportedEncodingException;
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
import org.dromara.system.domain.vo.IeCertOriginRegFormsVo;
import org.dromara.system.domain.bo.IeCertOriginRegFormsBo;
import org.dromara.system.service.IIeCertOriginRegFormsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 产地登记
 * 前端访问路由地址为:/system/certOriginRegForms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/certOriginRegForms")
public class IeCertOriginRegFormsController extends BaseController {

    private final IIeCertOriginRegFormsService ieCertOriginRegFormsService;

    /**
     * 查询产地登记列表
     */
    @SaCheckPermission(value = {"system:certOriginRegForms:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeCertOriginRegFormsVo> list(IeCertOriginRegFormsBo bo, PageQuery pageQuery) {
        return ieCertOriginRegFormsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出产地登记列表
     */
    @SaCheckPermission("system:certOriginRegForms:export")
    @Log(title = "产地登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCertOriginRegFormsBo bo, HttpServletResponse response) {
        List<IeCertOriginRegFormsVo> list = ieCertOriginRegFormsService.queryList(bo);
        ExcelUtil.exportExcel(list, "产地登记", IeCertOriginRegFormsVo.class, response);
    }

    /**
     * 获取产地登记详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:certOriginRegForms:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeCertOriginRegFormsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieCertOriginRegFormsService.queryById(pkid));
    }

    /**
     * 新增产地登记
     */
    @SaCheckPermission("system:certOriginRegForms:add")
    @Log(title = "产地登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody IeCertOriginRegFormsBo bo) throws UnsupportedEncodingException {
        return R.ok(ieCertOriginRegFormsService.insertByBo(bo));
    }

    /**
     * 修改产地登记
     */
    @SaCheckPermission("system:certOriginRegForms:edit")
    @Log(title = "产地登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Long> edit(@Validated(EditGroup.class) @RequestBody IeCertOriginRegFormsBo bo) {
        return R.ok(ieCertOriginRegFormsService.updateByBo(bo));
    }

    /**
     * 删除产地登记
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:certOriginRegForms:remove")
    @Log(title = "产地登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieCertOriginRegFormsService.deleteWithValidByIds(List.of(pkids), true));
    }
}
