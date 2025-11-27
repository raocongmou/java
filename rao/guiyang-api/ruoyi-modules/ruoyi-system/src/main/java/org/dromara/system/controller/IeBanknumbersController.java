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
import org.dromara.system.domain.vo.IeBanknumbersVo;
import org.dromara.system.domain.bo.IeBanknumbersBo;
import org.dromara.system.service.IIeBanknumbersService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 开户行
 * 前端访问路由地址为:/system/banknumbers
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/banknumbers")
public class IeBanknumbersController extends BaseController {

    private final IIeBanknumbersService ieBanknumbersService;

    /**
     * 查询开户行列表
     */
    @SaCheckPermission(value = {"system:banknumbers:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeBanknumbersVo> list(IeBanknumbersBo bo, PageQuery pageQuery) {
        return ieBanknumbersService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出开户行列表
//     */
//    @SaCheckPermission("system:banknumbers:export")
//    @Log(title = "开户行", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeBanknumbersBo bo, HttpServletResponse response) {
//        List<IeBanknumbersVo> list = ieBanknumbersService.queryList(bo);
//        ExcelUtil.exportExcel(list, "开户行", IeBanknumbersVo.class, response);
//    }

    /**
     * 获取开户行详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:banknumbers:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeBanknumbersVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieBanknumbersService.queryById(pkid));
    }

//    /**
//     * 新增开户行
//     */
//    @SaCheckPermission("system:banknumbers:add")
//    @Log(title = "开户行", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeBanknumbersBo bo) {
//        return toAjax(ieBanknumbersService.insertByBo(bo));
//    }
//
//    /**
//     * 修改开户行
//     */
//    @SaCheckPermission("system:banknumbers:edit")
//    @Log(title = "开户行", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeBanknumbersBo bo) {
//        return toAjax(ieBanknumbersService.updateByBo(bo));
//    }
//
//    /**
//     * 删除开户行
//     *
//     * @param pkids 主键串
//     */
//    @SaCheckPermission("system:banknumbers:remove")
//    @Log(title = "开户行", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{pkids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] pkids) {
//        return toAjax(ieBanknumbersService.deleteWithValidByIds(List.of(pkids), true));
//    }
}
