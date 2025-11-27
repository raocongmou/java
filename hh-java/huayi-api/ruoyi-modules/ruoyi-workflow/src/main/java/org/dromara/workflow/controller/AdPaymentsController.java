package org.dromara.workflow.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.workflow.domain.vo.AdPaymentsVo;
import org.dromara.workflow.domain.bo.AdPaymentsBo;
import org.dromara.workflow.service.IAdPaymentsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 付款单流程审批
 * 前端访问路由地址为:/workflow/payments
 *
 * @author Xsx
 * @date 2024-11-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/payments")
public class AdPaymentsController extends BaseController {

    private final IAdPaymentsService adPaymentsService;

    /**
     * 查询付款单流程审批列表
     */
    @SaCheckPermission("workflow:payments:list")
    @GetMapping("/list")
    public TableDataInfo<AdPaymentsVo> list(AdPaymentsBo bo, PageQuery pageQuery) {
        return adPaymentsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出付款单流程审批列表
     */
    @SaCheckPermission("workflow:payments:export")
    @Log(title = "付款单流程审批", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AdPaymentsBo bo, HttpServletResponse response) {
        List<AdPaymentsVo> list = adPaymentsService.queryList(bo);
        ExcelUtil.exportExcel(list, "付款单流程审批", AdPaymentsVo.class, response);
    }

    /**
     * 获取付款单流程审批详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("workflow:payments:query")
    @GetMapping("/{id}")
    public R<AdPaymentsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(adPaymentsService.queryById(id));
    }

    /**
     * 新增付款单流程审批
     */
    @SaCheckPermission("workflow:payments:add")
    @Log(title = "付款单流程审批", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<AdPaymentsVo> add(@Validated(AddGroup.class) @RequestBody AdPaymentsBo bo) {
//        return toAjax(adPaymentsService.insertByBo(bo));
        return  R.ok(adPaymentsService.insertByBo(bo));
    }

    /**
     * 修改付款单流程审批
     */
    @SaCheckPermission("workflow:payments:edit")
    @Log(title = "付款单流程审批", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AdPaymentsBo bo) {
        return toAjax(adPaymentsService.updateByBo(bo));
    }

    /**
     * 删除付款单流程审批
     *
     * @param ids 主键串
     */
    @SaCheckPermission("workflow:payments:remove")
    @Log(title = "付款单流程审批", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(adPaymentsService.deleteWithValidByIds(List.of(ids), true));
    }
}
