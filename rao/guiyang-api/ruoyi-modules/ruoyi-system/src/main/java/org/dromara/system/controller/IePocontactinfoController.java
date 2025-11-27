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
import org.dromara.system.domain.vo.IePocontactinfoVo;
import org.dromara.system.domain.bo.IePocontactinfoBo;
import org.dromara.system.service.IIePocontactinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内采购合同-联系信息
 * 前端访问路由地址为:/system/POContactInfo
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/POContactInfo")
public class IePocontactinfoController extends BaseController {

    private final IIePocontactinfoService iePocontactinfoService;

    /**
     * 查询国内采购合同-联系信息列表
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePocontactinfoVo> list(IePocontactinfoBo bo, PageQuery pageQuery) {
        return iePocontactinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内采购合同-联系信息列表
     */
    @SaCheckPermission("system:PurchaseOrderS:export")
    @Log(title = "国内采购合同-联系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePocontactinfoBo bo, HttpServletResponse response) {
        List<IePocontactinfoVo> list = iePocontactinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内采购合同-联系信息", IePocontactinfoVo.class, response);
    }

    /**
     * 获取国内采购合同-联系信息详细信息
     *
     * @param POContactInfoID 主键
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{POContactInfoID}")
    public R<IePocontactinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long POContactInfoID) {
        return R.ok(iePocontactinfoService.queryById(POContactInfoID));
    }

    /**
     * 新增国内采购合同-联系信息
     */
    @SaCheckPermission("system:PurchaseOrderS:add")
    @Log(title = "国内采购合同-联系信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IePocontactinfoBo bo) {
        return toAjax(iePocontactinfoService.insertByBo(bo));
    }

    /**
     * 修改国内采购合同-联系信息
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同-联系信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IePocontactinfoBo bo) {
        return toAjax(iePocontactinfoService.updateByBo(bo));
    }

    /**
     * 删除国内采购合同-联系信息
     *
     * @param POContactInfoIDs 主键串
     */
    @SaCheckPermission("system:PurchaseOrderS:remove")
    @Log(title = "国内采购合同-联系信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{POContactInfoIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] POContactInfoIDs) {
        return toAjax(iePocontactinfoService.deleteWithValidByIds(List.of(POContactInfoIDs), true));
    }
}
