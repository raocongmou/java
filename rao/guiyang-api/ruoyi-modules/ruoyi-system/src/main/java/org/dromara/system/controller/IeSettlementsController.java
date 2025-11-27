package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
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
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.IeSettlementd;
import org.dromara.system.domain.IeSettlements;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IeSettlementsBo;
import org.dromara.system.domain.vo.IeSettlementsCheckVo;
import org.dromara.system.domain.vo.IeSettlementsLingyongExportVO;
import org.dromara.system.domain.vo.IeSettlementsVo;
import org.dromara.system.service.IIeSettlementdService;
import org.dromara.system.service.IIeSettlementsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 收汇水单
 * 前端访问路由地址为:/system/settlements
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/settlements")
public class IeSettlementsController extends BaseController {

    private final IIeSettlementsService ieSettlementsService;
    private final IIeSettlementdService ieSettlementdService;

    /**
     * 查询收汇水单列表
     */
    @SaCheckPermission(value = {"system:settlements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeSettlementsVo> list(IeSettlementsBo bo, PageQuery pageQuery) {
        return ieSettlementsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出收汇水单列表
     */
    @SaCheckPermission("system:settlements:export")
    @Log(title = "收汇水单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeSettlementsBo bo, HttpServletResponse response) {
        List<IeSettlementsVo> list = ieSettlementsService.queryList(bo);
        ExcelUtil.exportExcel(list, "收汇水单查询", IeSettlementsVo.class, response);
    }

    /**
     * 导出收汇水单列表
     */
    @SaCheckPermission("system:settlements:export")
    @Log(title = "收汇水单领用表", businessType = BusinessType.EXPORT)
    @PostMapping("/lingyong/export")
    public void exportLingyong(IeSettlementsBo bo, HttpServletResponse response) {
        List<IeSettlementsLingyongExportVO> list = ieSettlementsService.exportLingyong(bo);
        ExcelUtil.exportExcel(list, "收汇水单发票领用表", IeSettlementsLingyongExportVO.class, response);
    }

    /**
     * 获取收汇水单详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:settlements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeSettlementsVo> getInfo(@NotNull(message = "主键不能为空")
                                      @PathVariable Long pkid) {
        return R.ok(ieSettlementsService.queryById(pkid));
    }

    /**
     * 获取当前登录员工信息
     */
    @SaCheckPermission(value = {"system:settlements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/employee")
    public R<VEmp> getEmployeeInfo(@RequestParam(value = "employeeId", required = false) Long employeeId) {
        return R.ok(ieSettlementsService.getEmployeeInfo(employeeId));
    }

    @SaCheckPermission("system:settlements:add")
    @GetMapping("/nextNo")
    public R<String> getNextNo() {
        return R.ok(null, ieSettlementsService.getNextNo());
    }

    /**
     * 获取结汇标识
     */
    @SaCheckPermission({"system:settlements:add", "system:settlements:edit"})
    @PostMapping("/jiehui/flag")
    public R<String> getJiehuiFlag(@RequestBody JSONObject param) {
        return R.ok(null, ieSettlementsService.getJiehuiFlag(param));
    }

    @SaCheckPermission("system:settlements:edit")
    @GetMapping("/lingyong/count")
    public R<Long> getLingyongCount(@RequestParam("pkid") Long pkid) {
        return R.ok(
            ieSettlementdService.count(
                Wrappers.lambdaQuery(IeSettlementd.class)
                    .eq(IeSettlementd::getFpkid, pkid)
            )
        );
    }

    /**
     * 折汇汇率与基准汇率检测
     */
    @SaCheckPermission("system:settlements:edit")
    @PostMapping("/rate/check")
    public R<BigDecimal> rateCheck(@RequestBody IeSettlements settlements) {
        return R.ok(ieSettlementsService.rateCheck(settlements));
    }

    /**
     * 保存前校验
     */
    @SaCheckPermission({"system:settlements:add", "system:settlements:edit"})
    @PostMapping("/save/check")
    public R<List<IeSettlementsCheckVo>> beforeSaveCheck(@RequestBody JSONObject param) {
        return R.ok(ieSettlementsService.beforeSaveCheck(param));
    }

    /**
     * 计算释放保证金
     */
    @SaCheckPermission({"system:settlements:add", "system:settlements:edit"})
    @PostMapping("/calc/relamount")
    public R<BigDecimal> calcRelamount(@RequestBody JSONObject param) {
        return R.ok(ieSettlementsService.calcRelamount(param));
    }

    /**
     * 新增收汇水单
     */
    @SaCheckPermission("system:settlements:add")
    @Log(title = "收汇水单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IeSettlements> add(@RequestBody JSONObject param)  {
        return R.ok(ieSettlementsService.insertByBo(param));
    }

    /**
     * 修改收汇水单
     */
    @SaCheckPermission("system:settlements:edit")
    @Log(title = "收汇水单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IeSettlementsVo> edit(@RequestBody JSONObject param) {
        return R.ok(ieSettlementsService.updateByBo(param));
    }

    /**
     * 修改收汇水单折汇汇率
     */
    @SaCheckPermission("system:settlements:edit")
    @RepeatSubmit()
    @PutMapping("rate")
    public R<Void> updateRate(@RequestBody IeSettlements settlements) {
        ieSettlementsService.updateRate(settlements);
        return R.ok();
    }

    /**
     * 删除收汇水单
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:settlements:remove")
    @Log(title = "收汇水单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        ieSettlementsService.deleteWithValidByIds(List.of(pkids), true);
        return R.ok();
    }

    @SaCheckPermission("system:settlements:shenhe")
    @GetMapping("/shenhe/list")
    public TableDataInfo<IeSettlementsVo> auditList(IeSettlementsBo bo, PageQuery pageQuery) {
        return ieSettlementsService.queryPageList(bo, pageQuery);
    }

    /**
     * 审核
     */
    @SaCheckPermission("system:settlements:shenhe")
    @RepeatSubmit()
    @PostMapping("/shenhe/submit")
    public R<IeSettlements> audit(@RequestBody IeSettlements settlements) {
        ieSettlementsService.audit(settlements);
        return R.ok();
    }

    /**
     * 取消审核
     */
    @SaCheckPermission("system:settlements:shenhe")
    @RepeatSubmit()
    @PostMapping("/shenhe/cancel")
    public R<IeSettlements> cancelAudit(@RequestBody IeSettlements settlements) {
        ieSettlementsService.cancelAudit(settlements);
        return R.ok();
    }

}
