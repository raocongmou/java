package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IeCustomersBo;
import org.dromara.system.domain.vo.IeCustomersVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.dromara.system.service.IIeCustomersService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 境外客户信息
 * 前端访问路由地址为:/system/customers
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/customers")
public class IeCustomersController extends BaseController {

    private final IIeCustomersService ieCustomersService;

    /**
     * 查询境外客户信息列表
     */
    @SaCheckPermission("system:customers:query")
    @GetMapping("/list")
    public TableDataInfo<IeCustomersVo> list(IeCustomersBo bo, PageQuery pageQuery) {
        return ieCustomersService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出境外客户信息列表
     */
    @SaCheckPermission("system:customers:export")
    @Log(title = "境外客户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCustomersBo bo, HttpServletResponse response) {
        List<IeCustomersVo> list = ieCustomersService.queryList(bo);
        ExcelUtil.exportExcel(list, "境外客户信息", IeCustomersVo.class, response);
    }

    /**
     * 获取境外客户信息详细信息
     *
     * @param custno 主键
     */
    @SaCheckPermission("system:customers:query")
    @GetMapping("/{custno}")
    public R<IeCustomersVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String custno) {
        return R.ok(ieCustomersService.queryById(custno));
    }



    /**
     * 根据简称获取境外客户信息详细信息
     *
     * @param bo
     * @return
     */
    @RepeatSubmit()
    @PostMapping("/getInfoByAbbreviation")
    public R<IeInvcontactinfoVo> getInfoByAbbreviation(IeCustomersBo bo) {

        return R.ok(ieCustomersService.getInfoByAbbreviation(bo));
    }



    /**
     * 新增境外客户信息
     */
    @SaCheckPermission("system:customers:add")
    @Log(title = "境外客户信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeCustomersBo bo) {
        return toAjax(ieCustomersService.insertByBo(bo));
    }

    /**
     * 修改境外客户信息
     */
    @SaCheckPermission("system:customers:edit")
    @Log(title = "境外客户信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeCustomersBo bo) {
        return toAjax(ieCustomersService.updateByBo(bo));
    }

    /**
     * 删除境外客户信息
     *
     * @param custnos 主键串
     */
    @SaCheckPermission("system:customers:remove")
    @Log(title = "境外客户信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{custnos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] custnos) {
        return toAjax(ieCustomersService.deleteWithValidByIds(List.of(custnos), true));
    }
}
