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
import org.dromara.system.domain.vo.IeProducttaxrateVo;
import org.dromara.system.domain.bo.IeProducttaxrateBo;
import org.dromara.system.service.IIeProducttaxrateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品库税率表
 * 前端访问路由地址为:/system/producttaxrate
 *
 * @author Xsx
 * @date 2025-08-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/producttaxrate")
public class IeProducttaxrateController extends BaseController {

    private final IIeProducttaxrateService ieProducttaxrateService;

    /**
     * 查询商品库税率表列表
     */
    @SaCheckPermission(value = {"system:ProductS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeProducttaxrateVo> list(IeProducttaxrateBo bo, PageQuery pageQuery) {
        return ieProducttaxrateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品库税率表列表
     */
    @SaCheckPermission("system:ProductS:export")
    @Log(title = "商品库税率表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeProducttaxrateBo bo, HttpServletResponse response) {
        List<IeProducttaxrateVo> list = ieProducttaxrateService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品库税率表", IeProducttaxrateVo.class, response);
    }

    /**
     * 获取商品库税率表详细信息
     *
     * @param pdtrid 主键
     */
    @SaCheckPermission(value = {"system:ProductS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pdtrid}")
    public R<IeProducttaxrateVo> getInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable Long pdtrid) {
        return R.ok(ieProducttaxrateService.queryById(pdtrid));
    }

    /**
     * 新增商品库税率表
     */
    @SaCheckPermission("system:ProductS:add")
    @Log(title = "商品库税率表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeProducttaxrateBo bo) {
        return toAjax(ieProducttaxrateService.insertByBo(bo));
    }

    /**
     * 修改商品库税率表
     */
    @SaCheckPermission("system:ProductS:edit")
    @Log(title = "商品库税率表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeProducttaxrateBo bo) {
        return toAjax(ieProducttaxrateService.updateByBo(bo));
    }

    /**
     * 删除商品库税率表
     *
     * @param pdtrids 主键串
     */
    @SaCheckPermission("system:ProductS:remove")
    @Log(title = "商品库税率表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pdtrids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pdtrids) {
        return toAjax(ieProducttaxrateService.deleteWithValidByIds(List.of(pdtrids), true));
    }
}
