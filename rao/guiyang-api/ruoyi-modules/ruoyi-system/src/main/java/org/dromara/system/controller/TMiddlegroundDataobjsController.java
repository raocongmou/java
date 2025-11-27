package org.dromara.system.controller;

import java.util.List;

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
import org.dromara.system.domain.vo.TMiddlegroundDataobjsVo;
import org.dromara.system.domain.bo.TMiddlegroundDataobjsBo;
import org.dromara.system.service.ITMiddlegroundDataobjsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 控制台基础数据分类
 * 前端访问路由地址为:/system/middlegroundDataobjs
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/middlegroundDataobjs")
public class TMiddlegroundDataobjsController extends BaseController {

    private final ITMiddlegroundDataobjsService tMiddlegroundDataobjsService;

    /**
     * 查询控制台基础数据分类列表
     */
//    @SaCheckPermission("system:middlegroundDataobjs:list")
    @GetMapping("/list")
    public TableDataInfo<TMiddlegroundDataobjsVo> list(TMiddlegroundDataobjsBo bo, PageQuery pageQuery) {
        return tMiddlegroundDataobjsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出控制台基础数据分类列表
     */
//    @SaCheckPermission("system:middlegroundDataobjs:export")
    @Log(title = "控制台基础数据分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TMiddlegroundDataobjsBo bo, HttpServletResponse response) {
        List<TMiddlegroundDataobjsVo> list = tMiddlegroundDataobjsService.queryList(bo);
        ExcelUtil.exportExcel(list, "控制台基础数据分类", TMiddlegroundDataobjsVo.class, response);
    }

    /**
     * 获取控制台基础数据分类详细信息
     *
     * @param pkid 主键
     */
//    @SaCheckPermission(value = {"system:middlegroundDataobjs:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<TMiddlegroundDataobjsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(tMiddlegroundDataobjsService.queryById(pkid));
    }

    /**
     * 新增控制台基础数据分类
     */
//    @SaCheckPermission("system:middlegroundDataobjs:add")
    @Log(title = "控制台基础数据分类", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TMiddlegroundDataobjsBo bo) {
        return toAjax(tMiddlegroundDataobjsService.insertByBo(bo));
    }

    /**
     * 修改控制台基础数据分类
     */
//    @SaCheckPermission("system:middlegroundDataobjs:edit")
    @Log(title = "控制台基础数据分类", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TMiddlegroundDataobjsBo bo) {
        return toAjax(tMiddlegroundDataobjsService.updateByBo(bo));
    }

    /**
     * 删除控制台基础数据分类
     *
     * @param pkids 主键串
     */
//    @SaCheckPermission("system:middlegroundDataobjs:remove")
    @Log(title = "控制台基础数据分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(tMiddlegroundDataobjsService.deleteWithValidByIds(List.of(pkids), true));
    }
}
