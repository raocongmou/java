package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.condition.IePaymentCondition;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 付款单
 * 前端访问路由地址为:/system/PaymentS
 *
 * @author Xsx
 * @date 2025-01-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/PaymentS")
public class IePaymentsController extends BaseController {

    private final ErpIePaymentService erpIePaymentService;

    private final IIeFileprocessService ieFileprocessService;


    /**
     * 查询付款单列表
     */
    @SaCheckPermission(value = {"system:PaymentS:query", "system:basic:query"}, mode = SaMode.OR)
    @PostMapping("/list")
    public TableDataInfo<IePaymentsVo> list(@RequestBody IePaymentCondition iePaymentCondition) {
        iePaymentCondition.setPaymentType(0);
        iePaymentCondition.setUserId(LoginHelper.getLoginUser().getEmployeeid().intValue());
        return erpIePaymentService.listPage(iePaymentCondition);
    }

    /**
     * 获取付款单详细信息
     *
     * @param PayNo 主键
     */
    @SaCheckPermission(value = {"system:PaymentS:query", "system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{PayNo}")
    public R<ErpIePaymentFo> getInfo(@NotNull(message = "付款单号不可为空!") @PathVariable String PayNo) {
        Integer userId = LoginHelper.getLoginUser().getEmployeeid().intValue();
//       Integer userId = 6267;
        return R.ok(erpIePaymentService.detail(PayNo, userId));
    }

    /**
     * 删除付款单
     *
     * @param payNo 主键串
     */
    @SaCheckPermission("system:PaymentS:remove")
    @Log(title = "付款单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{payNo}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空") @PathVariable String payNo) {
        return toAjax(erpIePaymentService.delete(payNo));
    }

    /**
     * 新增付款单
     */
    @SaCheckPermission("system:PaymentS:add")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/add")
    public R<ErpIePaymentFo> add(@RequestBody JSONObject param) {
        JSONObject file = param.getJSONObject("file");
        ErpIePaymentFo fo = param.toBean(ErpIePaymentFo.class);
        fo.setFileftp(file);
        fo.setPersonId(LoginHelper.getLoginUser().getEmployeeid());
        return R.ok(erpIePaymentService.save(fo));
    }

    /**
     * 新增付款单
     */
    @SaCheckPermission("system:PaymentS:edit")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/edit")
    public R<ErpIePaymentFo> edit(@RequestBody JSONObject param) {
        JSONObject file = param.getJSONObject("file");
        ErpIePaymentFo fo = param.toBean(ErpIePaymentFo.class);
        fo.setFileftp(file);
        fo.setPersonId(LoginHelper.getLoginUser().getEmployeeid());
        return R.ok(erpIePaymentService.edit(fo));
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:PaymentS:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieFileprocessService.auditapply(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 申请撤销
     */
    @SaCheckPermission("system:PaymentS:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieFileprocessService.auditcancel(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 导出付款单列表
     */
    @SaCheckPermission("system:PaymentS:export")
    @Log(title = "付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePaymentsBo bo, HttpServletResponse response) {
//        List<IePaymentsVo> list = iePaymentsService.queryList(bo);
        ExcelUtil.exportExcel(null, "付款单", IePaymentsVo.class, response);
    }

    @GetMapping("/generateNo")
    public R<String> generatePayNo() {
        String payNo = erpIePaymentService.generatePayNo();
        return R.ok("获取成功", payNo);
    }

    /**
     * 根据合作方id获取公司简称
     * @param employeeId
     * @param type
     * @return
     */
    @GetMapping("/getCoNameJc")
    public R<String> getCoNameJc(@RequestParam("employeeId") Long employeeId) {
//        Long userId = LoginHelper.getLoginUser().getEmployeeid()();
        if (employeeId == null) {
            throw new ServiceException("缺少合作方参数");
        }
        String coNameJc = "";
        //出口协议中获取
        coNameJc = erpIePaymentService.getCoNameJc(employeeId);
        if (ObjectUtil.isEmpty(coNameJc)) {
            //进口协议中获取
            IHhywProtocollocService bean = SpringUtils.getBean(IHhywProtocollocService.class);
            coNameJc = bean.getCoNameJc(employeeId);
        }

        return R.ok("获取成功", coNameJc);
    }

    @GetMapping("/exchRateOfRmb")
    public R<BigDecimal> exchRateOfRmb(@RequestParam("currencyCode") String currencyCode) {
//        Long userId = LoginHelper.getLoginUser().getEmployeeid()();
        BigDecimal bigDecimal = erpIePaymentService.getExchRateOfRmb(currencyCode);
        return R.ok(bigDecimal);
    }

    /**
     *  付款单明细获取单据列表
     * @param reqmap
     * @return
     */
    @SaCheckPermission(value = {"system:PaymentS:query", "system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvoList")
    public TableDataInfo<PayInvo> getInvoList(PayinvoBo reqmap, PageQuery pageQuery) {
        JSONObject param = JSONUtil.parseObj(reqmap.getParams());
        if (ObjectUtil.isEmpty(param)) {
            throw new ServiceException("请选择单据类型");
        }

        if (param.getStr("objectno").equals("SD01")) {
            //出口单证
            pageQuery.setOrderByColumn("invsid");
            pageQuery.setIsAsc("desc");
            IIeJiesuanSService ieJiesuanSService = SpringUtils.getBean(IIeJiesuanSService.class);
            IeInvoicesBo ieInvoicesBo = new IeInvoicesBo();
            ieInvoicesBo.setInvoiceNo(reqmap.getInvoiceNo());
            ieInvoicesBo.setEmployeeId(reqmap.getEmployeeId());
            ieInvoicesBo.setInvoiceDate(reqmap.getInvoiceDate());
            ieInvoicesBo.setSTATUS(reqmap.getSTATUS());
            ieInvoicesBo.setAUDITSTATU(reqmap.getAUDITSTATU());
            ieInvoicesBo.setParams(reqmap.getParams());
            TableDataInfo<VIeInvoicesVo> invoList = ieJiesuanSService.getInvoList(ieInvoicesBo, pageQuery);
            CommTools.clearStrBlank(invoList.getRows());
            List<PayInvo> payInvos = CollUtil.newArrayList();

            CollUtil.map(invoList.getRows(), vo -> {

                PayInvo payInvo = BeanUtil.toBean(vo, PayInvo.class);
                payInvos.add(payInvo);
                return vo;
            }, false);
            return TableDataInfo.build(payInvos);
        } else if (param.getStr("objectno").equals("SM17")) {
            //去掉objectno ，和原本的查询条件冲突了
            Map<String, Object> params = reqmap.getParams();
            params.remove("objectno");
            //进口到单
            pageQuery.setOrderByColumn("ImpNoticsId");
            pageQuery.setIsAsc("desc");
            HhywImpnoticsBo bo = new HhywImpnoticsBo();
            bo.setImpNoticNo(reqmap.getInvoiceNo());
            bo.setEmployeename(reqmap.getEmployeeName());
            bo.setAuditstatus(reqmap.getAUDITSTATU());
            bo.setInputdate(reqmap.getInvoiceDate());
            bo.setParams(reqmap.getParams());
            IHhywImpnoticsService hhywImpnoticsService = SpringUtils.getBean(IHhywImpnoticsService.class);
            TableDataInfo<HhywImpnoticsVo> invoList = hhywImpnoticsService.queryPageListEx1(bo, pageQuery);
            CommTools.clearStrBlank(invoList.getRows());
            List<PayInvo> payInvos = CollUtil.newArrayList();

            HashMap<String, String> mapping = MapUtil.newHashMap();
            mapping.put("ImpNoticNo", "InvoiceNo");
            mapping.put("deptid", "DeptId");
            mapping.put("conamee", "CoNameE");
            mapping.put("custno", "CoNo");
            mapping.put("paydate", "InvoiceDate");
            mapping.put("deptName", "deptName");
            mapping.put("empname", "EMPName");
            mapping.put("auditstatus", "AUDITSTATU");
            mapping.put("status", "STATUS");
            mapping.put("employeeid", "EmployeeId");
            mapping.put("employeename", "EmployeeName");
            mapping.put("employeeNo", "employeeno");
            mapping.put("totalprice", "TotalPrice");
            mapping.put("currencycode", "CurrencyCode");
            CopyOptions copyOptions = CopyOptions.create().setFieldMapping(mapping);
            CollUtil.map(invoList.getRows(), vo -> {

                PayInvo payInvo = BeanUtil.toBean(vo, PayInvo.class, copyOptions);
                payInvos.add(payInvo);
                return vo;
            }, false);

            return TableDataInfo.build(payInvos);
        } else if (param.getStr("objectno").equals("SM14")) {
            Long employeeid = LoginHelper.getLoginUser().getEmployeeid();
            //进口订单
            pageQuery.setOrderByColumn("impordersid");
            pageQuery.setIsAsc("desc");
            HhywImpcontractsBo bo = new HhywImpcontractsBo();
            bo.setOrderno(reqmap.getInvoiceNo());
            bo.setEmployeename(reqmap.getEmployeeName());
            bo.setAuditstatus(reqmap.getAUDITSTATU());
            bo.setOrderdate(reqmap.getInvoiceDate());
            bo.setParams(reqmap.getParams());
            IHhywImpcontractsService hhywImpcontractsService = SpringUtils.getBean(IHhywImpcontractsService.class);
            TableDataInfo<HhywImpcontractsVo> invoList = hhywImpcontractsService.getImpcontractsList(Convert.toInt(employeeid), bo, pageQuery);
            CommTools.clearStrBlank(invoList.getRows());
            List<PayInvo> payInvos = CollUtil.newArrayList();

            HashMap<String, String> mapping = MapUtil.newHashMap();
            mapping.put("orderno", "InvoiceNo");
            mapping.put("deptid", "DeptId");
            mapping.put("conamee", "CoNameE");
            mapping.put("custno", "CoNo");
            mapping.put("orderdate", "InvoiceDate");
            mapping.put("deptname", "deptName");
            mapping.put("empname", "EMPName");
            mapping.put("auditstatus", "AUDITSTATU");
            mapping.put("status", "STATUS");
            mapping.put("employeeid", "EmployeeId");
            mapping.put("employeename", "EmployeeName");
            mapping.put("employeeno", "employeeno");
            mapping.put("totalprice", "TotalPrice");
            mapping.put("currencycode", "CurrencyCode");
            CopyOptions copyOptions = CopyOptions.create().setFieldMapping(mapping);
            CollUtil.map(invoList.getRows(), vo -> {

                PayInvo payInvo = BeanUtil.toBean(vo, PayInvo.class, copyOptions);
                payInvos.add(payInvo);
                return vo;
            }, false);

            return TableDataInfo.build(payInvos);

        }


        return TableDataInfo.build();
    }

}
