package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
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
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.IeContactBlacklistBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeContactBlacklistVo;
import org.dromara.system.service.IIeContactBlacklistService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 合作商黑名单
 * 前端访问路由地址为:/system/contactBlacklist
 *
 * @author Xsx
 * @date 2025-02-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/contactBlacklistHZSHMD")
public class IeContactBlacklistHZSHMDController extends BaseController {

    private final IIeContactBlacklistService ieContactBlacklistService;

    /**
     * 查询合作商黑名单客户列表
     */
    @SaCheckPermission(value = {"system:contactBlacklistHZSHMD:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeContactBlacklistVo> list(IeContactBlacklistBo bo, PageQuery pageQuery) {
        return ieContactBlacklistService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合作商黑名单客户列表
     */
    @SaCheckPermission("system:contactBlacklistHZSHMD:export")
    @Log(title = "合作商黑名单客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeContactBlacklistBo bo, HttpServletResponse response) {
        List<IeContactBlacklistVo> list = ieContactBlacklistService.queryList(bo);
        ExcelUtil.exportExcel(list, "合作商黑名单客户", IeContactBlacklistVo.class, response);
    }

    /**
     * 获取合作商黑名单客户详细信息
     *
     * @param docid 主键
     */
    @SaCheckPermission(value = {"system:contactBlacklistHZSHMD:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{docid}")
    public R<IeContactBlacklistVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long docid) {
        return R.ok(ieContactBlacklistService.queryById(docid));
    }

    /**
     * 新增合作商黑名单客户
     */
    @SaCheckPermission("system:contactBlacklistHZSHMD:add")
    @Log(title = "合作商黑名单客户", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody IeContactBlacklistBo bo) {
        return R.ok("新增成功",ieContactBlacklistService.insertByBo(bo));
    }

    /**
     * 修改合作商黑名单客户
     */
    @SaCheckPermission("system:contactBlacklistHZSHMD:edit")
    @Log(title = "合作商黑名单客户", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Long> edit(@Validated(EditGroup.class) @RequestBody IeContactBlacklistBo bo) {
        return R.ok("更新成功",ieContactBlacklistService.updateByBo(bo));
    }

    /**
     * 删除合作商黑名单客户
     *
     * @param docids 主键串
     */
    @SaCheckPermission("system:contactBlacklistHZSHMD:remove")
    @Log(title = "合作商黑名单客户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{docids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] docids) {
        return toAjax(ieContactBlacklistService.deleteWithValidByIds(List.of(docids), true));
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:forwardsets:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieContactBlacklistService.auditapply(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:forwardsets:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieContactBlacklistService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 修改flag1状态

     * @return
     */
    @SaCheckPermission("system:contactBlacklistHZSHMD:edit")
    @Log(title = "合作商黑名单客户", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/flag1")
    public R<Boolean> updateFlag1(  @RequestParam("docid") Long docid,   @RequestParam("flag1") Long flag1) {
        return R.ok("更新成功",ieContactBlacklistService.updateFlag1(docid,flag1));
    }

}
