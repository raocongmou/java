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
import org.dromara.system.domain.vo.HrWorkexperienceVo;
import org.dromara.system.domain.bo.HrWorkexperienceBo;
import org.dromara.system.service.IHrWorkexperienceService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 合作方资料
 * 前端访问路由地址为:/system/WorkExperience
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/WorkExperience")
public class HrWorkexperienceController extends BaseController {

    private final IHrWorkexperienceService hrWorkexperienceService;

    /**
     * 查询合作方资料列表
     */
    @SaCheckPermission(value = {"system:WorkExperience:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HrWorkexperienceVo> list(HrWorkexperienceBo bo, PageQuery pageQuery) {
        return hrWorkexperienceService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合作方资料列表
     */
    @SaCheckPermission("system:WorkExperience:export")
    @Log(title = "合作方资料", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HrWorkexperienceBo bo, HttpServletResponse response) {
        List<HrWorkexperienceVo> list = hrWorkexperienceService.queryList(bo);
        ExcelUtil.exportExcel(list, "合作方资料", HrWorkexperienceVo.class, response);
    }

    /**
     * 获取合作方资料详细信息
     *
     * @param WorkExperienceID 主键
     */
    @SaCheckPermission(value = {"system:WorkExperience:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{WorkExperienceID}")
    public R<HrWorkexperienceVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long WorkExperienceID) {
        return R.ok(hrWorkexperienceService.queryById(WorkExperienceID));
    }

    /**
     * 新增合作方资料
     */
    @SaCheckPermission("system:WorkExperience:add")
    @Log(title = "合作方资料", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HrWorkexperienceBo bo) {
        return toAjax(hrWorkexperienceService.insertByBo(bo));
    }

    /**
     * 修改合作方资料
     */
    @SaCheckPermission("system:WorkExperience:edit")
    @Log(title = "合作方资料", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HrWorkexperienceBo bo) {
        return toAjax(hrWorkexperienceService.updateByBo(bo));
    }

    /**
     * 删除合作方资料
     *
     * @param WorkExperienceIDs 主键串
     */
    @SaCheckPermission("system:WorkExperience:remove")
    @Log(title = "合作方资料", businessType = BusinessType.DELETE)
    @DeleteMapping("/{WorkExperienceIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] WorkExperienceIDs) {
        return toAjax(hrWorkexperienceService.deleteWithValidByIds(List.of(WorkExperienceIDs), true));
    }
}
