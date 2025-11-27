package org.dromara.system.controller;

import java.util.ArrayList;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.SysDictDataVo;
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
import org.dromara.system.domain.vo.HrTable3xVo;
import org.dromara.system.domain.bo.HrTable3xBo;
import org.dromara.system.service.IHrTable3xService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 用户属性字典
 * 前端访问路由地址为:/system/hrTable3X
 *
 * @author Xsx
 * @date 2025-02-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/hrTable3X")
public class HrTable3xController extends BaseController {

    private final IHrTable3xService hrTable3xService;

    /**
     * 查询用户属性列表
     */
    @SaCheckPermission(value = {"system:hrTable3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HrTable3xVo> list(HrTable3xBo bo, PageQuery pageQuery) {
        return hrTable3xService.queryPageList(bo, pageQuery);
    }

    /**
     * 根据分类获取字段值
     * @param dictType
     * @return
     */
    @SaCheckPermission(value = {"system:hrTable3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/listByType")
    public R<List<SysDictDataVo>> listByType(String dictType) {
        List<SysDictDataVo> data = hrTable3xService.queryPageListByType(dictType);
        if (ObjectUtil.isNull(data)) {
            data = new ArrayList<>();
        }
        return R.ok(data);
    }


    /**
     * 导出用户属性列表
     */
    @SaCheckPermission("system:hrTable3X:export")
    @Log(title = "用户属性", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HrTable3xBo bo, HttpServletResponse response) {
        List<HrTable3xVo> list = hrTable3xService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户属性", HrTable3xVo.class, response);
    }

    /**
     * 获取用户属性详细信息
     *
     * @param RefID 主键
     */
    @SaCheckPermission(value = {"system:hrTable3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{RefID}")
    public R<HrTable3xVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long RefID) {
        return R.ok(hrTable3xService.queryById(RefID));
    }

    /**
     * 新增用户属性
     */
    @SaCheckPermission("system:hrTable3X:add")
    @Log(title = "用户属性", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HrTable3xBo bo) {
        return toAjax(hrTable3xService.insertByBo(bo));
    }

    /**
     * 修改用户属性
     */
    @SaCheckPermission("system:hrTable3X:edit")
    @Log(title = "用户属性", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HrTable3xBo bo) {
        return toAjax(hrTable3xService.updateByBo(bo));
    }

    /**
     * 删除用户属性
     *
     * @param RefIDs 主键串
     */
    @SaCheckPermission("system:hrTable3X:remove")
    @Log(title = "用户属性", businessType = BusinessType.DELETE)
    @DeleteMapping("/{RefIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] RefIDs) {
        return toAjax(hrTable3xService.deleteWithValidByIds(List.of(RefIDs), true));
    }


    /**
     * 获取员工岗位选项
     */
    @SaCheckPermission(value = {"system:hrTable3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getJobPostX")
    public R<List<Dict>> getJobPostX() {
        List<Dict> re = hrTable3xService.getJobPostX();
        return R.ok(re);
    }
}
