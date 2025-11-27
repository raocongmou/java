package org.dromara.system.controller;

import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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
import org.dromara.system.domain.vo.VStatInvinfoVo;
import org.dromara.system.domain.bo.VStatInvinfoBo;
import org.dromara.system.service.IVStatInvinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 开票信息
 * 前端访问路由地址为:/system/VStatInvinfo
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/VStatInvinfo")
public class VStatInvinfoController extends BaseController {

    private final IVStatInvinfoService vStatInvinfoService;

    /**
     * 查询开票信息列表
     */
    @SaCheckPermission(value = {"system:VStatInvinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<VStatInvinfoVo> list(VStatInvinfoBo bo, PageQuery pageQuery) {
        return vStatInvinfoService.queryPageList(bo, pageQuery);
    }


    /**
     *  获取未开票预警
     */
    @SaCheckPermission("system:VStatInvinfo:nokp")
    @GetMapping("/nokplist")
    public TableDataInfo<JSONObject> nokplist(@RequestParam Map<String, Object> bomap, PageQuery pageQuery) {
        JSONObject bo = JSONUtil.parseObj(bomap);
        return vStatInvinfoService.querynokplist(bo, pageQuery);
    }


    /**
     * 导出开票信息列表
     */
    @SaCheckPermission("system:VStatInvinfo:export")
    @Log(title = "开票信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(VStatInvinfoBo bo, HttpServletResponse response) {
        List<VStatInvinfoVo> list = vStatInvinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "开票信息", VStatInvinfoVo.class, response);
    }

    /**
     * 获取开票信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:VStatInvinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<VStatInvinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(vStatInvinfoService.queryById(id));
    }

    /**
     * 新增开票信息
     */
    @SaCheckPermission("system:VStatInvinfo:add")
    @Log(title = "开票信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody VStatInvinfoBo bo) {
        return toAjax(vStatInvinfoService.insertByBo(bo));
    }

    /**
     * 修改开票信息
     */
    @SaCheckPermission("system:VStatInvinfo:edit")
    @Log(title = "开票信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody VStatInvinfoBo bo) {
        return toAjax(vStatInvinfoService.updateByBo(bo));
    }

    /**
     * 删除开票信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:VStatInvinfo:remove")
    @Log(title = "开票信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(vStatInvinfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
