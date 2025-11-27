package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IeWindControlsBo;
import org.dromara.system.domain.vo.IeWindControlsVo;
import org.dromara.system.service.IIeWindControlsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 风控单
 * 前端访问路由地址为:/system/windControls
 *
 * @author skype
 * @date 2025-03-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/windControls")
public class IeWindControlsController extends BaseController {

    private final IIeWindControlsService ieWindControlsService;

    /**
     * 查询风控单列表
     */
    @SaCheckPermission("system:windControls:query")
    @GetMapping("/list")
    public TableDataInfo<IeWindControlsVo> list(IeWindControlsBo bo, PageQuery pageQuery) {
        return ieWindControlsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出风控单列表
     */
    @SaCheckPermission("system:windControls:export")
    @Log(title = "风控单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeWindControlsBo bo, HttpServletResponse response) {
        List<IeWindControlsVo> list = ieWindControlsService.queryList(bo);
        ExcelUtil.exportExcel(list, "风控单", IeWindControlsVo.class, response);
    }

    /**
     * 获取风控单详细信息
     *
     * @param docid 主键
     */
    @SaCheckPermission("system:windControls:query")
    @GetMapping("/{docid}")
    public R<IeWindControlsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long docid) {
        return R.ok(ieWindControlsService.queryById(docid));
    }

    /**
     * 新增风控单
     */
    @SaCheckPermission("system:windControls:add")
    @Log(title = "风控单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Map<String,Object>> add(@Validated(AddGroup.class) @RequestBody IeWindControlsBo bo) {
        return R.ok("保存成功",ieWindControlsService.insertByBo(bo));
    }


    /**
     * 取消风控单审核
     */
    @SaCheckPermission("system:windControls:add")
    @Log(title = "风控单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/cancel/{docno}")
    public R<Void> cancelAudit( @PathVariable String docno) {
        return toAjax(ieWindControlsService.cancelAudit(docno));
    }

    /**
     * 风控单审核
     */
    @SaCheckPermission("system:windControls:audit")
    @Log(title = "风控单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/auditopinion")
    public R<Void> audit(  @Validated(EditGroup.class) @RequestBody IeWindControlsBo bo) {
        return toAjax(ieWindControlsService.audit(bo));
    }

    /**
     * 修改风控单
     */
    @SaCheckPermission("system:windControls:edit")
    @Log(title = "风控单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Map<String,Object>> edit(@Validated(EditGroup.class) @RequestBody IeWindControlsBo bo) {
        return R.ok("保存成功",ieWindControlsService.updateByBo(bo));
    }

    /**
     * 删除风控单
     *
     * @param docids 主键串
     */
    @SaCheckPermission("system:windControls:remove")
    @Log(title = "风控单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{docids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] docids) {
        return toAjax(ieWindControlsService.deleteWithValidByIds(List.of(docids), true));
    }


    /**
     * 查询单据号是否已经生成过风控单
     *
     * @param invoiceNo
     */
//    @SaCheckPermission("system:windControls:query")
    @GetMapping("/invoiceNo")
    public R<Boolean> selectWindControlsByInvoiceNo(String invoiceNo) {
        Boolean b = ieWindControlsService.selectWindControlsByInvoiceNo(invoiceNo);
        return R.ok("",b);
    }


//    @SaCheckPermission("system:windControls:query")
    @GetMapping("/vendorname")
    public R<Boolean> selectWindControlsByVendorname(String vendorname) {
        String b = ieWindControlsService.selectWindControlsByVendorname(vendorname);
        if(StringUtils.isNotEmpty( b)){
            return R.ok("往来单位"+ vendorname + "，已存在来源为"+ b+"的风控单，是否继续生成");
        }else {
            return R.ok("");
        }

    }
}
