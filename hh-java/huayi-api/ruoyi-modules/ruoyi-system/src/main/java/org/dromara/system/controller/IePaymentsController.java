package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.IePaymentsBo;
import org.dromara.system.domain.condition.IePaymentCondition;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.service.ErpIePaymentService;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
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
    @SaCheckPermission("system:PaymentS:query")
    @PostMapping("/list")
    public TableDataInfo<IePaymentsVo> list(@RequestBody IePaymentCondition iePaymentCondition) {

        iePaymentCondition.setUserId(LoginHelper.getUserId().intValue());
        return erpIePaymentService.listPage(iePaymentCondition);
    }

    /**
     * 获取付款单详细信息
     *
     * @param PayNo 主键
     */
    @SaCheckPermission("system:PaymentS:query")
    @GetMapping("/{PayNo}")
    public R<ErpIePaymentFo> getInfo(@NotNull(message = "付款单号不可为空!") @PathVariable String PayNo) {
        Integer userId = LoginHelper.getUserId().intValue();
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
    public R<ErpIePaymentFo> add(@RequestBody ErpIePaymentFo fo) {
        fo.setPersonId(LoginHelper.getUserId());
        return R.ok(erpIePaymentService.save(fo));
    }

    /**
     * 新增付款单
     */
    @SaCheckPermission("system:PaymentS:edit")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/edit")
    public R<ErpIePaymentFo> edit(@RequestBody ErpIePaymentFo fo) {
        fo.setPersonId(LoginHelper.getUserId());
        return R.ok(erpIePaymentService.edit(fo));
    }

    /**
     * 提交审批之前 的判断逻辑
     */
    @SaCheckPermission("system:PaymentS:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @GetMapping("/checkBeforeApply/{payNo}")
    public R<List> checkBeforeApply(@PathVariable("payNo") String payNo) {
        Long userId = LoginHelper.getLoginUser().getUserId();
        List<String> msgList = erpIePaymentService.checkBeforeApply(userId, payNo);
        List<Map> list = new ArrayList<>();
        for (String msg : msgList) {
            Map<String, String> map = new HashMap<>();
            map.put("title", "提示");
            map.put("msg", msg);
            list.add(map);
        }
        return R.ok(list);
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
        ieFileprocessService.auditapply(spf, loginUser.getUserId());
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
//        erpIePaymentService.auditcancel(spf,loginUser.getUserId());
        ieFileprocessService.auditcancel(spf, loginUser.getUserId());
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

    @GetMapping("/getCoNameJc")
    public R<String> getCoNameJc(@RequestParam("employeeId") Long employeeId) {
//        Long userId = LoginHelper.getUserId();
        String coNameJc = erpIePaymentService.getCoNameJc(employeeId);
        return R.ok("获取成功", coNameJc);
    }

    @GetMapping("/exchRateOfRmb")
    public R<BigDecimal> exchRateOfRmb(@RequestParam("currencyCode") String currencyCode) {
//        Long userId = LoginHelper.getUserId();
        BigDecimal bigDecimal = erpIePaymentService.getExchRateOfRmb(currencyCode);
        return R.ok(bigDecimal);
    }

}
