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
import org.dromara.system.domain.vo.PubCityxVo;
import org.dromara.system.domain.bo.PubCityxBo;
import org.dromara.system.service.IPubCityxService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 城市信息
 * 前端访问路由地址为:/system/CityX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/CityX")
public class PubCityxController extends BaseController {

    private final IPubCityxService pubCityxService;

    /**
     * 查询城市信息列表
     */
    @SaCheckPermission(value = {"system:CityX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<PubCityxVo> list(PubCityxBo bo, PageQuery pageQuery) {
        return pubCityxService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出城市信息列表
//     */
//    @SaCheckPermission("system:CityX:export")
//    @Log(title = "城市信息", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(PubCityxBo bo, HttpServletResponse response) {
//        List<PubCityxVo> list = pubCityxService.queryList(bo);
//        ExcelUtil.exportExcel(list, "城市信息", PubCityxVo.class, response);
//    }

    /**
     * 获取城市信息详细信息
     *
     * @param CityID 主键
     */
    @SaCheckPermission(value = {"system:CityX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{CityID}")
    public R<PubCityxVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long CityID) {
        return R.ok(pubCityxService.queryById(CityID));
    }

//    /**
//     * 新增城市信息
//     */
//    @SaCheckPermission("system:CityX:add")
//    @Log(title = "城市信息", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubCityxBo bo) {
//        return toAjax(pubCityxService.insertByBo(bo));
//    }
//
//    /**
//     * 修改城市信息
//     */
//    @SaCheckPermission("system:CityX:edit")
//    @Log(title = "城市信息", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubCityxBo bo) {
//        return toAjax(pubCityxService.updateByBo(bo));
//    }
//
//    /**
//     * 删除城市信息
//     *
//     * @param CityIDs 主键串
//     */
//    @SaCheckPermission("system:CityX:remove")
//    @Log(title = "城市信息", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{CityIDs}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] CityIDs) {
//        return toAjax(pubCityxService.deleteWithValidByIds(List.of(CityIDs), true));
//    }
}
