package org.dromara.system.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpnoticsVo;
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
import org.dromara.system.domain.vo.HhywImpinvSettlesVo;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.system.service.IHhywImpinvSettlesService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 代理进口结算单主表
 * 前端访问路由地址为:/system/impinvSettles
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impinvSettles")
public class HhywImpinvSettlesController extends BaseController {

    private final IHhywImpinvSettlesService hhywImpinvSettlesService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询代理进口结算单主表列表
     */
    @SaCheckPermission("system:impinvSettles:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpinvSettlesVo> list(HhywImpinvSettlesBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setEmployeeid(1989L);
        }
        return hhywImpinvSettlesService.getSettlesList(loginUser.getEmployeeid().intValue(), bo, pageQuery);
    }



    /**
     * 导出代理进口结算单主表列表
     */
    @SaCheckPermission("system:impinvSettles:export")
    @Log(title = "代理进口结算单主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpinvSettlesBo bo, HttpServletResponse response) {
        List<HhywImpinvSettlesVo> list = hhywImpinvSettlesService.queryList(bo);
        ExcelUtil.exportExcel(list, "代理进口结算单主表", HhywImpinvSettlesVo.class, response);
    }

    /**
     * 获取代理进口结算单主表详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:impinvSettles:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywImpinvSettlesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(hhywImpinvSettlesService.queryById(pkid));
    }

    /**
     * 新增代理进口结算单主表
     */
    @SaCheckPermission("system:impinvSettles:add")
    @Log(title = "代理进口结算单主表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywImpinvSettlesVo> add(@RequestBody JSONObject param) {
        HhywImpinvSettlesVo vo = hhywImpinvSettlesService.insertByBo(param);
        return R.ok(vo);
    }

    /**
     * 修改代理进口结算单主表
     */
    @SaCheckPermission("system:impinvSettles:edit")
    @Log(title = "代理进口结算单主表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywImpinvSettlesVo> edit(@RequestBody JSONObject param) {
        HhywImpinvSettlesVo vo = hhywImpinvSettlesService.updateByBo(param);
        return R.ok(vo);
    }

    /**
     * 删除代理进口结算单主表
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:impinvSettles:remove")
    @Log(title = "代理进口结算单主表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        List<Long> ids = Arrays.asList(pkids);  // 直接转 List

        if (CollUtil.isEmpty(ids)) {
            return R.fail("请至少选择一条数据删除");
        }

        hhywImpinvSettlesService.deleteWithValidByIds(ids);
        return R.ok();
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:impinvSettles:audit")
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
    @SaCheckPermission("system:impinvSettles:audit")
    @Log(title = "代理进口结算单 - 撤销审批", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpnoticsService.auditcancel(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 获取财务相关金额信息，用于前端计算用
     * 返回字段包括：amount1（进口订单金额）、amount2（信用证合计）、amount3（到单金额）、amount4（付款金额）、rmbexchrate（信用证汇率）
     * @param param 入参必须包含 docid（进口订单ID）
     * @return Map 包含所有金额和汇率原始数据
     */

    @PostMapping("/getFinanceAmountInfo")
    public R<Map<String, Object>> getFinanceAmountInfo(@RequestBody JSONObject param) {
        return R.ok(hhywImpinvSettlesService.getFinanceAmountsByDocid(param));
    }


    /**
     * 查询引用的收款明细子表列表
     */
    @GetMapping("/getRefSubListByDocno")
    public R<Map<String, Object>>  getRefSubListByDocno(@RequestParam Map<String, Object> params) {
        JSONObject jsonParam = new JSONObject(params);
        Map<String, Object> list = hhywImpinvSettlesService.getRefSubListByDocno(jsonParam);
        return R.ok(list);
    }



}
