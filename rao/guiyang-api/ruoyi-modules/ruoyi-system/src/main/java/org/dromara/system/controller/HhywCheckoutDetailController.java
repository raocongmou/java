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
import org.dromara.system.domain.vo.HhywCheckoutDetailVo;
import org.dromara.system.domain.bo.HhywCheckoutDetailBo;
import org.dromara.system.service.IHhywCheckoutDetailService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 出库单辅助
 * 前端访问路由地址为:/system/checkoutDetail
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/checkoutDetail")
public class HhywCheckoutDetailController extends BaseController {

    private final IHhywCheckoutDetailService hhywCheckoutDetailService;

    /**
     * 查询出库单辅助列表
     */
    @SaCheckPermission("system:checkoutDetail:list")
    @GetMapping("/list")
    public TableDataInfo<HhywCheckoutDetailVo> list(HhywCheckoutDetailBo bo, PageQuery pageQuery) {
        return hhywCheckoutDetailService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出出库单辅助列表
     */
    @SaCheckPermission("system:checkoutDetail:export")
    @Log(title = "出库单辅助", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywCheckoutDetailBo bo, HttpServletResponse response) {
        List<HhywCheckoutDetailVo> list = hhywCheckoutDetailService.queryList(bo);
        ExcelUtil.exportExcel(list, "出库单辅助", HhywCheckoutDetailVo.class, response);
    }

    /**
     * 获取出库单辅助详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:checkoutDetail:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywCheckoutDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywCheckoutDetailService.queryById(pkid));
    }

    /**
     * 新增出库单辅助
     */
    @SaCheckPermission("system:checkoutDetail:add")
    @Log(title = "出库单辅助", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywCheckoutDetailBo bo) {
        return toAjax(hhywCheckoutDetailService.insertByBo(bo));
    }

    /**
     * 修改出库单辅助
     */
    @SaCheckPermission("system:checkoutDetail:edit")
    @Log(title = "出库单辅助", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywCheckoutDetailBo bo) {
        return toAjax(hhywCheckoutDetailService.updateByBo(bo));
    }

    /**
     * 删除出库单辅助
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:checkoutDetail:remove")
    @Log(title = "出库单辅助", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywCheckoutDetailService.deleteWithValidByIds(List.of(pkids), true));
    }
}
