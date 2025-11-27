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
import org.dromara.system.domain.vo.PubCountryxVo;
import org.dromara.system.domain.bo.PubCountryxBo;
import org.dromara.system.service.IPubCountryxService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国家地区
 * 前端访问路由地址为:/system/CountryX
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/CountryX")
public class PubCountryxController extends BaseController {

    private final IPubCountryxService pubCountryxService;

    /**
     * 查询国家地区列表
     */
    @SaCheckPermission(value = {"system:CountryX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<PubCountryxVo> list(PubCountryxBo bo, PageQuery pageQuery) {
        return pubCountryxService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国家地区列表
     */
    @SaCheckPermission("system:CountryX:export")
    @Log(title = "国家地区", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubCountryxBo bo, HttpServletResponse response) {
        List<PubCountryxVo> list = pubCountryxService.queryList(bo);
        ExcelUtil.exportExcel(list, "国家地区", PubCountryxVo.class, response);
    }

    /**
     * 获取国家地区详细信息
     *
     * @param CountryID 主键
     */
    @SaCheckPermission(value = {"system:CountryX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{CountryID}")
    public R<PubCountryxVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long CountryID) {
        return R.ok(pubCountryxService.queryById(CountryID));
    }

    /**
     * 新增国家地区
     */
    @SaCheckPermission("system:CountryX:add")
    @Log(title = "国家地区", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubCountryxBo bo) {
        return toAjax(pubCountryxService.insertByBo(bo));
    }

    /**
     * 修改国家地区
     */
    @SaCheckPermission("system:CountryX:edit")
    @Log(title = "国家地区", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubCountryxBo bo) {
        return toAjax(pubCountryxService.updateByBo(bo));
    }

    /**
     * 删除国家地区
     *
     * @param CountryIDs 主键串
     */
    @SaCheckPermission("system:CountryX:remove")
    @Log(title = "国家地区", businessType = BusinessType.DELETE)
    @DeleteMapping("/{CountryIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] CountryIDs) {
        return toAjax(pubCountryxService.deleteWithValidByIds(List.of(CountryIDs), true));
    }
}
