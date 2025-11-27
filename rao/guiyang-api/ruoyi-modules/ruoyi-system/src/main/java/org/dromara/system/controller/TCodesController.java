package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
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
import org.dromara.system.domain.bo.TCodesBo;
import org.dromara.system.domain.vo.TCodesVo;
import org.dromara.system.service.ITCodesService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 海关基础数据详情
 * 前端访问路由地址为:/system/codes
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/codes")
public class TCodesController extends BaseController {

    private final ITCodesService tCodesService;

    /**
     * 查询海关基础数据详情列表
     */
    @SaCheckPermission(value = {"system:codes:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<TCodesVo> list(TCodesBo bo, PageQuery pageQuery) {
        return tCodesService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出海关基础数据详情列表
     */
    @SaCheckPermission("system:codes:export")
    @Log(title = "海关基础数据详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TCodesBo bo, HttpServletResponse response) {
        List<TCodesVo> list = tCodesService.queryList(bo);
        ExcelUtil.exportExcel(list, "海关基础数据详情", TCodesVo.class, response);
    }

    /**
     * 获取海关基础数据详情详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:codes:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<TCodesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(tCodesService.queryById(pkid));
    }

    /**
     * 新增海关基础数据详情
     */
    @SaCheckPermission("system:codes:add")
    @Log(title = "海关基础数据详情", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TCodesBo bo) {
        return toAjax(tCodesService.insertByBo(bo));
    }

    /**
     * 修改海关基础数据详情
     */
    @SaCheckPermission("system:codes:edit")
    @Log(title = "海关基础数据详情", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TCodesBo bo) {
        return toAjax(tCodesService.updateByBo(bo));
    }

    /**
     * 删除海关基础数据详情
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:codes:remove")
    @Log(title = "海关基础数据详情", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(tCodesService.deleteWithValidByIds(List.of(pkids), true));
    }



    /**
     * 根据海关基础数据详情编码分类获取海关基础数据详情列表
     */
    @SaCheckPermission(value = {"system:codes:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/map")
    public TableDataInfo<Map<String,String>> getTCodesMap(String codeobj,String searchv ,PageQuery pageQuery) {
        return tCodesService.getTCodesMap(codeobj,searchv, pageQuery);
    }
}
