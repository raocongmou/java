package org.dromara.system.controller;

import java.util.List;
import java.util.Map;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.HhywEmpcontractsaccept;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpcontractsVo;
import org.dromara.system.service.IHhywImpcontractsService;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.impl.HhywImpcontractsServiceImpl;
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
 * 进口订单受理（合作方）
 * 前端访问路由地址为:/system/empcontractsacceptN
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/empcontractsacceptN")
public class HhywEmpcontractsacceptNController extends BaseController {

    private final IHhywEmpcontractsacceptService hhywEmpcontractsacceptService;
    private final IHhywImpcontractsService hhywImpcontractsService;
    private final IIeFileprocessService ieFileprocessService;
    /**
     * 查询进口订单申请列表
     */
    @SaCheckPermission("system:empcontractsacceptN:list")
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
    @SaCheckPermission("system:empcontractsacceptN:export")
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
    @SaCheckPermission("system:empcontractsacceptN:query")
    @GetMapping("/{empOrderSid}")
    public R<HhywEmpcontractsacceptVo> getInfo(@NotNull(message = "主键不能为空")
                                               @PathVariable Long empOrderSid) {
        HhywEmpcontractsacceptVo vo = hhywEmpcontractsacceptService.selectDetail(empOrderSid); // 获取原始数据
        HhywEmpcontractsacceptVo bean = BeanUtil.toBean(vo, HhywEmpcontractsacceptVo.class);
        return R.ok(bean);
    }

    /**
     * 退回客户提交的订单受理申请
     */
    @SaCheckPermission("system:empcontractsacceptN:return")
    @Log(title = "进口订单受理申请 - 退回客户", businessType = BusinessType.UPDATE)
    @PostMapping("/returnApply")
    public R<Void> returnApply(@RequestBody JSONObject param) {
        Long empOrderSid = param.getLong("empOrderSid");
        String returnReason = param.getStr("returnReason"); // 退回原因
        if (empOrderSid == null) {
            return R.fail("主键 empOrderSid 不能为空");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywEmpcontractsacceptService.returnApply(empOrderSid, returnReason, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 不予受理某条订单受理申请
     */
    @SaCheckPermission("system:empcontractsacceptN:reject")
    @Log(title = "进口订单受理申请 - 不予受理", businessType = BusinessType.UPDATE)
    @PostMapping("/rejectApply")
    public R<Void> rejectApply(@RequestBody JSONObject param) {
        Long empOrderSid = param.getLong("empOrderSid");
        String rejectReason = param.getStr("returnReason"); // 不予受理原因
        if (empOrderSid == null) {
            return R.fail("主键 empOrderSid 不能为空");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywEmpcontractsacceptService.rejectApply(empOrderSid, rejectReason, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 提交订单受理申请
     * @param param
     * @return
     */
    @SaCheckPermission("system:empcontractsacceptN:accept")
    @Log(title = "进口订单受理申请 - 同意受理", businessType = BusinessType.UPDATE)
    @PostMapping("/accept")
    public R<Map<String, Object>> accept(@RequestBody JSONObject param) {
        Long empOrderSid = param.getLong("empOrderSid");
        if (empOrderSid == null) {
            return R.fail("主键 empOrderSid 不能为空");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        Map<String, Object> result = hhywEmpcontractsacceptService.acceptApply(empOrderSid, loginUser.getEmployeeid());
        return R.ok(result);
    }



    /**
     * 检查受理申请是否已生成进口订单
     * @param param JSON 参数（包含 empOrderSid）
     * @return 是否已存在 impordersid
     */
    @Log(title = "进口订单受理申请 - 校验是否已生成订单", businessType = BusinessType.OTHER)
    @PostMapping("/checkGenerated")
    public R<Boolean> checkIfGenerated(@RequestBody JSONObject param) {
        Long empOrderSid = param.getLong("empOrderSid");
        if (empOrderSid == null) {
            return R.fail("主键 empOrderSid 不能为空");
        }

        // 用 empOrderSid 查，而不是主键 impordersid
        LambdaQueryWrapper<HhywImpcontracts> query = Wrappers.lambdaQuery(HhywImpcontracts.class)
            .eq(HhywImpcontracts::getEmpOrderSid, empOrderSid);

        HhywImpcontracts contracts = hhywImpcontractsService.getOne(query);

        // 若没有查到，说明还没生成，返回 true（可以生成）
        boolean canGenerate = (contracts != null);
        return R.ok(canGenerate); // true 表示可以生成
    }





}
