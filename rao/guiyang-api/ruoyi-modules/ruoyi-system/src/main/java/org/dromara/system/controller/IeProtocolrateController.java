package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.bo.IeProtocolrateBo;
import org.dromara.system.domain.vo.IeProtocolrateVo;
import org.dromara.system.service.IIeProtocolrateService;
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
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 出口协议明细表
 * 前端访问路由地址为:/system/protocolRate
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/protocolRate")
public class IeProtocolrateController extends BaseController {

    private final IIeProtocolrateService ieProtocolrateService;

    /**
     * 查询出口协议明细表列表
     */
    @SaCheckPermission(value = {"system:protocolLoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeProtocolrateVo> list(IeProtocolrateBo bo, PageQuery pageQuery) {
        return ieProtocolrateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出出口协议明细表列表
     */
    @SaCheckPermission("system:protocolLoc:export")
    @Log(title = "出口协议明细表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeProtocolrateBo bo, HttpServletResponse response) {
        List<IeProtocolrateVo> list = ieProtocolrateService.queryList(bo);
        ExcelUtil.exportExcel(list, "出口协议明细表", IeProtocolrateVo.class, response);
    }

    /**
     * 获取出口协议明细表详细信息
     *
     * @param ProRateid 主键
     */
    @SaCheckPermission(value = {"system:protocolLoc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ProRateid}")
    public R<IeProtocolrateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long ProRateid) {
        return R.ok(ieProtocolrateService.queryById(ProRateid));
    }

    /**
     * 新增出口协议明细表
     */
    @SaCheckPermission("system:protocolLoc:add")
    @Log(title = "出口协议明细表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeProtocolrateBo bo) {
        return toAjax(ieProtocolrateService.insertByBo(bo));
    }

    /**
     * 修改出口协议明细表
     */
    @SaCheckPermission("system:protocolLoc:edit")
    @Log(title = "出口协议明细表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeProtocolrateBo bo) {
        return toAjax(ieProtocolrateService.updateByBo(bo));
    }

    /**
     * 删除出口协议明细表
     *
     * @param ProRateids 主键串
     */
    @SaCheckPermission("system:protocolLoc:remove")
    @Log(title = "出口协议明细表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ProRateids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ProRateids) {
        return toAjax(ieProtocolrateService.deleteWithValidByIds(List.of(ProRateids), true));
    }
}
