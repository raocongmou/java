package org.dromara.system.controller;

import java.util.List;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.system.service.IIeFileprocessService;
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
import org.dromara.system.domain.vo.HhywEmpcontractsacceptVo;
import org.dromara.system.domain.bo.HhywEmpcontractsacceptBo;
import org.dromara.system.service.IHhywEmpcontractsacceptService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口订单申请（合作方）
 * 前端访问路由地址为:/system/empcontractsaccept
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/empcontractsaccept")
public class HhywEmpcontractsacceptController extends BaseController {

    private final IHhywEmpcontractsacceptService hhywEmpcontractsacceptService;
    private final IIeFileprocessService ieFileprocessService;
    /**
     * 查询进口订单申请列表
     */
    @SaCheckPermission("system:empcontractsaccept:list")
    @GetMapping("/list")
    public TableDataInfo<HhywEmpcontractsacceptVo> list(HhywEmpcontractsacceptBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setEmployeeid(1989L);
        }
        return hhywEmpcontractsacceptService.getEmpcontractsList(loginUser.getEmployeeid().intValue(),bo, pageQuery);
    }

    /**
     * 导出进口订单申请受理列表
     */
    @SaCheckPermission("system:empcontractsaccept:export")
    @Log(title = "进口订单受理申请受理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywEmpcontractsacceptBo bo, HttpServletResponse response) {
        List<HhywEmpcontractsacceptVo> list = hhywEmpcontractsacceptService.queryList(bo);
        ExcelUtil.exportExcel(list, "进口订单受理申请受理", HhywEmpcontractsacceptVo.class, response);
    }

    /**
     * 获取进口订单申请详细信息
     *
     * @param empOrderSid 主键
     */
    @SaCheckPermission("system:empcontractsaccept:query")
    @GetMapping("/{empOrderSid}")
    public R<HhywEmpcontractsacceptVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long empOrderSid) {
        HhywEmpcontractsacceptVo vo = hhywEmpcontractsacceptService.selectDetail(empOrderSid); // 获取原始数据
        HhywEmpcontractsacceptVo bean = BeanUtil.toBean(vo, HhywEmpcontractsacceptVo.class);
        return R.ok(bean);
    }

    /**
     * 新增进口订单申请
     */
    @SaCheckPermission("system:empcontractsaccept:add")
    @Log(title = "进口订单受理申请受理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywEmpcontractsacceptVo> add(@RequestBody JSONObject param) {
        HhywEmpcontractsacceptBo Bo = hhywEmpcontractsacceptService.add(param,true);
        HhywEmpcontractsacceptVo hVo = BeanUtil.toBean(Bo, HhywEmpcontractsacceptVo.class);
        return R.ok(hVo);
    }

    /**
     * 修改进口订单申请
     */
    @SaCheckPermission("system:empcontractsaccept:edit")
    @Log(title = "进口订单受理申请受理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywEmpcontractsacceptVo> edit(@RequestBody JSONObject param) {
        int edit = hhywEmpcontractsacceptService.edit(param);
        HhywEmpcontractsacceptBo Bo = BeanUtil.toBean(param.get("Impcontracts"), HhywEmpcontractsacceptBo.class);
        HhywEmpcontractsacceptVo Vo = new HhywEmpcontractsacceptVo();
        Vo.setEmpOrderSid(Bo.getEmpOrderSid());
        Vo.setEmpOrderNo(Bo.getEmpOrderNo());
        return R.ok(Vo);
    }

    /**
     * 删除进口订单申请
     * @param empOrderSid 主键串
     */
    @SaCheckPermission("system:empcontractsaccept:remove")
    @Log(title = "进口订单受理申请受理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{empOrderSid}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] empOrderSid) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywEmpcontractsacceptService.remove(empOrderSid, loginUser.getEmployeeid());
        return toAjax(1);
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:INVOICES:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpcontractsService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:INVOICES:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpcontractsService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());

        return toAjax(true);
    }

    /**
     * 客户提交接口：设置提交时间、状态等
     */
    @SaCheckPermission("system:empcontractsaccept:submit")
    @Log(title = "进口订单受理申请 - 客户提交", businessType = BusinessType.UPDATE)
    @PostMapping("/submit")
    public R<Void> submit(@RequestBody JSONObject param) {
        Long empOrderSid = param.getLong("empOrderSid");
        if (empOrderSid == null) {
            return R.fail("主键 empOrderSid 不能为空");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywEmpcontractsacceptService.submitApply(empOrderSid, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 客户取消提交接口：重置提交状态与提交信息
     */
    @SaCheckPermission("system:empcontractsaccept:cancel")
    @Log(title = "进口订单受理申请 - 客户取消提交", businessType = BusinessType.UPDATE)
    @PostMapping("/cancelSubmit")
    public R<Void> cancelSubmit(@RequestBody JSONObject param) {
        Long empOrderSid = param.getLong("empOrderSid");
        if (empOrderSid == null) {
            return R.fail("主键 empOrderSid 不能为空");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywEmpcontractsacceptService.cancelSubmit(empOrderSid, loginUser.getEmployeeid());
        return toAjax(true);
    }
}
