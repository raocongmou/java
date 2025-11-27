package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IIeJiesuanSService;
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
import org.dromara.system.domain.vo.HandiaoVo;
import org.dromara.system.domain.bo.HandiaoBo;
import org.dromara.system.service.IHandiaoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 函调及代理证管理
 * 前端访问路由地址为:/system/handiao
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/handiao")
public class HandiaoController extends BaseController {

    private final IHandiaoService handiaoService;

    /**
     * 查询函调及代理证管理列表
     */
    @SaCheckPermission(value = {"system:handiao:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HandiaoVo> list(HandiaoBo bo, PageQuery pageQuery) {
        return handiaoService.queryPageList(bo, pageQuery);
    }

    /**
     * 选择发票号
     */
    @SaCheckPermission(value = {"system:handiao:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        return handiaoService.getInvoList(bo, pageQuery);
    }


    /**
     * 导出函调及代理证管理列表
     */
    @SaCheckPermission("system:handiao:export")
    @Log(title = "函调及代理证管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HandiaoBo bo, HttpServletResponse response) {
        List<HandiaoVo> list = handiaoService.queryList(bo);
        ExcelUtil.exportExcel(list, "函调及代理证管理", HandiaoVo.class, response);
    }

    /**
     * 获取函调及代理证管理详细信息
     *
     * @param hdid 主键
     */
    @SaCheckPermission(value = {"system:handiao:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{hdid}")
    public R<HandiaoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long hdid) {
        return R.ok(handiaoService.queryById(hdid));
    }

    /**
     * 新增函调及代理证管理
     */
    @SaCheckPermission("system:handiao:add")
    @Log(title = "函调及代理证管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HandiaoVo> add(@Validated(AddGroup.class) @RequestBody HandiaoBo bo) {
        if (ObjectUtil.isEmpty(bo.getEmpId())){
            bo.setEmpId(LoginHelper.getLoginUser().getEmployeeid());
        }
        handiaoService.insertByBo(bo);
        HandiaoVo handiaoVo = new HandiaoVo();
        handiaoVo.setHdid(bo.getHdid());
        handiaoVo.setInvoiceno(bo.getInvoiceno());
        return R.ok(handiaoVo);
    }

    /**
     * 修改函调及代理证管理
     */
    @SaCheckPermission("system:handiao:edit")
    @Log(title = "函调及代理证管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HandiaoVo> edit(@Validated(EditGroup.class) @RequestBody HandiaoBo bo) {
        handiaoService.updateByBo(bo);
        HandiaoVo handiaoVo = new HandiaoVo();
        handiaoVo.setHdid(bo.getHdid());
        handiaoVo.setInvoiceno(bo.getInvoiceno());
        return R.ok(handiaoVo);
    }

    /**
     * 删除函调及代理证管理
     *
     * @param hdids 主键串
     */
    @SaCheckPermission("system:handiao:remove")
    @Log(title = "函调及代理证管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{hdids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] hdids) {
        return toAjax(handiaoService.deleteWithValidByIds(List.of(hdids), true));
    }

    private final IIeJiesuanSService ieJiesuanSService;
    /**
     * 获取开票信息
     */
    @SaCheckPermission(value = {"system:handiao:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/kaipiaolist")
    public R<HashMap<String, Object>> kaipiaolist(@RequestParam Map<String, Object> map, PageQuery pageQuery) {
        pageQuery.setPageSize(-1);
        pageQuery.setPageNum(1);

        return R.ok(ieJiesuanSService.kaipiaolist(map, pageQuery));
    }
}
