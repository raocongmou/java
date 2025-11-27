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
import org.dromara.system.domain.bo.CrmRecordContactBo;
import org.dromara.system.domain.vo.CrmRecordContactVo;
import org.dromara.system.service.ICrmRecordContactService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 跟进记录
 * 前端访问路由地址为:/system/recordContact
 *
 * @author LionLi
 * @date 2025-08-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/recordContact")
public class CrmRecordContactController extends BaseController {

    private final ICrmRecordContactService crmRecordContactService;

    /**
     * 查询跟进记录列表
     */
    @SaCheckPermission("system:recordContact:list")
    @GetMapping("/list")
    public TableDataInfo<CrmRecordContactVo> list(CrmRecordContactBo bo, PageQuery pageQuery) {
        return crmRecordContactService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出跟进记录列表
     */
    @SaCheckPermission("system:recordContact:export")
    @Log(title = "跟进记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CrmRecordContactBo bo, HttpServletResponse response) {
        List<CrmRecordContactVo> list = crmRecordContactService.queryList(bo);
        ExcelUtil.exportExcel(list, "跟进记录", CrmRecordContactVo.class, response);
    }

    /**
     * 获取跟进记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:recordContact:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<CrmRecordContactVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(crmRecordContactService.queryById(id));
    }

    /**
     * 根据私海客户获取跟进记录详细信息
     *
     * @param id 主键
     */
    @GetMapping("/getItem/{id}/{recordType}")
    public R<List<CrmRecordContactVo>> getItem(@NotNull(message = "主键不能为空")
                                         @PathVariable Long id, @PathVariable Long recordType) {
        return R.ok(crmRecordContactService.getItem(id, recordType));
    }

    /**
     * 新增跟进记录
     */
    //@SaCheckPermission("system:recordContact:add")
    @Log(title = "跟进记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CrmRecordContactBo bo) {
        return toAjax(crmRecordContactService.insertByBo(bo));
    }

    /**
     * 修改跟进记录
     */
    //@SaCheckPermission("system:recordContact:edit")
    @Log(title = "跟进记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CrmRecordContactBo bo) {
        return toAjax(crmRecordContactService.updateByBo(bo));
    }

    /**
     * 删除跟进记录
     *
     * @param ids 主键串
     */
    //@SaCheckPermission("system:recordContact:remove")
    @Log(title = "跟进记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        crmRecordContactService.deleteWithValidByIds(List.of(ids), true);
        return R.ok();
    }
}
