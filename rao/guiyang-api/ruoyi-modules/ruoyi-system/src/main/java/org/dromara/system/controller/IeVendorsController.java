package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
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
import org.dromara.system.domain.vo.IeVendorsVo;
import org.dromara.system.domain.bo.IeVendorsBo;
import org.dromara.system.service.IIeVendorsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内公司
 * 前端访问路由地址为:/system/vendors
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendors")
public class IeVendorsController extends BaseController {

    private final IIeVendorsService ieVendorsService;

    /**
     * 查询国内公司列表
     */
    @SaCheckPermission(value = {"system:vendors:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsVo> list(IeVendorsBo bo, PageQuery pageQuery) {
        return ieVendorsService.queryPageListV(bo, pageQuery);
//        return ieVendorsService.queryPageList(bo, pageQuery);
    }

    /**
     * 判断是否唯一
     */
    @SaCheckPermission(value = {"system:vendors:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/checkvendors")
    public R<Boolean> checkvendors(IeVendorsBo bo) {
        if (ObjectUtil.isEmpty(bo.getTaxno()) && ObjectUtil.isEmpty(bo.getConamec())){
            return R.ok(true);
        }
        if (ieVendorsService.checkvendors(bo)){
            return R.ok(true);
        }else{
            return R.ok(false);
        }
    }


    /**
     * 查询国内公司列表-采购合同专用
     */
    @SaCheckPermission(value = {"system:vendors:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/purchase")
    public TableDataInfo<IeVendorsVo> queryPageListByPurchase(IeVendorsBo bo, PageQuery pageQuery) {
        if (ObjectUtil.isEmpty(bo.getEmployeeId())){
            LoginUser loginUser = LoginHelper.getLoginUser();
            bo.setEmployeeId(loginUser.getEmployeeid());
        }
        return ieVendorsService.queryPageListByPurchase(bo, pageQuery);
//        return ieVendorsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内公司列表
     */
    @SaCheckPermission("system:vendors:export")
    @Log(title = "国内公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeVendorsBo bo, HttpServletResponse response) {
        List<IeVendorsVo> list = ieVendorsService.queryList(bo);
        ExcelUtil.exportExcel(list, "国内公司", IeVendorsVo.class, response);
    }

    /**
     * 获取国内公司详细信息
     *
     * @param vendorno 主键
     */
    @SaCheckPermission(value = {"system:vendors:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{vendorno}")
    public R<IeVendorsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String vendorno) {
        return R.ok(ieVendorsService.queryById(vendorno));
    }

    /**
     * 新增国内公司
     */
    @SaCheckPermission("system:vendors:add")
    @Log(title = "国内公司", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<String> add(@Validated(AddGroup.class) @RequestBody IeVendorsBo bo) {
        return R.ok("新增成功",ieVendorsService.insertByBo(bo));
    }

    /**
     * 修改国内公司
     */
    @SaCheckPermission("system:vendors:edit")
    @Log(title = "国内公司", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<String> edit(@Validated(EditGroup.class) @RequestBody IeVendorsBo bo) {
        return R.ok("更新成功",ieVendorsService.updateByBo(bo));
    }

    /**
     * 删除国内公司
     *
     * @param vendornos 主键串
     */
    @SaCheckPermission("system:vendors:remove")
    @Log(title = "国内公司", businessType = BusinessType.DELETE)
    @DeleteMapping("/{vendornos}")
    public R<Boolean> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] vendornos) {
        return R.ok(ieVendorsService.deleteWithValidByIds(List.of(vendornos), true));
    }



}
