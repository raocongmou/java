package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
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
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.bo.HhywImpcontractmBo;
import org.dromara.system.service.IHhywImpcontractmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品明细
 * 前端访问路由地址为:/system/impcontractm
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impcontractm")
public class HhywImpcontractmController extends BaseController {

    private final IHhywImpcontractmService hhywImpcontractmService;

    /**
     * 查询商品明细列表
     */
    @SaCheckPermission(value = {"system:impcontracts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywImpcontractmVo> list(HhywImpcontractmBo bo, PageQuery pageQuery) {
        return hhywImpcontractmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品明细列表
     */
    @SaCheckPermission("system:impcontracts:export")
    @Log(title = "商品明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpcontractmBo bo, HttpServletResponse response) {
        List<HhywImpcontractmVo> list = hhywImpcontractmService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品明细", HhywImpcontractmVo.class, response);
    }

    /**
     * 获取商品明细详细信息
     *
     * @param ordermid 主键
     */
    @SaCheckPermission(value = {"system:impcontracts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ordermid}")
    public R<HhywImpcontractmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long ordermid) {
//        return R.ok(hhywImpcontractmService.queryById(ordermid));
        HhywImpcontractmVo vo = hhywImpcontractmService.selectDetail(ordermid); // 获取原始数据
        HhywImpcontractmVo bean = BeanUtil.toBean(vo, HhywImpcontractmVo.class);
        return R.ok(bean);
    }

    /**
     * 获取商品明细详细信息
     *
     * @param impordersid 主键
     */
    @SaCheckPermission(value = {"system:impcontracts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDetail/{impordersid}")
    public TableDataInfo<HhywImpcontractmVo> getDetailByImpordersid(@NotNull(message = "主键不能为空")
                                         @PathVariable Long impordersid, PageQuery pageQuery) {
        Page<HhywImpcontractmVo> page = hhywImpcontractmService.getDetailByImpordersid(pageQuery.build(), impordersid);
        return TableDataInfo.build(page);
    }


    /**
     * 新增商品明细
     */
    @SaCheckPermission("system:impcontracts:add")
    @Log(title = "商品明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpcontractmBo bo) {
        return toAjax(hhywImpcontractmService.insertByBo(bo));
    }

    /**
     * 修改商品明细
     */
    @SaCheckPermission("system:impcontracts:edit")
    @Log(title = "商品明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpcontractmBo bo) {
        return toAjax(hhywImpcontractmService.updateByBo(bo));
    }

    /**
     * 删除商品明细
     *
     * @param ordermids 主键串
     */
    @SaCheckPermission("system:impcontracts:remove")
    @Log(title = "商品明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ordermids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ordermids) {
        return toAjax(hhywImpcontractmService.deleteWithValidByIds(List.of(ordermids), true));
    }
}
