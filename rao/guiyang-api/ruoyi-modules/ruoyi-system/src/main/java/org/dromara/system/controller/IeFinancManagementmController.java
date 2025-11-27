package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.utils.StringUtils;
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
import org.dromara.system.domain.vo.IeFinancManagementmVo;
import org.dromara.system.domain.bo.IeFinancManagementmBo;
import org.dromara.system.service.IIeFinancManagementmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 还款明细
 * 前端访问路由地址为:/system/financManagementm
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/financManagementm")
public class IeFinancManagementmController extends BaseController {

    private final IIeFinancManagementmService ieFinancManagementmService;

    /**
     * 查询还款明细列表
     */
    @SaCheckPermission(value = {"system:financManagements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeFinancManagementmVo> list(IeFinancManagementmBo bo, PageQuery pageQuery) {
        TableDataInfo<IeFinancManagementmVo> ieFinancManagementmVoTableDataInfo = ieFinancManagementmService.queryPageList(bo, pageQuery);
        return ieFinancManagementmVoTableDataInfo;
    }

    /**
     * 导出还款明细列表
     */
    @SaCheckPermission("system:financManagements:export")
    @Log(title = "还款明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeFinancManagementmBo bo, HttpServletResponse response) {
        List<IeFinancManagementmVo> list = ieFinancManagementmService.queryList(bo);
        ExcelUtil.exportExcel(list, "还款明细", IeFinancManagementmVo.class, response);
    }

    /**
     * 获取还款明细详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:financManagements:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeFinancManagementmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieFinancManagementmService.queryById(pkid));
    }

    /**
     * 新增还款明细
     */
    @SaCheckPermission("system:financManagements:add")
    @Log(title = "还款明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeFinancManagementmBo bo) {
        return toAjax(ieFinancManagementmService.insertByBo(bo));
    }

    /**
     * 修改还款明细
     */
    @SaCheckPermission("system:financManagements:edit")
    @Log(title = "还款明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeFinancManagementmBo bo) {
        return toAjax(ieFinancManagementmService.updateByBo(bo));
    }

    /**
     * 删除还款明细
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:financManagements:remove")
    @Log(title = "还款明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieFinancManagementmService.deleteWithValidByIds(List.of(pkids), true));
    }

    /**
     * 融资管理-付款单
     *
     * @param pkid 主键串
     */
    @SaCheckPermission("system:financManagements:edit")
    @Log(title = "融资管理-付款单", businessType = BusinessType.OTHER)
    @PostMapping("/payment/{pkid}")
    @RepeatSubmit()
    public R paymentByPkid(@PathVariable("pkid") Long pkid) {
        String payNo = ieFinancManagementmService.paymentByPkid(pkid);
        if (StringUtils.isNotEmpty(payNo)) {
            return R.ok("新增付款单成功", payNo);
        } else {
            return R.fail("新增付款单失败");
        }
    }


}
