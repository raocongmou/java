package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.bo.HhywProtocollocBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywProtocollocVo;
import org.dromara.system.domain.vo.IeInvoicesVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.tools.CommTools;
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
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.dromara.system.service.IHhywImpcontractsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口订单主
 * 前端访问路由地址为:/system/impcontracts
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impcontracts")
public class HhywImpcontractsController extends BaseController {

    private final IHhywImpcontractsService hhywImpcontractsService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询进口订单主列表
     */
    @SaCheckPermission("system:impcontracts:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpcontractsVo> list(HhywImpcontractsBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setEmployeeid(1989L);
        }
        return hhywImpcontractsService.getImpcontractsList(loginUser.getEmployeeid().intValue(),bo, pageQuery);
    }

    /**
     * 导出进口订单主列表
     */
    @SaCheckPermission("system:impcontracts:export")
    @Log(title = "进口订单主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpcontractsBo bo, HttpServletResponse response) {
        List<HhywImpcontractsVo> list = hhywImpcontractsService.queryList(bo);
        ExcelUtil.exportExcel(list, "进口订单主", HhywImpcontractsVo.class, response);
    }

    /**
     * 获取进口订单主详细信息
     *
     * @param impordersid 主键
     */
    @SaCheckPermission(value = {"system:impcontracts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{impordersid}")
    public R<HhywImpcontractsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long impordersid) {
        HhywImpcontractsVo vo = hhywImpcontractsService.selectDetail(impordersid); // 获取原始数据
        HhywImpcontractsVo bean = BeanUtil.toBean(vo, HhywImpcontractsVo.class);
        return R.ok(bean);
    }

    /**
     * 新增进口订单主
     */
    @SaCheckPermission("system:impcontracts:add")
    @Log(title = "进口订单主", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywImpcontractsVo> add(@RequestBody JSONObject param) {
        HhywImpcontractsBo hBo = hhywImpcontractsService.add(param,true);
        HhywImpcontractsVo hVo = BeanUtil.toBean(hBo, HhywImpcontractsVo.class);
        return R.ok(hVo);
    }

    /**
     * 修改进口订单主
     */
    @SaCheckPermission("system:impcontracts:edit")
    @Log(title = "进口订单主", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywImpcontractsVo> edit(@RequestBody JSONObject param) {
        int edit = hhywImpcontractsService.edit(param);
        HhywImpcontractsBo hBo = BeanUtil.toBean(param.get("Impcontracts"), HhywImpcontractsBo.class);
        HhywImpcontractsVo hVo = new HhywImpcontractsVo();
        hVo.setImpordersid(hBo.getImpordersid());
        hVo.setOrderno(hBo.getOrderno());
        return R.ok(hVo);
    }

    /**
     * 删除进口订单主
     *
     * @param impordersids 主键串
     */
    @SaCheckPermission("system:impcontracts:remove")
    @Log(title = "进口订单主", businessType = BusinessType.DELETE)
    @DeleteMapping("/{impordersids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] impordersids) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywImpcontractsService.remove(impordersids, loginUser.getEmployeeid());
        return toAjax(1);
//        return toAjax(hhywImpcontractsService.deleteWithValidByIds(List.of(impordersids), true));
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
     * 查询进口订单结算单模块
     */
    @GetMapping("/listValid")
    public TableDataInfo<HhywImpcontractsVo> listValid(HhywImpcontractsBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 超管绑定默认业务员工ID
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }

        return hhywImpcontractsService.getValidImpcontractsList(
            loginUser.getEmployeeid().intValue(), bo, pageQuery);
    }



}
