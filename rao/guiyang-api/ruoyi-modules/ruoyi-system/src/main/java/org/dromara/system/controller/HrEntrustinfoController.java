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
import org.dromara.system.domain.vo.HrEntrustinfoVo;
import org.dromara.system.domain.bo.HrEntrustinfoBo;
import org.dromara.system.service.IHrEntrustinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 合作方基本信息
 * 前端访问路由地址为:/system/entrustinfo
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/entrustinfo")
public class HrEntrustinfoController extends BaseController {

    private final IHrEntrustinfoService hrEntrustinfoService;

    /**
     * 查询合作方基本信息列表
     */
    @SaCheckPermission(value = {"system:entrustinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HrEntrustinfoVo> list(HrEntrustinfoBo bo, PageQuery pageQuery) {
        return hrEntrustinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合作方基本信息列表
     */
    @SaCheckPermission("system:entrustinfo:export")
    @Log(title = "合作方基本信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HrEntrustinfoBo bo, HttpServletResponse response) {
        List<HrEntrustinfoVo> list = hrEntrustinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "合作方基本信息", HrEntrustinfoVo.class, response);
    }

    /**
     * 获取合作方基本信息详细信息
     *
     * @param sid 主键
     */
    @SaCheckPermission(value = {"system:entrustinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{sid}")
    public R<HrEntrustinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long sid) {
        return R.ok(hrEntrustinfoService.queryById(sid));
    }

    /**
     * 新增合作方基本信息
     */
    @SaCheckPermission("system:entrustinfo:add")
    @Log(title = "合作方基本信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HrEntrustinfoBo bo) {
        return toAjax(hrEntrustinfoService.insertByBo(bo));
    }

    /**
     * 修改合作方基本信息
     */
    @SaCheckPermission("system:entrustinfo:edit")
    @Log(title = "合作方基本信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HrEntrustinfoBo bo) {
        return toAjax(hrEntrustinfoService.updateByBo(bo));
    }

    /**
     * 删除合作方基本信息
     *
     * @param sids 主键串
     */
    @SaCheckPermission("system:entrustinfo:remove")
    @Log(title = "合作方基本信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{sids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] sids) {
        return toAjax(hrEntrustinfoService.deleteWithValidByIds(List.of(sids), true));
    }
}
