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
import org.dromara.system.domain.vo.HrJobpostxVo;
import org.dromara.system.domain.bo.HrJobpostxBo;
import org.dromara.system.service.IHrJobpostxService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 【请填写功能名称】
 * 前端访问路由地址为:/system/JobPostX
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/JobPostX")
public class HrJobpostxController extends BaseController {

    private final IHrJobpostxService hrJobpostxService;

    /**
     * 查询【请填写功能名称】列表
     */
    @SaCheckPermission("system:JobPostX:list")
    @GetMapping("/list")
    public TableDataInfo<HrJobpostxVo> list(HrJobpostxBo bo, PageQuery pageQuery) {
        return hrJobpostxService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @SaCheckPermission("system:JobPostX:export")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HrJobpostxBo bo, HttpServletResponse response) {
        List<HrJobpostxVo> list = hrJobpostxService.queryList(bo);
        ExcelUtil.exportExcel(list, "【请填写功能名称】", HrJobpostxVo.class, response);
    }

    /**
     * 获取【请填写功能名称】详细信息
     *
     * @param JobPostID 主键
     */
    @SaCheckPermission(value = {"system:JobPostX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{JobPostID}")
    public R<HrJobpostxVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long JobPostID) {
        return R.ok(hrJobpostxService.queryById(JobPostID));
    }

    /**
     * 新增【请填写功能名称】
     */
    @SaCheckPermission("system:JobPostX:add")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HrJobpostxBo bo) {
        return toAjax(hrJobpostxService.insertByBo(bo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @SaCheckPermission("system:JobPostX:edit")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HrJobpostxBo bo) {
        return toAjax(hrJobpostxService.updateByBo(bo));
    }

    /**
     * 删除【请填写功能名称】
     *
     * @param JobPostIDs 主键串
     */
    @SaCheckPermission("system:JobPostX:remove")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{JobPostIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] JobPostIDs) {
        return toAjax(hrJobpostxService.deleteWithValidByIds(List.of(JobPostIDs), true));
    }
}
