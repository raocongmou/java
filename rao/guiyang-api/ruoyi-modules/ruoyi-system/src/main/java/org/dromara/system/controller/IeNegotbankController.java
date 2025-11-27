package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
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
import org.dromara.system.domain.bo.IeNegotbankBo;
import org.dromara.system.domain.vo.IeNegotbankVo;
import org.dromara.system.service.IIeNegotbankService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 【银行资料】
 * 前端访问路由地址为:/system/NegotBank
 *
 * @author Xsx
 * @date 2025-01-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/NegotBank")
public class IeNegotbankController extends BaseController {

    private final IIeNegotbankService ieNegotbankService;

    /**
     * 查询【银行资料】列表
     */
    @SaCheckPermission(value = {"system:NegotBank:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeNegotbankVo> list(IeNegotbankBo bo, PageQuery pageQuery) {
        return ieNegotbankService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【银行资料】列表
     */
    @SaCheckPermission("system:NegotBank:export")
    @Log(title = "【银行资料】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeNegotbankBo bo, HttpServletResponse response) {
        List<IeNegotbankVo> list = ieNegotbankService.queryList(bo);
        ExcelUtil.exportExcel(list, "【银行资料】", IeNegotbankVo.class, response);
    }

    /**
     * 获取【银行资料】详细信息
     *
     * @param NegoBankAbb 主键
     */
    @SaCheckPermission(value = {"system:NegotBank:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{NegoBankAbb}")
    public R<IeNegotbankVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String NegoBankAbb) {
        return R.ok(ieNegotbankService.queryById(NegoBankAbb));
    }

    /**
     * 新增【银行资料】
     */
    @SaCheckPermission("system:NegotBank:add")
    @Log(title = "【银行资料】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeNegotbankBo bo) {
        ieNegotbankService.insertByBo(bo);
        return R.ok();
    }

    /**
     * 修改【银行资料】
     */
    @SaCheckPermission("system:NegotBank:edit")
    @Log(title = "【银行资料】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeNegotbankBo bo) {
        ieNegotbankService.updateByBo(bo);
        return R.ok();
    }

    /**
     * 删除【银行资料】
     *
     * @param payload 主键串
     */
    @SaCheckPermission("system:NegotBank:remove")
    @Log(title = "【银行资料】", businessType = BusinessType.DELETE)
    @DeleteMapping()
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @RequestBody Map<String, List<String>> payload) {
        return toAjax(ieNegotbankService.deleteWithValidByIds(payload.get("ids"), true));
    }
}
