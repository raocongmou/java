package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.IeVendorsQxbItemLogBo;
import org.dromara.system.domain.vo.IeVendorsQxbItemLogVo;
import org.dromara.system.service.IIeVendorsQxbItemLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 变更记录子
 * 前端访问路由地址为:/system/vendorsQxbItemLog
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsQxbItemLog")
public class IeVendorsQxbItemLogController extends BaseController {

    private final IIeVendorsQxbItemLogService ieVendorsQxbItemLogService;

    /**
     * 查询变更记录子列表
     */
    @SaCheckPermission("system:vendorsQxbLog:query")
    @GetMapping("/list")
    public TableDataInfo<IeVendorsQxbItemLogVo> list(IeVendorsQxbItemLogBo bo, PageQuery pageQuery) {
        return ieVendorsQxbItemLogService.queryPageList(bo, pageQuery);
    }

//    /**
//     * 导出变更记录子列表
//     */
//    @SaCheckPermission("system:vendorsQxbLog:export")
//    @Log(title = "变更记录子", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsQxbItemLogBo bo, HttpServletResponse response) {
//        List<IeVendorsQxbItemLogVo> list = ieVendorsQxbItemLogService.queryList(bo);
//        ExcelUtil.exportExcel(list, "变更记录子", IeVendorsQxbItemLogVo.class, response);
//    }

    /**
     * 获取变更记录子详细信息
     *
     * @param logid 主键
     */
    @SaCheckPermission("system:vendorsQxbLog:query")
    @GetMapping("/{logid}")
    public R<IeVendorsQxbItemLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long logid) {
        return R.ok(ieVendorsQxbItemLogService.queryById(logid));
    }

//    /**
//     * 新增变更记录子
//     */
//    @SaCheckPermission("system:vendorsQxbLog:add")
//    @Log(title = "变更记录子", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsQxbItemLogBo bo) {
//        return toAjax(ieVendorsQxbItemLogService.insertByBo(bo));
//    }

//    /**
//     * 修改变更记录子
//     */
//    @SaCheckPermission("system:vendorsQxbLog:edit")
//    @Log(title = "变更记录子", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsQxbItemLogBo bo) {
//        return toAjax(ieVendorsQxbItemLogService.updateByBo(bo));
//    }

//    /**
//     * 删除变更记录子
//     *
//     * @param logids 主键串
//     */
//    @SaCheckPermission("system:vendorsQxbLog:remove")
//    @Log(title = "变更记录子", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{logids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] logids) {
//        return toAjax(ieVendorsQxbItemLogService.deleteWithValidByIds(List.of(logids), true));
//    }
}
