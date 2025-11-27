package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.PubStatexBo;
import org.dromara.system.domain.vo.PubStatexVo;
import org.dromara.system.service.IPubStatexService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @SaCheckPermission("system:StateX:query")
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
    @SaCheckPermission("system:StateX:query")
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
