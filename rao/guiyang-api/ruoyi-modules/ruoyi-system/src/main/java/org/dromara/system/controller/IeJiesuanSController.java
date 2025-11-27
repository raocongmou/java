package org.dromara.system.controller;

import java.util.*;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.convert.Convert;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.IeJesuanPayBo;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.excelvo.XinwlzExcelVo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeJiesuanSService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

/**
 * 出口结算单
 * 前端访问路由地址为:/system/jiesuanS
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/jiesuanS")
public class IeJiesuanSController extends BaseController {

    private final IIeJiesuanSService ieJiesuanSService;
    //    private final VIeJiesuanSService vIeJiesuanSService;
    private final IIeFileprocessService ieFileprocessService;


    /**
     * 查询出口单证
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        return ieJiesuanSService.getInvoList(bo, pageQuery);
    }

    /**
     * 查询出口结算单列表
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeJiesuanSVo> list(IeJiesuanSBo bo, PageQuery pageQuery) {

        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        return ieJiesuanSService.getlist(Convert.toInt(loginUser.getEmployeeid()), bo, pageQuery);
    }


    /**
     * 获取开票金额列表
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/kaipiaolist")
    public R<HashMap<String, Object>> kaipiaolist(@RequestParam Map<String, Object> map, PageQuery pageQuery) {
        return R.ok(ieJiesuanSService.kaipiaolist(map, pageQuery));
    }

    /**
     * 添加付款信息的选择列表
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/fkxxlistforadd")
    public TableDataInfo<HashMap<String, Object>> fkxxlistforadd(@RequestParam Map<String, Object> map, PageQuery pageQuery) {
        return ieJiesuanSService.fkxxlistforadd(map, pageQuery);
    }

    /**
     * 获取付款信息列表
     */

    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/fukuanxinxi")
    public TableDataInfo<LinkedHashMap<String, Object>> fukuanxinxi(IeJesuanPayBo bo, PageQuery pageQuery) {
        return ieJiesuanSService.fukuanxinxi(bo, pageQuery);
    }


    /**
     * 获取费用明细列表
     */

    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/feiyong")
    public TableDataInfo<LinkedHashMap<String, Object>> feiyong(@RequestParam Map<String, Object> map, PageQuery pageQuery) {
        return ieJiesuanSService.feiyong(map, pageQuery);
    }


    /**
     * 获取其他费用
     */

    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/qitafeiyong")
    public LinkedHashMap<String, Object> qitafeiyong(@RequestParam Map<String, Object> map) {
        return ieJiesuanSService.qitafeiyong(map);
    }


    /**
     * 导出出口结算单列表
     */
    @SaCheckPermission("system:jiesuanS:export")
    @Log(title = "出口结算单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeJiesuanSBo bo, HttpServletResponse response) {
        List<IeJiesuanSVo> list = ieJiesuanSService.queryList(bo);
        ExcelUtil.exportExcel(list, "出口结算单", IeJiesuanSVo.class, response);
    }

    /**
     * 获取出口结算单详细信息
     *
     * @param SID 主键
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{SID}")
    public R<IeJiesuanSVo> getInfo(@NotNull(message = "主键不能为空")
                                   @PathVariable Long SID) {

        return R.ok(ieJiesuanSService.queryById(SID));
    }

    /**
     * 新增出口结算单
     */
    @SaCheckPermission("system:jiesuanS:add")
    @Log(title = "出口结算单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/add")
    public R<HashMap<String, Object>> add(@RequestBody JSONObject param) {
        R<HashMap<String, Object>> add = ieJiesuanSService.add(param);
//        ieJiesuanSService.updatetsstatus(Convert.toLong(add.getData().get("SID")));
        return add;
    }

    /**
     * 修改出口结算单
     */
    @SaCheckPermission("system:jiesuanS:edit")
    @Log(title = "出口结算单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/edit")
    public R<HashMap<String, Object>> edit(@RequestBody JSONObject param) {
        return ieJiesuanSService.edit(param);
//        return toAjax(ieJiesuanSService.updateByBo(bo));
    }

    /**
     * 删除出口结算单
     *
     * @param SIDs 主键串
     */
    @SaCheckPermission("system:jiesuanS:remove")
    @Log(title = "出口结算单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{SIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] SIDs) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieJiesuanSService.deleteBySids(List.of(SIDs), loginUser.getEmployeeid());
//        ieJiesuanSService.deleteWithValidByIds(List.of(SIDs), true);
        return toAjax(1);
    }


    /**
     * 获取发票信息
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getFP")
    public R<Map<String, Object>> getFpinfo(@NotNull(message = "发票号不能为空")
                                            @RequestParam String InvoiceNo) {
        return R.ok(ieJiesuanSService.getFpinfo(InvoiceNo));
    }

    /**
     * 新往来账初始化接口， 打开页面的时候需要请求一次这个接口
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @Log(title = "新往来账初始化", businessType = BusinessType.UPDATE)
    @GetMapping("/initxinwlz")
    public R<Void> initxinwlz(@NotNull(message = "客户id不能为空") @RequestParam Integer EmployeeId) {
        Boolean res = ieJiesuanSService.initxinwlz(EmployeeId, "");
        return R.ok(res ? "初始化成功" : "初始化失败");
    }


    /**
     * 获取新往来账信息
     *
     * @param EmployeeId 合作方ID
     * @param isall      是否查询所有， 0 减去结转后的， 1 不减去结转，查询全部
     * @param pageQuery  分页信息
     * @return
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/xinwlz")
    public TableDataInfo<HashMap<String, Object>> getxinwlz(@NotNull(message = "客户id不能为空")
                                                            @RequestParam Integer EmployeeId,
                                                            @RequestParam Integer isall,
                                                            PageQuery pageQuery) {
        return ieJiesuanSService.getxinwlz(EmployeeId, pageQuery, isall);
    }

    /**
     * 获取新往来账统计信息
     *
     * @param EmployeeId 合作方ID
     * @param isall      是否查询所有， 0 减去结转后的， 1 不减去结转，查询全部
     * @return
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/xinwlzTotal")
    public R<HashMap<String, Object>> getxinwlzTotal(@NotNull(message = "客户id不能为空")
                                                     @RequestParam Integer EmployeeId,
                                                     @RequestParam Integer isall) {
        return R.ok(ieJiesuanSService.getxinwlzTotal(EmployeeId, isall));
    }

    /**
     * 导出新往来账
     *
     * @param EmployeeId 合作方ID
     * @param isall      是否查询所有， 0 减去结转后的， 1 不减去结转，查询全部
     * @param response
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @PostMapping("/xinwlzexport")
    public void xinwlzexport(@NotNull(message = "客户id不能为空")
                             @RequestParam Integer EmployeeId, @RequestParam Integer isall, HttpServletResponse response) {

        HashMap<String, Object> res = ieJiesuanSService.xinwlzexport(EmployeeId, isall);
        List<XinwlzExcelVo> list = (List<XinwlzExcelVo>) res.get("xinwlzExcelVos");
        ArrayList<LinkedHashMap<String, String>> header = (ArrayList<LinkedHashMap<String, String>>) res.get("header");
        ExcelUtil.exportExcel(list, header, "新往来账导出", XinwlzExcelVo.class, response);
    }


    /**
     * 获取发票往来账信息
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/fpwlz")
    public R<Map<String, Object>> getfpwlz(@NotNull(message = "客户id不能为空")
                                           @RequestParam Integer EmployeeId) {
        return R.ok(ieJiesuanSService.getfpwlz(EmployeeId));
    }


    /**
     * 保存前的检查
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @PostMapping("/checkBfSave")
    public R<List<HashMap<String, Object>>> checkBfSave(@RequestBody JSONObject map) {
//        JSONObject parseObj = JSONUtil.parseObj(map);
        return R.ok(ieJiesuanSService.checkBfSave(map));
    }

    /**
     * 执行审批前检查
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @PostMapping("/checkBfAudit")
    public R<List<HashMap<String, Object>>> checkBfAudit(@RequestBody JSONObject map) {
        return R.ok(ieJiesuanSService.checkBfAudit(map));
    }

    /**
     * 申请审批前检查
     */
    @SaCheckPermission(value = {"system:jiesuanS:query","system:basic:query"}, mode = SaMode.OR)
    @Log(title = "出口结算单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/checkBfApproval")
    public R<List<HashMap<String, Object>>> checkBfApproval(@RequestBody JSONObject param) {

        return R.ok(ieJiesuanSService.checkBfApproval(param));
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:jiesuanS:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieJiesuanSService.auditapply(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 申请撤销
     */
    @SaCheckPermission("system:jiesuanS:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieJiesuanSService.auditcancel(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }


}
