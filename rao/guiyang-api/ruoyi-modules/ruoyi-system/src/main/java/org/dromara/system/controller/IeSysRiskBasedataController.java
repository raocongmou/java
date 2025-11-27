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
import org.dromara.system.domain.vo.IeSysRiskBasedataVo;
import org.dromara.system.domain.bo.IeSysRiskBasedataBo;
import org.dromara.system.service.IIeSysRiskBasedataService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风险表
 * 前端访问路由地址为:/system/sysRiskBasedata
 *
 * @author Xsx
 * @date 2025-03-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/sysRiskBasedata")
public class IeSysRiskBasedataController extends BaseController {

    private final IIeSysRiskBasedataService ieSysRiskBasedataService;

    /**
     * 查询风险表列表
     */
    @SaCheckPermission(value = {"system:sysRiskBasedata:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeSysRiskBasedataVo> list(IeSysRiskBasedataBo bo, PageQuery pageQuery) {
        return ieSysRiskBasedataService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出风险表列表
     */
    @SaCheckPermission("system:sysRiskBasedata:export")
    @Log(title = "风险表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeSysRiskBasedataBo bo, HttpServletResponse response) {
        List<IeSysRiskBasedataVo> list = ieSysRiskBasedataService.queryList(bo);
        ExcelUtil.exportExcel(list, "风险表", IeSysRiskBasedataVo.class, response);
    }

    /**
     * 获取风险表详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:sysRiskBasedata:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeSysRiskBasedataVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieSysRiskBasedataService.queryById(pkid));
    }

    /**
     * 新增风险表
     */
    @SaCheckPermission("system:sysRiskBasedata:add")
    @Log(title = "风险表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeSysRiskBasedataBo bo) {
        return toAjax(ieSysRiskBasedataService.insertByBo(bo));
    }

    /**
     * 修改风险表
     */
    @SaCheckPermission("system:sysRiskBasedata:edit")
    @Log(title = "风险表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeSysRiskBasedataBo bo) {
        return toAjax(ieSysRiskBasedataService.updateByBo(bo));
    }

    /**
     * 删除风险表
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:sysRiskBasedata:remove")
    @Log(title = "风险表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieSysRiskBasedataService.deleteWithValidByIds(List.of(pkids), true));
    }
}
