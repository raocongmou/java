package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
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
import org.dromara.system.domain.bo.IeProtocollocBo;
import org.dromara.system.domain.vo.IeProtocollocExcelVo;
import org.dromara.system.domain.vo.IeProtocollocVo;
import org.dromara.system.service.IIeProtocollocService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 出口协议
 * 前端访问路由地址为:/system/protocolLoc
 *
 * @author renke
 * @date 2025-01-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/protocolLoc")
public class IeProtocollocController extends BaseController {

    private final IIeProtocollocService ieProtocollocService;

    /**
     * 查询出口协议列表
     */
    @SaCheckPermission(value = {"system:protocolLoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeProtocollocVo> list(IeProtocollocBo bo, PageQuery pageQuery) {
        return ieProtocollocService.queryPageList(bo, pageQuery, true);
    }

    /**
     * 查询出口协议列表(结算员)
     */
    @SaCheckPermission("system:protocolLoc:listjs")
    @GetMapping("/listjs")
    public TableDataInfo<IeProtocollocVo> listjs(IeProtocollocBo bo, PageQuery pageQuery) {
        return ieProtocollocService.queryPageList(bo, pageQuery, false);
    }

    /**
     * 导出出口协议列表
     */
    @SaCheckPermission("system:protocolLoc:export")
    @Log(title = "出口协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeProtocollocBo bo, HttpServletResponse response) {
        List<IeProtocollocExcelVo> list = ieProtocollocService.queryList(bo);
        ExcelUtil.exportExcel(list, "出口协议查询", IeProtocollocExcelVo.class, response);
    }

    /**
     * 获取出口协议详细信息
     *
     * @param protocolID 主键
     */
    @SaCheckPermission(value = {"system:protocolLoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{protocolID}")
    public R<IeProtocollocVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long protocolID) {
        return R.ok(ieProtocollocService.queryById(protocolID));
    }

    /**
     * 新增出口协议
     */
    @SaCheckPermission("system:protocolLoc:add")
    @Log(title = "出口协议", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody JSONObject param) {
        return R.ok(ieProtocollocService.insertByBo(param));
    }

    /**
     * 修改出口协议
     */
    @SaCheckPermission("system:protocolLoc:edit")
    @Log(title = "出口协议", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody JSONObject param) {
        return toAjax(ieProtocollocService.updateByBo(param));
    }

    /**
     * 删除出口协议
     *
     * @param protocolIDs 主键串
     */
    @SaCheckPermission("system:protocolLoc:remove")
    @Log(title = "出口协议", businessType = BusinessType.DELETE)
    @DeleteMapping("/{protocolIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] protocolIDs) {
        return toAjax(ieProtocollocService.deleteWithValidByIds(List.of(protocolIDs), true));
    }
}
