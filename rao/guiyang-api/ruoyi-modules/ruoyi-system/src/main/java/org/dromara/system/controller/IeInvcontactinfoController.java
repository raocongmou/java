package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IeInvcontactinfoBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.dromara.system.service.IIeInvcontactinfoService;
import org.dromara.system.tools.CommTools;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * 单证联系信息
 * 前端访问路由地址为:/system/InvContactInfo
 *
 * @author Xsx
 * @date 2025-01-07
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/InvContactInfo")
public class IeInvcontactinfoController extends BaseController {

    private final IIeInvcontactinfoService ieInvcontactinfoService;

    /**
     * 查询单证联系信息列表
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvcontactinfoVo> list(IeInvcontactinfoBo bo, PageQuery pageQuery) {
        return ieInvcontactinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出单证联系信息列表
     */
    @SaCheckPermission("system:INVOICES:export")
    @Log(title = "单证联系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvcontactinfoBo bo, HttpServletResponse response) {
        List<IeInvcontactinfoVo> list = ieInvcontactinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "单证联系信息", IeInvcontactinfoVo.class, response);
    }

    /**
     * 获取单证联系信息详细信息
     *
     * @param ContactInfoID 主键
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/ContactInfo/{ContactInfoID}")
    public R<IeInvcontactinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("ContactInfoID") Long ContactInfoID) {
        return R.ok(ieInvcontactinfoService.queryById(ContactInfoID));
    }

    /**
     * 新增单证联系信息
     */
    @SaCheckPermission("system:INVOICES:add")
    @Log(title = "单证联系信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeInvcontactinfoBo bo) {
        return toAjax(ieInvcontactinfoService.insertByBo(bo));
    }

    /**
     * 修改单证联系信息
     */
    @SaCheckPermission("system:INVOICES:edit")
    @Log(title = "单证联系信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeInvcontactinfoBo bo) {
        return toAjax(ieInvcontactinfoService.updateByBo(bo));
    }

    /**
     * 删除单证联系信息
     *
     * @param ContactInfoIDs 主键串
     */
    @SaCheckPermission("system:INVOICES:remove")
    @Log(title = "单证联系信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ContactInfoIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ContactInfoIDs) {
        return toAjax(ieInvcontactinfoService.deleteWithValidByIds(List.of(ContactInfoIDs), true));
    }

    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvContactInfo")
    public R<HashMap<String, Object>> getInvContactInfoByInvoiceNo(@NotEmpty(message = "主键不能为空")
                                                                  @RequestParam("InvoiceNo") String InvoiceNo) {

        return R.ok(ieInvcontactinfoService.getInvContactInfoByInvoiceNo(InvoiceNo));
    }

    /**
     * 获取默认公司信息
     *
     * @return
     */
    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDefContactInfo")
    public R<IeCmpytinfotVo> getDefContactInfo() {
        return R.ok(CommTools.clearStrBlankone(ieInvcontactinfoService.getDefContactInfo()));
    }






}
