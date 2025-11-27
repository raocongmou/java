package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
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
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.vo.HhywWarehousemVo;
import org.dromara.system.service.IHhywWarehousemService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 创建仓库商品
 * 前端访问路由地址为:/system/warehousem
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/warehousemout")
public class HhywWarehousemoutController extends BaseController {

    private final IHhywWarehousemService hhywWarehousemService;

    /**
     * 查询创建仓库商品列表
     */
    @SaCheckPermission(value = {"system:warehousesout:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywWarehousemVo> list(HhywWarehousemBo bo, PageQuery pageQuery) {
        return hhywWarehousemService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出创建仓库商品列表
     */
    @SaCheckPermission("system:warehousesout:export")
    @Log(title = "创建仓库商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywWarehousemBo bo, HttpServletResponse response) {
        List<HhywWarehousemVo> list = hhywWarehousemService.queryList(bo);
        ExcelUtil.exportExcel(list, "创建仓库商品", HhywWarehousemVo.class, response);
    }

    /**
     * 获取创建仓库商品详细信息
     *
     * @param WareHsMId 主键
     */
    @SaCheckPermission(value = {"system:warehousesout:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{WareHsMId}")
    public R<HhywWarehousemVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long WareHsMId) {
//        return R.ok(hhywWarehousemService.queryById(WareHsMId));
        HhywWarehousemVo vo = hhywWarehousemService.selectDetail(WareHsMId); // 获取原始数据
        HhywWarehousemVo bean = BeanUtil.toBean(vo, HhywWarehousemVo.class);
        return R.ok(bean);
    }

    /**
     * 获取商品明细详细信息
     *
     * @param WareHsId 主键
     */
    @SaCheckPermission(value = {"system:warehousesout:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDetail/{WareHsId}")
    public R<List<HhywWarehousemVo>> getDetailByImpordersid(@NotNull(message = "主键不能为空")
                                                              @PathVariable Long WareHsId) {
        List<HhywWarehousemVo> vo = hhywWarehousemService.getDetailByImpordersid2(WareHsId); // 获取原始数据
        return R.ok(vo);
    }



    /**
     * 新增创建仓库商品
     */
    @SaCheckPermission("system:warehousesout:add")
    @Log(title = "创建仓库商品", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywWarehousemBo bo) {
        return toAjax(hhywWarehousemService.insertByBo(bo));
    }

    /**
     * 修改创建仓库商品
     */
    @SaCheckPermission("system:warehousesout:edit")
    @Log(title = "创建仓库商品", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywWarehousemBo bo) {
        return toAjax(hhywWarehousemService.updateByBo(bo));
    }

    /**
     * 删除创建仓库商品
     *
     * @param WareHsMIds 主键串
     */
    @SaCheckPermission("system:warehousesout:remove")
    @Log(title = "创建仓库商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{WareHsMIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] WareHsMIds) {
        return toAjax(hhywWarehousemService.deleteWithValidByIds(List.of(WareHsMIds), true));
    }
}
