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
import org.dromara.system.domain.vo.PubCityxNewVo;
import org.dromara.system.domain.bo.PubCityxNewBo;
import org.dromara.system.service.IPubCityxNewService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内市名称
 * 前端访问路由地址为:/system/cityxNew
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/cityxNew")
public class PubCityxNewController extends BaseController {

    private final IPubCityxNewService pubCityxNewService;

    /**
     * 查询国内市名称列表
     */
    @SaCheckPermission("system:cityxNew:list")
    @GetMapping("/list")
    public TableDataInfo<PubCityxNewVo> list(PubCityxNewBo bo, PageQuery pageQuery) {
        return pubCityxNewService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内市名称列表
     */
    @SaCheckPermission("system:cityxNew:export")
    @Log(title = "国内市名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubCityxNewBo bo, HttpServletResponse response) {
        List<PubCityxNewVo> list = pubCityxNewService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内市名称", PubCityxNewVo.class, response);
    }

    /**
     * 获取国内市名称详细信息
     *
     * @param CityID 主键
     */
    @SaCheckPermission(value = {"system:cityxNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{CityID}")
    public R<PubCityxNewVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long CityID) {
        return R.ok(pubCityxNewService.queryById(CityID));
    }

    /**
     * 新增国内市名称
     */
    @SaCheckPermission("system:cityxNew:add")
    @Log(title = "国内市名称", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubCityxNewBo bo) {
        return toAjax(pubCityxNewService.insertByBo(bo));
    }

    /**
     * 修改国内市名称
     */
    @SaCheckPermission("system:cityxNew:edit")
    @Log(title = "国内市名称", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubCityxNewBo bo) {
        return toAjax(pubCityxNewService.updateByBo(bo));
    }

    /**
     * 删除国内市名称
     *
     * @param CityIDs 主键串
     */
    @SaCheckPermission("system:cityxNew:remove")
    @Log(title = "国内市名称", businessType = BusinessType.DELETE)
    @DeleteMapping("/{CityIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] CityIDs) {
        return toAjax(pubCityxNewService.deleteWithValidByIds(List.of(CityIDs), true));
    }
}
