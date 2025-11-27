package org.dromara.system.controller;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
import org.dromara.system.domain.vo.IeJesuanSetVo;
import org.dromara.system.domain.bo.IeJesuanSetBo;
import org.dromara.system.service.IIeJesuanSetService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 出口结算单收汇信息
 * 前端访问路由地址为:/system/jesuanSet
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/jesuanSet")
public class IeJesuanSetController extends BaseController {

    private final IIeJesuanSetService ieJesuanSetService;

    /**
     * 查询出口结算单收汇信息列表
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeJesuanSetVo> list(IeJesuanSetBo bo, PageQuery pageQuery) {
        return ieJesuanSetService.queryPageList(bo, pageQuery);
    }


    /**
     * 添加收汇信息的选择列表
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/shsdlistforadd")
    public TableDataInfo<HashMap<String, Object>> shsdlist(PageQuery pageQuery, @RequestParam Map<String, Object> map) {
        return ieJesuanSetService.shsdlistforadd(pageQuery,map);
    }

    /**
     * 获取收汇信息列表
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/shouhuixinxi")
    public TableDataInfo<LinkedHashMap<String, Object>> shouhuixinxi(IeJesuanSetBo bo, PageQuery pageQuery) {
        return ieJesuanSetService.shouhuixinxi(bo, pageQuery);
    }







    /**
     * 导出出口结算单收汇信息列表
     */
    @SaCheckPermission("system:jiesuanS:export")
    @Log(title = "出口结算单收汇信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeJesuanSetBo bo, HttpServletResponse response) {
        List<IeJesuanSetVo> list = ieJesuanSetService.queryList(bo);
        ExcelUtil.exportExcel(list, "出口结算单收汇信息", IeJesuanSetVo.class, response);
    }

    /**
     * 获取出口结算单收汇信息详细信息
     *
     * @param MID 主键
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{MID}")
    public R<IeJesuanSetVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long MID) {
        return R.ok(ieJesuanSetService.queryById(MID));
    }

    /**
     * 新增出口结算单收汇信息
     */
    @SaCheckPermission("system:jiesuanS:add")
    @Log(title = "出口结算单收汇信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeJesuanSetBo bo) {
        return toAjax(ieJesuanSetService.insertByBo(bo));
    }

    /**
     * 修改出口结算单收汇信息
     */
    @SaCheckPermission("system:jiesuanS:edit")
    @Log(title = "出口结算单收汇信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeJesuanSetBo bo) {
        return toAjax(ieJesuanSetService.updateByBo(bo));
    }

    /**
     * 删除出口结算单收汇信息
     *
     * @param MIDs 主键串
     */
    @SaCheckPermission("system:jiesuanS:remove")
    @Log(title = "出口结算单收汇信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{MIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] MIDs) {
        return toAjax(ieJesuanSetService.deleteWithValidByIds(List.of(MIDs), true));
    }




}
