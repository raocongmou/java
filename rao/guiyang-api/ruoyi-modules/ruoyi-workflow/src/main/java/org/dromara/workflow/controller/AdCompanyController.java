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
import org.dromara.workflow.domain.vo.AdCompanyVo;
import org.dromara.workflow.domain.bo.AdCompanyBo;
import org.dromara.workflow.service.IAdCompanyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 服务商审批
 * 前端访问路由地址为:/system/company
 *
 * @author xsx
 * @date 2024-11-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/companyapprove")
public class AdCompanyController extends BaseController {

    private final IAdCompanyService adCompanyService;

    /**
     * 查询服务商审批列表
     */
    @SaCheckPermission("system:companyapprove:list")
    @GetMapping("/list")
    public TableDataInfo<AdCompanyVo> list(AdCompanyBo bo, PageQuery pageQuery) {
        return adCompanyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出服务商审批列表
     */
    @SaCheckPermission("system:companyapprove:export")
    @Log(title = "服务商审批", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AdCompanyBo bo, HttpServletResponse response) {
        List<AdCompanyVo> list = adCompanyService.queryList(bo);
        ExcelUtil.exportExcel(list, "服务商审批", AdCompanyVo.class, response);
    }

    /**
     * 获取服务商审批详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:companyapprove:query")
    @GetMapping("/{id}")
    public R<AdCompanyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(adCompanyService.queryById(id));
    }

    /**
     * 新增服务商审批
     */
    @SaCheckPermission("system:companyapprove:add")
    @Log(title = "服务商审批", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<AdCompanyVo> add(@Validated(AddGroup.class) @RequestBody AdCompanyBo bo) {
//        return toAjax(adCompanyService.insertByBo(bo));
        return R.ok(adCompanyService.insertByBo(bo));
    }

    /**
     * 修改服务商审批
     */
    @SaCheckPermission("system:companyapprove:edit")
    @Log(title = "服务商审批", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<AdCompanyVo> edit(@Validated(EditGroup.class) @RequestBody AdCompanyBo bo) {
//        return toAjax(adCompanyService.updateByBo(bo));
        return R.ok(adCompanyService.updateByBo(bo));
    }

    /**
     * 删除服务商审批
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:companyapprove:remove")
    @Log(title = "服务商审批", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(adCompanyService.deleteWithValidByIds(List.of(ids), true));
    }
}
