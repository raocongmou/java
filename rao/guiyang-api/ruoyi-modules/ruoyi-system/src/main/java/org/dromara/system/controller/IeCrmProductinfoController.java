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
import org.dromara.system.domain.vo.IeCrmProductinfoVo;
import org.dromara.system.domain.bo.IeCrmProductinfoBo;
import org.dromara.system.service.IIeCrmProductinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 客户商品
 * 前端访问路由地址为:/system/crmProductinfo
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/crmProductinfo")
public class IeCrmProductinfoController extends BaseController {

    private final IIeCrmProductinfoService ieCrmProductinfoService;

    /**
     * 查询客户商品列表
     */
    @SaCheckPermission(value = {"system:crmProductinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeCrmProductinfoVo> list(IeCrmProductinfoBo bo, PageQuery pageQuery) {
        return ieCrmProductinfoService.queryPageList(bo, pageQuery);
    }


    /**
     * 根据用户编号查询客户商品列表 比如SA306
     */
    @SaCheckPermission(value = {"system:crmProductinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/listByEmpno")
    public TableDataInfo<IeCrmProductinfoVo> listByEmpno(IeCrmProductinfoBo bo, PageQuery pageQuery) {
        return ieCrmProductinfoService.queryPageListByEmpno(bo, pageQuery);
    }



    /**
     * 导出客户商品列表
     */
    @SaCheckPermission("system:crmProductinfo:export")
    @Log(title = "客户商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCrmProductinfoBo bo, HttpServletResponse response) {
        List<IeCrmProductinfoVo> list = ieCrmProductinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "客户商品", IeCrmProductinfoVo.class, response);
    }

    /**
     * 获取客户商品详细信息
     *
     * @param mid 主键
     */
    @SaCheckPermission(value = {"system:crmProductinfo:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{mid}")
    public R<IeCrmProductinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long mid) {
        return R.ok(ieCrmProductinfoService.queryById(mid));
    }

    /**
     * 新增客户商品
     */
    @SaCheckPermission("system:crmProductinfo:add")
    @Log(title = "客户商品", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeCrmProductinfoBo bo) {
        return toAjax(ieCrmProductinfoService.insertByBo(bo));
    }

    /**
     * 修改客户商品
     */
    @SaCheckPermission("system:crmProductinfo:edit")
    @Log(title = "客户商品", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeCrmProductinfoBo bo) {
        return toAjax(ieCrmProductinfoService.updateByBo(bo));
    }

    /**
     * 删除客户商品
     *
     * @param mids 主键串
     */
    @SaCheckPermission("system:crmProductinfo:remove")
    @Log(title = "客户商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{mids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] mids) {
        return toAjax(ieCrmProductinfoService.deleteWithValidByIds(List.of(mids), true));
    }
}
