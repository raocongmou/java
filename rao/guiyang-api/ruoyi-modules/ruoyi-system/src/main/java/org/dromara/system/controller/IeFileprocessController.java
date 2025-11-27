package org.dromara.system.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.FileauditQueryVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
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
import org.dromara.system.domain.vo.IeFileprocessVo;
import org.dromara.system.domain.bo.IeFileprocessBo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 审批流程
 * 前端访问路由地址为:/system/fileprocess
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/fileprocess")
public class IeFileprocessController extends BaseController {

    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询申请审批列表
     */
    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeFileprocessVo> list(IeFileprocessBo bo, PageQuery pageQuery) {

        return ieFileprocessService.queryPageList(bo, pageQuery);
    }


    /**
     * 获取下一级审批人列表
     *
     * @param mp 请求参数
     * @return
     */
    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/nextaudit")
    public TableDataInfo<IeAuditgroupmemberVo> nextaudit(@RequestParam Map<String, Object> mp) {
        return TableDataInfo.build(ieFileprocessService.getNextAudit(mp));
    }

    /**
     * 获取执行审批情况  未知
     * @param mp
     * @return
     */

    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/auditprocess")
    public R<List<HashMap<String, Object>>> auditprocess(@RequestParam Map<String, Object> mp) {
        return R.ok(ieFileprocessService.getAuditprocess(mp));
    }


    /**
     * 导出审批流程列表
     */
    @SaCheckPermission("system:fileprocess:export")
    @Log(title = "审批流程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeFileprocessBo bo, HttpServletResponse response) {
        List<IeFileprocessVo> list = ieFileprocessService.queryList(bo);
        ExcelUtil.exportExcel(list, "审批流程", IeFileprocessVo.class, response);
    }

    /**
     * 获取审批流程详细信息
     *
     * @param processid 主键
     */
    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{processid}")
    public R<IeFileprocessVo> getInfo(@NotNull(message = "主键不能为空")
                                      @PathVariable Long processid) {
        return R.ok(ieFileprocessService.queryById(processid));
    }


    /**
     * 新增审批流程
     */
    @SaCheckPermission("system:fileprocess:add")
    @Log(title = "审批流程", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeFileprocessBo bo) {
        return toAjax(ieFileprocessService.insertByBo(bo));
    }

    /**
     * 修改审批流程
     */
    @SaCheckPermission("system:fileprocess:edit")
    @Log(title = "审批流程", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeFileprocessBo bo) {
        return toAjax(ieFileprocessService.updateByBo(bo));
    }

    /**
     * 删除审批流程
     *
     * @param processids 主键串
     */
    @SaCheckPermission("system:fileprocess:remove")
    @Log(title = "审批流程", businessType = BusinessType.DELETE)
    @DeleteMapping("/{processids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] processids) {
        return toAjax(ieFileprocessService.deleteWithValidByIds(List.of(processids), true));
    }

    /**
     * 执行审批
     */
    @SaCheckPermission("system:fileprocess:audit")
    @Log(title = "执行审批", businessType = BusinessType.UPDATE)
    @PostMapping("/audit")
    public R<Void>  audit(@RequestBody JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        spFileaudit spf = param.toBean(spFileaudit.class);
        //防止按钮在错误状态下的点击
        String witchbtn = param.getStr("witchbtn").toUpperCase();
        JSONObject checkbtn = ieFileprocessService.checkbtn(param);
        if (StrUtil.equals(witchbtn, "C")){
            //点击了撤销按钮
            if(!checkbtn.getBool("cexiao")){
                throw new ServiceException("当前用户无法执行撤销");
            }
        }else{
            if(!checkbtn.getBool("jielun")){
                throw new ServiceException("当前用户无法执行结论");
            }
        }

        ieFileprocessService.audit(spf, loginUser.getEmployeeid());
        return R.ok();
    }

    /**
     * 执行审批按钮状态检查
     * @param param
     * @return
     */
    @SaCheckPermission("system:fileprocess:audit")
    @Log(title = "执行审批", businessType = BusinessType.UPDATE)
    @PostMapping("/checkbtn")
    public R<JSONObject> checkbtn(@RequestBody JSONObject param) {
        JSONObject btncheck = ieFileprocessService.checkbtn(param);
        return R.ok(btncheck);
    }



    /**
     * 申请审批  废弃,需要将申请审批放入响应模块的服务类中
     */
    @SaCheckPermission("system:fileprocess:apply")
    @Log(title = "申请审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        spFileaudit spf = param.toBean(spFileaudit.class);
        ieFileprocessService.apply(spf, loginUser.getEmployeeid());
        return R.ok();
    }

    /**
     * 申请撤销  废弃  要将申请审批放入响应模块的服务类中
     */
    @SaCheckPermission("system:fileprocess:undo")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/undo")
    public R<Void> undo(@RequestBody JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        spFileaudit spf = param.toBean(spFileaudit.class);
        ieFileprocessService.undo(spf, loginUser.getEmployeeid());
        return R.ok();
    }

    /**
     * 获取下一级审批组信息sp_get_auditgroup
     *
     * @param mp --	@objectno	varchar(10)		文件标识
     *           --	@objid		int				文件id   如果没有就传 0
     *           --	@objno		varchar(30)		文件编号
     *           --	@audittype	tinyint			--审批类型（1：正常审批；2：异常审批）
     *           --	@auditclass tinyint			--审批级次
     * @return
     */
    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getauditgroup")
    public TableDataInfo<HashMap<String, Object>> getauditgroup(@RequestParam Map<String, Object> mp) {
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(mp);
        return TableDataInfo.build(hashMaps);
    }

    /**
     * 检查下一级审批组信息sp_get_auditgroup
     *
     * @param mp --	@objectno	varchar(10)		文件标识
     *           --	@objid		int				文件id   如果没有就传 0
     *           --	@objno		varchar(30)		文件编号
     *           --	@audittype	tinyint			--审批类型（1：正常审批；2：异常审批）
     *           --	@auditclass tinyint			--审批级次
     * @return
     */
    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/checkgetauditgroup")
    public R<HashMap<String, Object>> checkgetauditgroup(@RequestParam Map<String, Object> mp) {
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(mp);
        if (hashMaps.size() == 0) {
            throw new ServiceException("无效的审批设置，请查看审批组和审批人员设置是否正确");
        }
        HashMap<String, Object> get0 = hashMaps.get(0);
//        if (Convert.toInt(get0.get("flag")) == 2 || Convert.toInt(get0.get("flag")) < 0) {
//            throw new ServiceException(Convert.toStr(get0.get("memo")));
//        }
        return R.ok(get0);
    }

    /**
     * 获取指定模块的审批情况
     * @param mp
     * @return
     */
    @SaCheckPermission(value = {"system:fileprocess:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getAuditTrace")
    public TableDataInfo<HashMap<String, Object>> getAuditTrace(@RequestParam Map<String, Object> mp) {
        ArrayList<HashMap<String, Object>> hashMaps = ieFileprocessService.getAuditTrace(mp);
        return TableDataInfo.build(hashMaps);
    }


    /**
     * 查询执行审批列表
     */
    @SaCheckPermission("system:fileprocess:auditlist")
    @GetMapping("/auditlist")
    public TableDataInfo<FileauditQueryVo> auditlist(@RequestParam Map<String, Object> mp) {
        List<FileauditQueryVo> hashMaps = ieFileprocessService.auditlist(mp);
        return TableDataInfo.build(hashMaps);
    }


}
