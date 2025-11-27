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
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.bo.IeCmpytinfotBo;
import org.dromara.system.service.IIeCmpytinfotService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公司联系信息
 * 前端访问路由地址为:/system/cmpytinfot
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/cmpytinfot")
public class IeCmpytinfotController extends BaseController {

    private final IIeCmpytinfotService ieCmpytinfotService;

    /**
     * 查询公司联系信息列表
     */
    @SaCheckPermission(value = {"system:cmpytinfot:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeCmpytinfotVo> list(IeCmpytinfotBo bo, PageQuery pageQuery) {
        return ieCmpytinfotService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公司联系信息列表
     */
    @SaCheckPermission("system:cmpytinfot:export")
    @Log(title = "公司联系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCmpytinfotBo bo, HttpServletResponse response) {
        List<IeCmpytinfotVo> list = ieCmpytinfotService.queryList(bo);
        ExcelUtil.exportExcel(list, "公司联系信息", IeCmpytinfotVo.class, response);
    }

    /**
     * 获取公司联系信息详细信息 根据主键
     *
     * @param continfoid 主键
     */
    @SaCheckPermission(value = {"system:cmpytinfot:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{continfoid}")
    public R<IeCmpytinfotVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long continfoid) {
        return R.ok(ieCmpytinfotService.queryById(continfoid));
    }


    /**
     * 获取公司联系信息详细信息
     *
     * @param
     */
    @SaCheckPermission(value = {"system:cmpytinfot:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getinfo")
    public R<IeCmpytinfotVo> getInfo(IeCmpytinfotBo bo) {
        return R.ok(ieCmpytinfotService.queryBybo(bo));
    }

    /**
     * 新增公司联系信息
     */
    @SaCheckPermission("system:cmpytinfot:add")
    @Log(title = "公司联系信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeCmpytinfotBo bo) {
        return toAjax(ieCmpytinfotService.insertByBo(bo));
    }

    /**
     * 修改公司联系信息
     */
    @SaCheckPermission("system:cmpytinfot:edit")
    @Log(title = "公司联系信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeCmpytinfotBo bo) {
        return toAjax(ieCmpytinfotService.updateByBo(bo));
    }

    /**
     * 删除公司联系信息
     *
     * @param continfoids 主键串
     */
    @SaCheckPermission("system:cmpytinfot:remove")
    @Log(title = "公司联系信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{continfoids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] continfoids) {
        return toAjax(ieCmpytinfotService.deleteWithValidByIds(List.of(continfoids), true));
    }
}
