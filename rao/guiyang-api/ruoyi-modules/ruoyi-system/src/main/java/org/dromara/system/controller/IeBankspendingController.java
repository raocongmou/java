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
import org.dromara.system.domain.vo.IeBankspendingVo;
import org.dromara.system.domain.bo.IeBankspendingBo;
import org.dromara.system.service.IIeBankspendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品准入多银行信息
 * 前端访问路由地址为:/system/bankspending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/bankspending")
public class IeBankspendingController extends BaseController {

    private final IIeBankspendingService ieBankspendingService;

    /**
     * 查询商品准入多银行信息列表
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeBankspendingVo> list(IeBankspendingBo bo, PageQuery pageQuery) {
        return ieBankspendingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品准入多银行信息列表
     */
    @SaCheckPermission("system:vendorspending:export")
    @Log(title = "商品准入多银行信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeBankspendingBo bo, HttpServletResponse response) {
        List<IeBankspendingVo> list = ieBankspendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品准入多银行信息", IeBankspendingVo.class, response);
    }

    /**
     * 获取商品准入多银行信息详细信息
     *
     * @param BandNo 主键
     */
    @SaCheckPermission(value = {"system:vendorspending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{BandNo}")
    public R<IeBankspendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long BandNo) {
        return R.ok(ieBankspendingService.queryById(BandNo));
    }

    /**
     * 新增商品准入多银行信息
     */
    @SaCheckPermission("system:vendorspending:add")
    @Log(title = "商品准入多银行信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeBankspendingBo bo) {
        return toAjax(ieBankspendingService.insertByBo(bo));
    }

    /**
     * 修改商品准入多银行信息
     */
    @SaCheckPermission("system:vendorspending:edit")
    @Log(title = "商品准入多银行信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeBankspendingBo bo) {
        return toAjax(ieBankspendingService.updateByBo(bo));
    }

    /**
     * 删除商品准入多银行信息
     *
     * @param BandNos 主键串
     */
    @SaCheckPermission("system:vendorspending:remove")
    @Log(title = "商品准入多银行信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{BandNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] BandNos) {
        return toAjax(ieBankspendingService.deleteWithValidByIds(List.of(BandNos), true));
    }
}
