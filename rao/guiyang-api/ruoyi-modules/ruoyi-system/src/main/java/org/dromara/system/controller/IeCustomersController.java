package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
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
import org.dromara.system.domain.vo.IeCustomersVo;
import org.dromara.system.domain.bo.IeCustomersBo;
import org.dromara.system.service.IIeCustomersService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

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
    @SaCheckPermission(value = {"system:foreign:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeCustomersVo> list(IeCustomersBo bo, PageQuery pageQuery) {
        return ieCustomersService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出境外客户信息列表
     */
    @SaCheckPermission("system:foreign:export")
    @Log(title = "境外客户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCustomersBo bo, HttpServletResponse response) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(Integer.MAX_VALUE);
        TableDataInfo<IeCustomersVo> data = ieCustomersService.queryPageList(bo, pageQuery);
        if(data==null || data.getRows()==null){
            throw new IllegalArgumentException("数据为空,无法导出");
        }
        List<IeCustomersVo> list =  data.getRows();
        ExcelUtil.exportExcel(list, "境外客户信息", IeCustomersVo.class, response);
    }

    /**
     * 获取境外客户信息详细信息
     *
     * @param custno 主键
     */
    @SaCheckPermission(value = {"system:foreign:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{custno}")
    public R<IeCustomersVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String custno) {
        return R.ok(ieCustomersService.queryById(custno));
    }




    /**
     *     根据公司名称查询是否已有相同名称的公司
     * @param companyName
     * @return
     */
    @SaCheckPermission(value = {"system:foreign:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/checkName")
    public R<?> queryByName(@RequestParam("companyName")  String companyName) {
        return R.ok(ieCustomersService.checkCompanyName(companyName));

    }


    /**
     * 根据简称获取境外客户信息详细信息
     *
     * @param bo
     * @return
     */
    @SaCheckPermission(value = {"system:foreign:query","system:basic:query"}, mode = SaMode.OR)
    @RepeatSubmit()
    @PostMapping("/getInfoByAbbreviation")
    public R<IeInvcontactinfoVo> getInfoByAbbreviation(IeCustomersBo bo) {

        return R.ok(ieCustomersService.getInfoByAbbreviation(bo));
    }



    /**
     * 新增境外客户信息
     */
    @SaCheckPermission("system:foreign:add")
    @Log(title = "境外客户信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<?> add(@Validated(AddGroup.class) @RequestBody IeCustomersBo bo) {
        String b = ieCustomersService.insertByBo(bo);

        return R.ok("保存成功", b);
    }

    /**
     * 修改境外客户信息
     */
    @SaCheckPermission("system:foreign:edit")
    @Log(title = "境外客户信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<?> edit(@Validated(EditGroup.class) @RequestBody IeCustomersBo bo) {
        String b = ieCustomersService.updateByBo(bo);
        return R.ok("保存成功", b);
    }

    /**
     * 删除境外客户信息
     *
     * @param custnos 主键串
     */
    @SaCheckPermission("system:foreign:remove")
    @Log(title = "境外客户信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{custnos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] custnos) {
        return toAjax(ieCustomersService.deleteWithValidByIds(List.of(custnos), true));
    }
}
