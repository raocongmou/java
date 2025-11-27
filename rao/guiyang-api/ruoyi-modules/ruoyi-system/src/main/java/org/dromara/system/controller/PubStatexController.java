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
import org.dromara.system.domain.vo.PubStatexVo;
import org.dromara.system.domain.bo.PubStatexBo;
import org.dromara.system.service.IPubStatexService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共州/省
 * 前端访问路由地址为:/system/StateX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/StateX")
public class PubStatexController extends BaseController {

    private final IPubStatexService pubStatexService;

    /**
     * 查询公共州/省列表
     */
    @SaCheckPermission(value = {"system:StateX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<PubStatexVo> list(PubStatexBo bo, PageQuery pageQuery) {
        return pubStatexService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出公共州/省列表
//     */
//    @SaCheckPermission("system:StateX:export")
//    @Log(title = "公共州/省", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(PubStatexBo bo, HttpServletResponse response) {
//        List<PubStatexVo> list = pubStatexService.queryList(bo);
//        ExcelUtil.exportExcel(list, "公共州/省", PubStatexVo.class, response);
//    }

    /**
     * 获取公共州/省详细信息
     *
     * @param StateID 主键
     */
    @SaCheckPermission(value = {"system:StateX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{StateID}")
    public R<PubStatexVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long StateID) {
        return R.ok(pubStatexService.queryById(StateID));
    }

//    /**
//     * 新增公共州/省
//     */
//    @SaCheckPermission("system:StateX:add")
//    @Log(title = "公共州/省", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubStatexBo bo) {
//        return toAjax(pubStatexService.insertByBo(bo));
//    }
//
//    /**
//     * 修改公共州/省
//     */
//    @SaCheckPermission("system:StateX:edit")
//    @Log(title = "公共州/省", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubStatexBo bo) {
//        return toAjax(pubStatexService.updateByBo(bo));
//    }
//
//    /**
//     * 删除公共州/省
//     *
//     * @param StateIDs 主键串
//     */
//    @SaCheckPermission("system:StateX:remove")
//    @Log(title = "公共州/省", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{StateIDs}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] StateIDs) {
//        return toAjax(pubStatexService.deleteWithValidByIds(List.of(StateIDs), true));
//    }
}
