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
import org.dromara.system.domain.vo.HhywCheckinStockVo;
import org.dromara.system.domain.bo.HhywCheckinStockBo;
import org.dromara.system.service.IHhywCheckinStockService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 入库单辅助
 * 前端访问路由地址为:/system/checkinStock
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/checkinStock")
public class HhywCheckinStockController extends BaseController {

    private final IHhywCheckinStockService hhywCheckinStockService;

    /**
     * 查询入库单辅助列表
     */
    @SaCheckPermission(value = {"system:checkinStock:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywCheckinStockVo> list(HhywCheckinStockBo bo, PageQuery pageQuery) {
        return hhywCheckinStockService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出入库单辅助列表
     */
    @SaCheckPermission("system:checkinStock:export")
    @Log(title = "入库单辅助", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywCheckinStockBo bo, HttpServletResponse response) {
        List<HhywCheckinStockVo> list = hhywCheckinStockService.queryList(bo);
        ExcelUtil.exportExcel(list, "入库单辅助", HhywCheckinStockVo.class, response);
    }

    /**
     * 获取入库单辅助详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:checkinStock:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywCheckinStockVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywCheckinStockService.queryById(pkid));
    }

    /**
     * 新增入库单辅助
     */
    @SaCheckPermission("system:checkinStock:add")
    @Log(title = "入库单辅助", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywCheckinStockBo bo) {
        return toAjax(hhywCheckinStockService.insertByBo(bo));
    }

    /**
     * 修改入库单辅助
     */
    @SaCheckPermission("system:checkinStock:edit")
    @Log(title = "入库单辅助", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywCheckinStockBo bo) {
        return toAjax(hhywCheckinStockService.updateByBo(bo));
    }

    /**
     * 删除入库单辅助
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:checkinStock:remove")
    @Log(title = "入库单辅助", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywCheckinStockService.deleteWithValidByIds(List.of(pkids), true));
    }
}
