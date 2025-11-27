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
import org.dromara.system.domain.vo.PubOperatorxVo;
import org.dromara.system.domain.bo.PubOperatorxBo;
import org.dromara.system.service.IPubOperatorxService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 账号登录信息
 * 前端访问路由地址为:/system/OperatorX
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/OperatorX")
public class PubOperatorxController extends BaseController {

    private final IPubOperatorxService pubOperatorxService;

    /**
     * 查询账号登录信息列表
     */
    @SaCheckPermission("system:OperatorX:list")
    @GetMapping("/list")
    public TableDataInfo<PubOperatorxVo> list(PubOperatorxBo bo, PageQuery pageQuery) {
        return pubOperatorxService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出账号登录信息列表
     */
    @SaCheckPermission("system:OperatorX:export")
    @Log(title = "账号登录信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubOperatorxBo bo, HttpServletResponse response) {
        List<PubOperatorxVo> list = pubOperatorxService.queryList(bo);
        ExcelUtil.exportExcel(list, "账号登录信息", PubOperatorxVo.class, response);
    }

    /**
     * 获取账号登录信息详细信息
     *
     * @param OperatorID 主键
     */
    @SaCheckPermission(value = {"system:OperatorX:query"}, mode = SaMode.OR)
    @GetMapping("/{OperatorID}")
    public R<PubOperatorxVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long OperatorID) {
        return R.ok(pubOperatorxService.queryById(OperatorID));
    }

    /**
     * 新增账号登录信息
     */
    @SaCheckPermission("system:OperatorX:add")
    @Log(title = "账号登录信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubOperatorxBo bo) {
        return toAjax(pubOperatorxService.insertByBo(bo));
    }

    /**
     * 修改账号登录信息
     */
    @SaCheckPermission("system:OperatorX:edit")
    @Log(title = "账号登录信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubOperatorxBo bo) {
        return toAjax(pubOperatorxService.updateByBo(bo));
    }

    /**
     * 删除账号登录信息
     *
     * @param OperatorIDs 主键串
     */
    @SaCheckPermission("system:OperatorX:remove")
    @Log(title = "账号登录信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{OperatorIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] OperatorIDs) {
        return toAjax(pubOperatorxService.deleteWithValidByIds(List.of(OperatorIDs), true));
    }
}
