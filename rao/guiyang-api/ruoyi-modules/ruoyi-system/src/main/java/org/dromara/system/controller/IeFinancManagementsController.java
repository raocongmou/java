package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.IeFinancManagementsBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeFinancManagementsVo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeFinancManagementsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 融资管理主
 * 前端访问路由地址为:/system/financManagements
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/financManagements")
public class IeFinancManagementsController extends BaseController {

    private final IIeFinancManagementsService ieFinancManagementsService;

    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询融资管理主列表
     */
    @SaCheckPermission(value = {"system:financManagements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeFinancManagementsVo> list(IeFinancManagementsBo bo, PageQuery pageQuery) {
        return ieFinancManagementsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出融资管理主列表
     */
    @SaCheckPermission("system:financManagements:export")
    @Log(title = "融资管理主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeFinancManagementsBo bo, HttpServletResponse response) {
        List<IeFinancManagementsVo> list = ieFinancManagementsService.queryList(bo);
        ExcelUtil.exportExcel(list, "融资管理主", IeFinancManagementsVo.class, response);
    }

    /**
     * 获取融资管理主详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:financManagements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeFinancManagementsVo> getInfo(@NotNull(message = "主键不能为空")
                                            @PathVariable Long pkid) {
        return R.ok(ieFinancManagementsService.queryById(pkid));
    }

    /**
     * 新增融资管理主
     */
    @SaCheckPermission("system:financManagements:add")
    @Log(title = "融资管理主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Map<String, Object>> add(@RequestBody JSONObject param) {
        return R.ok("新增成功",ieFinancManagementsService.insertByBo(param));
    }

    /**
     * 修改融资管理主
     */
    @SaCheckPermission("system:financManagements:edit")
    @Log(title = "融资管理主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Map<String, Object>>  edit(@RequestBody JSONObject param) {
        return R.ok("更新成功",ieFinancManagementsService.updateByBo(param));
    }

    /**
     * 删除融资管理主
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:financManagements:remove")
    @Log(title = "融资管理主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        ieFinancManagementsService.deleteWithValidByIds(List.of(pkids), true);
        return R.ok("删除成功");
    }


    /**
     * 提交审批
     */
    @SaCheckPermission("system:forwardsets:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieFinancManagementsService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:forwardsets:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieFinancManagementsService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


}
