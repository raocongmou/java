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
import org.dromara.system.domain.vo.PubStatexNewVo;
import org.dromara.system.domain.bo.PubStatexNewBo;
import org.dromara.system.service.IPubStatexNewService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内省信息
 * 前端访问路由地址为:/system/statexNew
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/statexNew")
public class PubStatexNewController extends BaseController {

    private final IPubStatexNewService pubStatexNewService;

    /**
     * 查询国内省信息列表
     */
    @SaCheckPermission(value = {"system:statexNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<PubStatexNewVo> list(PubStatexNewBo bo, PageQuery pageQuery) {
        return pubStatexNewService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内省信息列表
     */
    @SaCheckPermission("system:statexNew:export")
    @Log(title = "国内省信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubStatexNewBo bo, HttpServletResponse response) {
        List<PubStatexNewVo> list = pubStatexNewService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内省信息", PubStatexNewVo.class, response);
    }

    /**
     * 获取国内省信息详细信息
     *
     * @param StateID 主键
     */
    @SaCheckPermission(value = {"system:statexNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{StateID}")
    public R<PubStatexNewVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long StateID) {
        return R.ok(pubStatexNewService.queryById(StateID));
    }

    /**
     * 新增国内省信息
     */
    @SaCheckPermission("system:statexNew:add")
    @Log(title = "国内省信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubStatexNewBo bo) {
        return toAjax(pubStatexNewService.insertByBo(bo));
    }

    /**
     * 修改国内省信息
     */
    @SaCheckPermission("system:statexNew:edit")
    @Log(title = "国内省信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubStatexNewBo bo) {
        return toAjax(pubStatexNewService.updateByBo(bo));
    }

    /**
     * 删除国内省信息
     *
     * @param StateIDs 主键串
     */
    @SaCheckPermission("system:statexNew:remove")
    @Log(title = "国内省信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{StateIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] StateIDs) {
        return toAjax(pubStatexNewService.deleteWithValidByIds(List.of(StateIDs), true));
    }
}
