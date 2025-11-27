package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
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
import org.dromara.system.domain.vo.HhywImpnoticsVo;
import org.dromara.system.domain.bo.HhywImpnoticsBo;
import org.dromara.system.service.IHhywImpnoticsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口信用证
 * 前端访问路由地址为:/system/impnotics
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impnotics")
public class HhywImpnoticsController extends BaseController {

    private final IHhywImpnoticsService hhywImpnoticsService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询进口信用证列表
     */
    @SaCheckPermission("system:impnotics:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpnoticsVo> list(HhywImpnoticsBo bo, PageQuery pageQuery) {
        return hhywImpnoticsService.queryPageListEx(bo, pageQuery);
    }

    /**
     * 导出进口信用证列表
     */
    @SaCheckPermission("system:impnotics:export")
    @Log(title = "进口信用证", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpnoticsBo bo, HttpServletResponse response) {
        List<HhywImpnoticsVo> list = hhywImpnoticsService.queryList(bo);
        ExcelUtil.exportExcel(list, "进口信用证", HhywImpnoticsVo.class, response);
    }

    /**
     * 获取进口信用证详细信息
     *
     * @param ImpNoticsId 主键
     */
    @SaCheckPermission(value = {"system:impnotics:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ImpNoticsId}")
    public R<HhywImpnoticsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long ImpNoticsId) {
        return R.ok(hhywImpnoticsService.queryById(ImpNoticsId));
    }

    /**
     * 新增进口信用证
     */
    @SaCheckPermission("system:impnotics:add")
    @Log(title = "进口信用证", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywImpnoticsVo> add(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.insertByBo(param);
        return R.ok(vo);
    }

    /**
     * 修改进口信用证
     */
    @SaCheckPermission("system:impnotics:edit")
    @Log(title = "进口信用证", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywImpnoticsVo> edit(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.updateByBo(param);
        return R.ok(vo); // 返回 VO 对象
    }

    /**
     * 删除进口信用证
     *
     * @param
     */
    @SaCheckPermission("system:impnotics:remove")
    @Log(title = "进口信用证", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ImpNoticsIds}")
    public R<Void> remove(@PathVariable String ImpNoticsIds) {
        // 拆分成 ID 列表
        List<Long> ids = StrUtil.split(ImpNoticsIds, ",")
            .stream()
            .map(Long::parseLong)
            .toList();

        if (CollUtil.isEmpty(ids)) {
            return R.fail("请至少选择一条数据删除");
        }
        hhywImpnoticsService.deleteWithValidByIds(ids);

        return R.ok();
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:impnotics:audit")
    @Log(title = "信用证申请 - 提交审批", businessType = BusinessType.UPDATE)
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
    @SaCheckPermission("system:impnotics:audit")
    @Log(title = "信用证申请 - 撤销审批", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpnoticsService.auditcancel(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 进口信用证- 回填
     */
    @SaCheckPermission("system:impnotics:backfill")
    @Log(title = "进口信用证- 回填", businessType = BusinessType.UPDATE)
    @PostMapping("/backfill")
    public R<HhywImpnoticsVo> backfill(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.backfill1(param);
        return R.ok(vo);
    }

    /**
     * 进口信用证 - 回填修改
     */
    @SaCheckPermission("system:impnotics:backfill")
    @Log(title = "进口信用证- 回填修改", businessType = BusinessType.UPDATE)
    @PostMapping("/backfillUpdate")
    public R<HhywImpnoticsVo> backfillUpdate(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.backfillUpdate1(param);
        return R.ok(vo);
    }

    /**
     * 进口信用证回填列表（仅返回审批通过的）
     * @param bo 查询条件
     * @param pageQuery 分页参数
     * @return 分页数据
     */
    @SaCheckPermission("system:impnotics:listApproveds")
    @GetMapping("/listApproveds")
    public TableDataInfo<HhywImpnoticsVo> listApproved(HhywImpnoticsBo bo, PageQuery pageQuery) {
        bo.getParams().put("onlyApproved", true);
        return hhywImpnoticsService.queryPageListApply(bo, pageQuery);
    }







}
