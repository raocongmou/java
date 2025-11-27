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
import org.dromara.system.domain.vo.HhywCriditletterVo;
import org.dromara.system.domain.bo.HhywCriditletterBo;
import org.dromara.system.service.IHhywCriditletterService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 信用证资料
 * 前端访问路由地址为:/system/criditletter
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/criditletter")
public class HhywCriditletterController extends BaseController {

    private final IHhywCriditletterService hhywCriditletterService;

    /**
     * 查询信用证资料列表
     */
    @SaCheckPermission("system:impnotics:list")
    @GetMapping("/list")
    public TableDataInfo<HhywCriditletterVo> list(HhywCriditletterBo bo, PageQuery pageQuery) {
        return hhywCriditletterService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出信用证资料列表
     */
    @SaCheckPermission("system:impnotics:export")
    @Log(title = "信用证资料", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywCriditletterBo bo, HttpServletResponse response) {
        List<HhywCriditletterVo> list = hhywCriditletterService.queryList(bo);
        ExcelUtil.exportExcel(list, "信用证资料", HhywCriditletterVo.class, response);
    }

    /**
     * 获取信用证资料详细信息
     *
     * @param impnoticsid 主键
     */
    @SaCheckPermission(value = {"system:impnotics:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{impnoticsid}")
    public R<HhywCriditletterVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long impnoticsid) {
        return R.ok(hhywCriditletterService.queryById(impnoticsid));
    }

    /**
     * 新增信用证资料
     */
    @SaCheckPermission("system:impnotics:add")
    @Log(title = "信用证资料", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywCriditletterBo bo) {
        return toAjax(hhywCriditletterService.insertByBo(bo));
    }

    /**
     * 修改信用证资料
     */
    @SaCheckPermission("system:impnotics:edit")
    @Log(title = "信用证资料", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywCriditletterBo bo) {
        return toAjax(hhywCriditletterService.updateByBo(bo));
    }

    /**
     * 删除信用证资料
     *
     * @param impnoticsids 主键串
     */
    @SaCheckPermission("system:impnotics:remove")
    @Log(title = "信用证资料", businessType = BusinessType.DELETE)
    @DeleteMapping("/{impnoticsids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] impnoticsids) {
        return toAjax(hhywCriditletterService.deleteWithValidByIds(List.of(impnoticsids), true));
    }
}
