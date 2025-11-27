package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.system.service.IHhywWarehousesService;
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
import org.dromara.system.domain.vo.HhywWarehouseInventoryVo;
import org.dromara.system.domain.bo.HhywWarehouseInventoryBo;
import org.dromara.system.service.IHhywWarehouseInventoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 库存账查询
 * 前端访问路由地址为:/system/warehouseInventory
 *
 * @author Xsx
 * @date 2025-09-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouseInventory")
public class HhywWarehouseInventoryController extends BaseController {

    private final IHhywWarehouseInventoryService hhywWarehouseInventoryService;
    private final IHhywWarehousesService hhywWarehousesService;

    /**
     * 查询库存账查询信息列表
     */
    @SaCheckPermission(value = {"system:warehouseInventory:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywWarehouseInventoryVo> list(HhywWarehouseInventoryBo bo, PageQuery pageQuery) {

        TableDataInfo<HhywWarehouseInventoryVo> res =hhywWarehouseInventoryService.getInventoryList(bo, pageQuery);
        return res;
    }

    /**
     * 导出入库单库存信息列表
     */
    @SaCheckPermission("system:warehouseInventory:export")
    @Log(title = "入库单库存信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywWarehouseInventoryBo bo, HttpServletResponse response) {
        List<HhywWarehouseInventoryVo> list = hhywWarehouseInventoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "入库单库存信息", HhywWarehouseInventoryVo.class, response);
    }

    /**
     * 获取入库单库存信息详细信息
     *
     * @param WareHsId 主键
     */
    @SaCheckPermission(value = {"system:warehouseInventory:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{WareHsId}")
    public List<HhywWarehouseInventoryVo>  getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long WareHsId) {
        return hhywWarehouseInventoryService.queryByWareHsId(WareHsId);
    }

    /**
     * 新增入库单库存信息
     */
    @SaCheckPermission("system:warehouseInventory:add")
    @Log(title = "入库单库存信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywWarehouseInventoryBo bo) {
        return toAjax(hhywWarehouseInventoryService.insertByBo(bo));
    }

    /**
     * 修改入库单库存信息
     */
    @SaCheckPermission("system:warehouseInventory:edit")
    @Log(title = "入库单库存信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywWarehouseInventoryBo bo) {
        return toAjax(hhywWarehouseInventoryService.updateByBo(bo));
    }

    /**
     * 删除入库单库存信息
     *
     * @param WareHsNos 主键串
     */
    @SaCheckPermission("system:warehouseInventory:remove")
    @Log(title = "入库单库存信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{WareHsNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] WareHsNos) {
        return toAjax(hhywWarehouseInventoryService.deleteWithValidByIds(List.of(WareHsNos), true));
    }
}
