package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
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
import org.dromara.system.domain.vo.IeCrmCustomersVo;
import org.dromara.system.domain.bo.IeCrmCustomersBo;
import org.dromara.system.service.IIeCrmCustomersService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 客户资料
 * 前端访问路由地址为:/system/crmCustomers
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/crmCustomers")
public class IeCrmCustomersController extends BaseController {

    private final IIeCrmCustomersService ieCrmCustomersService;

    /**
     * 查询客户资料列表
     */
    @SaCheckPermission(value = {"system:crmCustomers:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeCrmCustomersVo> list(IeCrmCustomersBo bo, PageQuery pageQuery) {
        return ieCrmCustomersService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出客户资料列表
     */
    @SaCheckPermission("system:crmCustomers:export")
    @Log(title = "客户资料", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCrmCustomersBo bo, HttpServletResponse response) {
        List<IeCrmCustomersVo> list = ieCrmCustomersService.queryList(bo);
        ExcelUtil.exportExcel(list, "客户资料", IeCrmCustomersVo.class, response);
    }

    /**
     * 获取客户资料详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:crmCustomers:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeCrmCustomersVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieCrmCustomersService.queryById(pkid));
    }

    /**
     * 新增客户资料
     */
    @SaCheckPermission("system:crmCustomers:add")
    @Log(title = "客户资料", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeCrmCustomersBo bo) {
        return toAjax(ieCrmCustomersService.insertByBo(bo));
    }

    /**
     * 修改客户资料
     */
    @SaCheckPermission("system:crmCustomers:edit")
    @Log(title = "客户资料", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeCrmCustomersBo bo) {
        return toAjax(ieCrmCustomersService.updateByBo(bo));
    }

    /**
     * 删除客户资料
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:crmCustomers:remove")
    @Log(title = "客户资料", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieCrmCustomersService.deleteWithValidByIds(List.of(pkids), true));
    }
}
