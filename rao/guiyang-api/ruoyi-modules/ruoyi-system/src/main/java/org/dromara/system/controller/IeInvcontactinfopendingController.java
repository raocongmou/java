package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.tools.CommTools;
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
import org.dromara.system.domain.vo.IeInvcontactinfopendingVo;
import org.dromara.system.domain.bo.IeInvcontactinfopendingBo;
import org.dromara.system.service.IIeInvcontactinfopendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 单证受理联系信息
 * 前端访问路由地址为:/system/InvContactInfopending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/InvContactInfopending")
public class IeInvcontactinfopendingController extends BaseController {

    private final IIeInvcontactinfopendingService ieInvcontactinfopendingService;

    /**
     * 查询单证受理联系信息列表
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvcontactinfopendingVo> list(IeInvcontactinfopendingBo bo, PageQuery pageQuery) {
        return ieInvcontactinfopendingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出单证受理联系信息列表
     */
    @SaCheckPermission("system:invpending:export")
    @Log(title = "单证受理联系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvcontactinfopendingBo bo, HttpServletResponse response) {
        List<IeInvcontactinfopendingVo> list = ieInvcontactinfopendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "单证受理联系信息", IeInvcontactinfopendingVo.class, response);
    }

    /**
     * 获取单证受理联系信息详细信息
     *
     * @param ContactInfoID 主键
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ContactInfoID}")
    public R<IeInvcontactinfopendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long ContactInfoID) {
        return R.ok(ieInvcontactinfopendingService.queryById(ContactInfoID));
    }

    /**
     * 新增单证受理联系信息
     */
    @SaCheckPermission("system:invpending:add")
    @Log(title = "单证受理联系信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvcontactinfopendingBo bo) {
        return toAjax(ieInvcontactinfopendingService.insertByBo(bo));
    }

    /**
     * 修改单证受理联系信息
     */
    @SaCheckPermission("system:invpending:edit")
    @Log(title = "单证受理联系信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvcontactinfopendingBo bo) {
        return toAjax(ieInvcontactinfopendingService.updateByBo(bo));
    }

    /**
     * 删除单证受理联系信息
     *
     * @param ContactInfoIDs 主键串
     */
    @SaCheckPermission("system:invpending:remove")
    @Log(title = "单证受理联系信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ContactInfoIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ContactInfoIDs) {
        return toAjax(ieInvcontactinfopendingService.deleteWithValidByIds(List.of(ContactInfoIDs), true));
    }


    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvContactInfo")
    public R<HashMap<String, Object>> getInvContactInfoByInvoiceNo(@NotNull(message = "主键不能为空")
                                                                       @RequestParam("invsid") Integer invsid) {

        return R.ok(ieInvcontactinfopendingService.getInvContactInfoByUniqueid(invsid));
    }

}
