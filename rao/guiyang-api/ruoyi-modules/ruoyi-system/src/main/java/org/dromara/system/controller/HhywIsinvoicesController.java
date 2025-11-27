package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.HhywIsinvoices;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpinvSettlesVo;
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
import org.dromara.system.domain.vo.HhywIsinvoicesVo;
import org.dromara.system.domain.bo.HhywIsinvoicesBo;
import org.dromara.system.service.IHhywIsinvoicesService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内销售开票主表
 * 前端访问路由地址为:/system/isinvoices
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/isinvoices")
public class HhywIsinvoicesController extends BaseController {

    private final IHhywIsinvoicesService hhywIsinvoicesService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询国内销售开票主表
     */
    @SaCheckPermission("system:isinvoices:list")
    @GetMapping("/list")
    public TableDataInfo<HhywIsinvoicesVo> list(HhywIsinvoicesBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setEmployeeid(1989L);
        }
        // 检查loginUser和employeeid是否为空，防止空指针异常
        if (loginUser == null || loginUser.getEmployeeid() == null) {
            throw new ServiceException("无法获取用户信息");
        }
        return hhywIsinvoicesService.getSettlesList(loginUser.getEmployeeid().intValue(), bo, pageQuery);

    }

    /**
     * 导出国内销售开票主表
     */
    @SaCheckPermission("system:isinvoices:export")
    @Log(title = "国内销售开票商品表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywIsinvoicesBo bo, HttpServletResponse response) {
        List<HhywIsinvoicesVo> list = hhywIsinvoicesService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内销售开票商品表", HhywIsinvoicesVo.class, response);
    }

    /**
     * 获取国国内销售开票主表详细信息
     *
     * @param docentry 主键
     */
    @SaCheckPermission(value = {"system:isinvoices:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{docentry}")
    public R<HhywIsinvoicesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long docentry) {
        return R.ok(hhywIsinvoicesService.queryById(docentry));
    }

    /**
     * 新增国内销售开票主表
     */
    @SaCheckPermission("system:isinvoices:add")
    @Log(title = "国内销售开票商品表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywIsinvoicesVo> add(@Validated(AddGroup.class) @RequestBody JSONObject param) {
        HhywIsinvoicesVo vo = hhywIsinvoicesService.insertByBo(param);
        return R.ok(vo);
    }

    /**
     * 修改国内销售开票主表
     */
    @SaCheckPermission("system:isinvoices:edit")
    @Log(title = "国内销售开票商品表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywIsinvoicesVo> edit(@Validated(EditGroup.class) @RequestBody JSONObject param) {
        HhywIsinvoicesVo vo = hhywIsinvoicesService.updateByBo(param);
        return R.ok(vo);
    }

    /**
     * 删除国内销售开票主表
     *
     * @param docentrys 主键串
     */
    @SaCheckPermission("system:isinvoices:remove")
    @Log(title = "国内销售开票商品表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{docentrys}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] docentrys) {
        return toAjax(hhywIsinvoicesService.deleteWithValidByIds(List.of(docentrys), true));
    }


    /**
     * 提交审批
     */
    @SaCheckPermission("system:isinvoices:audit")
    @Log(title = "代理进口结算单 - 提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpnoticsService.auditapply(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 撤销审批
     */
    @SaCheckPermission("system:isinvoices:audit")
    @Log(title = "代理进口结算单 - 撤销审批", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpnoticsService.auditcancel(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }
}
