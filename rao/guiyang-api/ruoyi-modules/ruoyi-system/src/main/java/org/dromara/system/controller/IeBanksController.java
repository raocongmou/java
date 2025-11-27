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
import org.dromara.system.domain.vo.IeBanksVo;
import org.dromara.system.domain.bo.IeBanksBo;
import org.dromara.system.service.IIeBanksService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 多账户
 * 前端访问路由地址为:/system/Banks
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/Banks")
public class IeBanksController extends BaseController {

    private final IIeBanksService ieBanksService;

    /**
     * 查询多账户列表
     */
    @SaCheckPermission(value = {"system:Banks:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeBanksVo> list(IeBanksBo bo, PageQuery pageQuery) {
        return ieBanksService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出多账户列表
//     */
//    @SaCheckPermission("system:Banks:export")
//    @Log(title = "多账户", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeBanksBo bo, HttpServletResponse response) {
//        List<IeBanksVo> list = ieBanksService.queryList(bo);
//        ExcelUtil.exportExcel(list, "多账户", IeBanksVo.class, response);
//    }

    /**
     * 获取多账户详细信息
     *
     * @param BandNo 主键
     */
    @SaCheckPermission(value = {"system:Banks:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{BandNo}")
    public R<IeBanksVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long BandNo) {
        return R.ok(ieBanksService.queryById(BandNo));
    }

//    /**
//     * 新增多账户
//     */
//    @SaCheckPermission("system:Banks:add")
//    @Log(title = "多账户", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeBanksBo bo) {
//        return toAjax(ieBanksService.insertByBo(bo));
//    }

//    /**
//     * 修改多账户
//     */
//    @SaCheckPermission("system:Banks:edit")
//    @Log(title = "多账户", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeBanksBo bo) {
//        return toAjax(ieBanksService.updateByBo(bo));
//    }

//    /**
//     * 删除多账户
//     *
//     * @param BandNos 主键串
//     */
//    @SaCheckPermission("system:Banks:remove")
//    @Log(title = "多账户", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{BandNos}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] BandNos) {
//        return toAjax(ieBanksService.deleteWithValidByIds(List.of(BandNos), true));
//    }
}
