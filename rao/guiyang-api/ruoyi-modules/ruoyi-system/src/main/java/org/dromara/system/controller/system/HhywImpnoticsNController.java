package org.dromara.system.controller.system;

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
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywCriditletterVo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.vo.HhywImpnoticmVo;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.system.domain.vo.HhywImpnoticsVo;
import org.dromara.system.domain.bo.HhywImpnoticsBo;
import org.dromara.system.service.IHhywImpnoticsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口到单
 * 前端访问路由地址为:/system/impnoticsN
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impnoticsN")
public class HhywImpnoticsNController extends BaseController {

    private final IHhywImpnoticsService hhywImpnoticsService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询进口到单列表
     */
    @SaCheckPermission(value = {"system:impnoticsN:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywImpnoticsVo> list(HhywImpnoticsBo bo, PageQuery pageQuery) {
        return hhywImpnoticsService.queryPageListEx1(bo, pageQuery);
    }

    /**
     * 导出进口到单列表
     */
    @SaCheckPermission("system:impnoticsN:export")
    @Log(title = "进口到单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpnoticsBo bo, HttpServletResponse response) {
        List<HhywImpnoticsVo> list = hhywImpnoticsService.queryList(bo);
        ExcelUtil.exportExcel(list, "进口到单", HhywImpnoticsVo.class, response);
    }

    /**
     * 获取进口到单详细信息
     *
     * @param ImpNoticsId 主键
     */
    @SaCheckPermission(value = {"system:impnoticsN:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{ImpNoticsId}")
    public R<HhywImpnoticsVo> getInfo(@NotNull(message = "主键不能为空")
                                      @PathVariable Long ImpNoticsId) {
        return R.ok(hhywImpnoticsService.queryById(ImpNoticsId));
    }

    /**
     * 新增进口到单
     */
    @SaCheckPermission("system:impnoticsN:add")
    @Log(title = "进口到单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywImpnoticsVo> add(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.insertByBo1(param);
        return R.ok(vo);
    }

    /**
     * 修改进口到单
     */
    @SaCheckPermission("system:impnoticsN:edit")
    @Log(title = "进口到单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywImpnoticsVo> edit(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.updateByBo1(param);
        return R.ok(vo); // 返回 VO 对象
    }

    /**
     * 删除进口到单
     *
     * @param
     */
    @SaCheckPermission("system:impnoticsN:remove")
    @Log(title = "进口到单", businessType = BusinessType.DELETE)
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

        // 构造 JSONObject 传入原 Service 方法
        JSONObject param = new JSONObject().set("ImpNoticsIds", ids);
        hhywImpnoticsService.deleteWithValidByIds1(param);

        return R.ok();
    }
    /**
     * 提交审批
     */
    @SaCheckPermission("system:impnoticsN:audit")
    @Log(title = "进口到单 - 提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpnoticsService.auditapply(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf, loginUser.getEmployeeid());


        return toAjax(true);
    }

    /**
     * 撤销审批
     */
    @SaCheckPermission("system:impnoticsN:audit")
    @Log(title = "进口到单 - 撤销审批", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywImpnoticsService.auditcancel(spf, loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 进口到单 - 回填
     */
    @SaCheckPermission("system:impnoticsN:backfill")
    @Log(title = "进口到单 - 回填", businessType = BusinessType.UPDATE)
    @PostMapping("/backfill")
    public R<HhywImpnoticsVo> backfill(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.backfill(param);
        return R.ok(vo);
    }

    /**
     * 进口到单 - 回填修改
     */
    @SaCheckPermission("system:impnoticsN:backfill")
    @Log(title = "进口到单 - 回填修改", businessType = BusinessType.UPDATE)
    @PostMapping("/backfillUpdate")
    public R<HhywImpnoticsVo> backfillUpdate(@RequestBody JSONObject param) {
        HhywImpnoticsVo vo = hhywImpnoticsService.backfillUpdate(param);
        return R.ok(vo);
    }

    /**
     * 进口到单回填列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission("system:impnoticsN:listApproved")
    @GetMapping("/impnotics/listApproved")
    public TableDataInfo<HhywImpnoticsVo> listApproved(HhywImpnoticsBo bo, PageQuery pageQuery) {
        bo.getParams().put("onlyApproved", true);
        return hhywImpnoticsService.queryPageListApply1(bo, pageQuery);
    }


    /**
     * 进口到单商品明细查询
     * @param
     * @param pageQuery
     * @return
     */

    @SaCheckPermission("system:impnoticsN:unfinishedItems")
    @GetMapping("/unfinishedItems")
    public TableDataInfo<HhywImpnoticsVo> unfinishedItems(HhywImpnoticsBo bo,PageQuery pageQuery) {
        if (pageQuery.getPageNum() == null) pageQuery.setPageNum(1);
        if (pageQuery.getPageSize() == null) pageQuery.setPageSize(50);
        return hhywImpnoticsService.queryUnfinishedItemsPage(bo, pageQuery);
    }

    /**
     * 刷新入库状态
     * @param param
     * @return
     */
    @Log(title = "进口到单 - 回写入库标记等", businessType = BusinessType.UPDATE)
    @PostMapping("/refreshCheckinStatus")
    public R<Void> refreshCheckinStatus(@RequestBody JSONObject param) {
        Long impnoticsId = param.getLong("impnoticsId");
        if (impnoticsId == null) {
            return R.fail("参数 impnoticsId 不能为空");
        }

        try {
            hhywImpnoticsService.refreshCheckinStatus(impnoticsId);
            return R.ok("入库状态刷新成功");
        } catch (Exception e) {
            return R.fail("刷新失败：" + e.getMessage());
        }
    }

    /**
     * 获取进口订单商品明细详细信息
     *
     * @param impordersid 主键
     */
    @SaCheckPermission(value = {"system:impnoticsN:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getOrderDetail")
    public TableDataInfo<HhywImpcontractmVo> getDetailByImpordersid(
        @RequestParam("ImpNoticsId") Long impordersid,
        PageQuery pageQuery) {
        return hhywImpnoticsService.getDetailByImpordersid(impordersid, pageQuery);
    }
    /**
     *获取该订单下的信用证信息 取第一条
     * @return
     */
    @PostMapping("/getFirstCriditByOrderId")
    public R<HhywCriditletterVo> getFirstCriditByOrderId(@RequestBody JSONObject param) {
        HhywCriditletterVo vo = hhywImpnoticsService.getFirstCriditByOrderId(param);
        return R.ok(vo);
    }

}
