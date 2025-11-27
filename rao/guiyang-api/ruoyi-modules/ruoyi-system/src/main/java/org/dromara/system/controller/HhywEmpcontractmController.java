package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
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
import org.dromara.system.domain.vo.HhywEmpcontractmVo;
import org.dromara.system.domain.bo.HhywEmpcontractmBo;
import org.dromara.system.service.IHhywEmpcontractmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口订单受理商品明细
 * 前端访问路由地址为:/system/empcontractm
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/empcontractm")
public class HhywEmpcontractmController extends BaseController {

    private final IHhywEmpcontractmService hhywEmpcontractmService;

    /**
     * 查询进口订单受理商品明细列表
     */
    @SaCheckPermission(value = {"system:empcontractsaccept:list","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywEmpcontractmVo> list(HhywEmpcontractmBo bo, PageQuery pageQuery) {
        return hhywEmpcontractmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出进口订单受理商品明细列表
     */
    @SaCheckPermission("system:empcontractsaccept:export")
    @Log(title = "进口订单受理商品明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywEmpcontractmBo bo, HttpServletResponse response) {
        List<HhywEmpcontractmVo> list = hhywEmpcontractmService.queryList(bo);
        ExcelUtil.exportExcel(list, "进口订单受理商品明细", HhywEmpcontractmVo.class, response);
    }

    /**
     * 获取进口订单受理商品明细详细信息
     *
     * @param empordermId 主键
     */
    @SaCheckPermission(value = {"system:empcontractsaccept:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{empordermId}")
    public R<HhywEmpcontractmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long empordermId) {
        return R.ok(hhywEmpcontractmService.queryById(empordermId));
    }

    /**
     * 新增进口订单受理商品明细
     */
    @SaCheckPermission("system:empcontractsaccept:add")
    @Log(title = "进口订单受理商品明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywEmpcontractmBo bo) {
        return toAjax(hhywEmpcontractmService.insertByBo(bo));
    }

    /**
     * 修改进口订单受理商品明细
     */
    @SaCheckPermission("system:empcontractsaccept:edit")
    @Log(title = "进口订单受理商品明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywEmpcontractmBo bo) {
        return toAjax(hhywEmpcontractmService.updateByBo(bo));
    }

    /**
     * 删除进口订单受理商品明细
     *
     * @param empordermids 主键串
     */
    @SaCheckPermission("system:empcontractsaccept:remove")
    @Log(title = "进口订单受理商品明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{empordermids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] empordermids) {
        return toAjax(hhywEmpcontractmService.deleteWithValidByIds(List.of(empordermids), true));
    }

    /**
     * 获取商品明细详细信息
     *
     * @param empordermids 主键
     */
    @SaCheckPermission(value = {"system:empcontractsaccept:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDetail/{empordermids}")
    public TableDataInfo<HhywEmpcontractmVo> getDetailByImpordersid(@NotNull(message = "主键不能为空")
                                                                    @PathVariable Long empordermids) {
        List<HhywEmpcontractmVo> list = hhywEmpcontractmService.getDetailByImpordersid(empordermids);
        return TableDataInfo.build(list);
    }

}
