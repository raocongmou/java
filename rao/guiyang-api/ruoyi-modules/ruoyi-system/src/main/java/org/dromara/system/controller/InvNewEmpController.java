package org.dromara.system.controller;

import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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
import org.dromara.system.domain.vo.InvNewEmpVo;
import org.dromara.system.domain.bo.InvNewEmpBo;
import org.dromara.system.service.IInvNewEmpService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 新增客户
 * 前端访问路由地址为:/InvNewEmp/InvNewEmp
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/InvNewEmp")
public class InvNewEmpController extends BaseController {

    private final IInvNewEmpService invNewEmpService;

    /**
     * 查询新增客户列表
     */
    @SaCheckPermission(value = {"system:InvNewEmp:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<InvNewEmpVo> list(InvNewEmpBo bo, PageQuery pageQuery) {
        return invNewEmpService.queryNewEmpPageList(bo, pageQuery);
    }

    /**
     * 获取报关信息
     */
    @SaCheckPermission(value = {"system:InvNewEmp:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getBaoguan")
    public TableDataInfo<JSONObject> getBaoguan(@RequestParam Map<String, Object> bomap, PageQuery pageQuery) {
        JSONObject bo = JSONUtil.parseObj(bomap);
        return invNewEmpService.queryBaoguan(bo,pageQuery);
    }

    /**
     * 导出新增客户列表
     */
    @SaCheckPermission("system:InvNewEmp:export")
    @Log(title = "新增客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(InvNewEmpBo bo, HttpServletResponse response) {
        List<InvNewEmpVo> list = invNewEmpService.queryList(bo);
        ExcelUtil.exportExcel(list, "新增客户", InvNewEmpVo.class, response);
    }



    /**
     * 获取新增客户详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:InvNewEmp:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<InvNewEmpVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(invNewEmpService.queryById(id));
    }

    /**
     * 新增新增客户
     */
    @SaCheckPermission("system:InvNewEmp:add")
    @Log(title = "新增客户", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody InvNewEmpBo bo) {
        return toAjax(invNewEmpService.insertByBo(bo));
    }

    /**
     * 修改新增客户
     */
    @SaCheckPermission("system:InvNewEmp:edit")
    @Log(title = "新增客户", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody InvNewEmpBo bo) {
        return toAjax(invNewEmpService.updateByBo(bo));
    }

    /**
     * 删除新增客户
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:InvNewEmp:remove")
    @Log(title = "新增客户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(invNewEmpService.deleteWithValidByIds(List.of(ids), true));
    }
}
