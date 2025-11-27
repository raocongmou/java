package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.IeVendorsQxbLogBo;
import org.dromara.system.domain.vo.IeVendorsQxbLogVo;
import org.dromara.system.service.IIeVendorsQxbLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 变更记录
 * 前端访问路由地址为:/system/vendorsQxbLog
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vendorsQxbLog")
public class IeVendorsQxbLogController extends BaseController {

    private final IIeVendorsQxbLogService ieVendorsQxbLogService;

    /**
     * 查询变更记录列表
     */
    @SaCheckPermission(value = {"system:vendorsQxbLog:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeVendorsQxbLogVo> list(IeVendorsQxbLogBo bo, PageQuery pageQuery) {
        return ieVendorsQxbLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询是否有未读数据
     */
    @SaCheckPermission(value = {"system:vendorsQxbLog:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/hasReadDatas/{eid}")
    public R<Boolean> hasReadDatas(@NotNull(message = "eid不能为空")
                                                     @PathVariable String eid) {
        return R.ok(ieVendorsQxbLogService.hasReadDatas(eid));
    }

//    /**
//     * 导出变更记录列表
//     */
//    @SaCheckPermission("system:vendorsQxbLog:export")
//    @Log(title = "变更记录", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeVendorsQxbLogBo bo, HttpServletResponse response) {
//        List<IeVendorsQxbLogVo> list = ieVendorsQxbLogService.queryList(bo);
//        ExcelUtil.exportExcel(list, "变更记录", IeVendorsQxbLogVo.class, response);
//    }

    /**
     * 获取变更记录详细信息
     *
     * @param logid 主键
     */
    @SaCheckPermission(value = {"system:vendorsQxbLog:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{logid}")
    public R<IeVendorsQxbLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long logid) {
        return R.ok(ieVendorsQxbLogService.queryById(logid));
    }

//    /**
//     * 新增变更记录
//     */
//    @SaCheckPermission("system:vendorsQxbLog:add")
//    @Log(title = "变更记录", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeVendorsQxbLogBo bo) {
//        return toAjax(ieVendorsQxbLogService.insertByBo(bo));
//    }
//
//    /**
//     * 修改变更记录
//     */
//    @SaCheckPermission("system:vendorsQxbLog:edit")
//    @Log(title = "变更记录", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeVendorsQxbLogBo bo) {
//        return toAjax(ieVendorsQxbLogService.updateByBo(bo));
//    }
//
//    /**
//     * 删除变更记录
//     *
//     * @param logids 主键串
//     */
//    @SaCheckPermission("system:vendorsQxbLog:remove")
//    @Log(title = "变更记录", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{logids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] logids) {
//        return toAjax(ieVendorsQxbLogService.deleteWithValidByIds(List.of(logids), true));
//    }


    @SaCheckPermission("system:vendorsQxbLog:edit")
    @PostMapping("read/{eid}")
    public int readChange(@PathVariable("eid") String eid, Long readMan) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        return ieVendorsQxbLogService.readChange(eid,loginUser.getEmployeeid().longValue());
    }
}
