package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.IeAuditgroup;
import org.dromara.system.domain.bo.IeAuditgroupBo;
import org.dromara.system.domain.bo.IeAuditgroupmemberBo;
import org.dromara.system.domain.bo.IeAuditobjectsBo;
import org.dromara.system.domain.vo.IeAuditgroupVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.vo.IeAuditobjectsVo;
import org.dromara.system.service.IIeAuditgroupService;
import org.dromara.system.service.IIeAuditgroupmemberService;
import org.dromara.system.service.IIeFileprocessSetService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 审批设置
 * 前端访问路由地址为:/system/fileprocess
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/fileprocessSet")
public class IeFileprocessSetController extends BaseController {

    private final IIeFileprocessSetService ieFileprocessSetService;
    private final IIeAuditgroupService ieAuditgroupService;
    private final IIeAuditgroupmemberService ieAuditgroupmemberService;

//    /**
//     * 查询申请审批列表
//     */
//    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
//    @GetMapping("/list")
//    public TableDataInfo<IeFileprocessVo> list(IeFileprocessBo bo, PageQuery pageQuery) {
//
//        return ieFileprocessService.queryPageList(bo, pageQuery);
//    }


    /**
     * 获取审批的obiject
     */
    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getObjectList")
    public TableDataInfo<IeAuditobjectsVo> getObjectList(IeAuditobjectsBo bo) {
        Map<String, Object> params = bo.getParams();
        ArrayList<String> objlist = CollUtil.newArrayList("SD01", "PM09", "PM02", "PI01", "JS20", "SU03", "SU02","PM30","SM14","LC04","SM17","PM07","PM08","JS02","PM26");
        params.put("objlist",objlist);
        TableDataInfo<IeAuditobjectsVo> objectList = ieFileprocessSetService.getObjectList(bo);
        return objectList;
    }

    /**
     * 获取审批组列表信息
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getAuditgrouplist")
    public TableDataInfo<IeAuditgroupVo> getAuditgrouplist(IeAuditgroupBo bo, PageQuery pageQuery) {
        Map<String, Object> params = bo.getParams();
        TableDataInfo<IeAuditgroupVo> objectList = ieAuditgroupService.queryPageList(bo, pageQuery);
        return objectList;
    }

    /**
     * 添加审批组信息
     * @Validated(AddGroup.class)
     */
    @SaCheckPermission("system:fileprocessSet:add")
    @Log(title = "添加审批组", businessType = BusinessType.INSERT)
    @PostMapping("/addAuditgroup")
    @RepeatSubmit()
    public R<Void> addAuditgroup(@RequestBody JSONObject param) {
        IeAuditgroupBo bo = param.toBean(IeAuditgroupBo.class);
        return toAjax(ieAuditgroupService.insertByBo(bo));
    }

    /**
     * 编辑审批组信息
     *
     */
    @SaCheckPermission("system:fileprocessSet:edit")
    @Log(title = "编辑审批组", businessType = BusinessType.UPDATE)
    @PutMapping("/editAuditgroup")
    @RepeatSubmit()
    public R<Void> editAuditgroup(@RequestBody JSONObject param) {
        IeAuditgroupBo bo = param.toBean(IeAuditgroupBo.class);
        if(bo.getAuditGroupNo()!=null){
            bo.setAuditGroupNo(null);
        }

        return toAjax(ieAuditgroupService.updateByBo(bo));
    }


    /**
     * 删除审批组信息
     */
    @SaCheckPermission("system:fileprocessSet:remove")
    @Log(title = "审批组", businessType = BusinessType.DELETE)
    @DeleteMapping("/delAuditgroup/{AuditGroupIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] AuditGroupIDs) {

        return toAjax(ieAuditgroupService.deleteWithValidByIds(List.of(AuditGroupIDs), true));
    }


    /**
     * 获取审批组详细信息
     *
     * @param AuditGroupID 主键
     */
    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getAuditgroup/{AuditGroupID}")
    public R<IeAuditgroupVo> getAuditgroup(@NotNull(message = "主键不能为空")
                                     @PathVariable Long AuditGroupID) {
        return R.ok(ieAuditgroupService.queryById(AuditGroupID));
    }

    /**
     * 获取审批组成员详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getAuditmenber/{pkid}")
    public R<IeAuditgroupmemberVo> getAuditmenber(@NotNull(message = "主键不能为空")
                                           @PathVariable Long pkid) {
        return R.ok(ieAuditgroupmemberService.queryById(pkid));
    }


    /**
     *  获取审批组成员信息
     * @param bo
     * @param pageQuery
     * @return
     */

    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getAuditmenberlist")
    public TableDataInfo<IeAuditgroupmemberVo> getAuditmenberlist(IeAuditgroupmemberBo bo,PageQuery pageQuery) {
        TableDataInfo<IeAuditgroupmemberVo> objectList= ieFileprocessSetService.getAuditmenber(bo,pageQuery);
        return objectList;
    }


    /**
     * 新增审批组成员详情
     */
    @SaCheckPermission("system:fileprocessSet:add")
    @Log(title = "新增审批组成员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/addAuditmenber")
    public R<Void> addAuditmenber( @RequestBody JSONObject param) {
        IeAuditgroupmemberBo bo = param.toBean(IeAuditgroupmemberBo.class);
        if (ObjectUtil.isEmpty(bo.getAuditgroupno())){
            throw new ServiceException("审批组信息不能为空");
        }


        //获取审批组信息

        IeAuditgroupBo ieAuditgroupBo = new IeAuditgroupBo();
        ieAuditgroupBo.setAuditGroupNo(bo.getAuditgroupno());

        IeAuditgroupVo one = ieAuditgroupService.getAuditGroupOne(ieAuditgroupBo);
        if (ObjectUtil.isEmpty(one)){
            throw new ServiceException("审批组数据不存在，添加失败!");
        }
        bo.setDeptid(one.getDeptID());
        bo.setObjectno(one.getObjectNo());
        bo.setAuditclass(one.getAuditClass());
        bo.setAudittype(one.getAudittype());
        bo.setContral(one.getContral());

        return toAjax(ieAuditgroupmemberService.insertByBo(bo));
    }

    /**
     * 修改审批组详情
     */
    @SaCheckPermission("system:fileprocessSet:edit")
    @Log(title = "编辑审批组成员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/editAuditmenber")
    public R<Void> editAuditmenber(@RequestBody JSONObject param) {
        IeAuditgroupmemberBo bo = param.toBean(IeAuditgroupmemberBo.class);
        return toAjax(ieAuditgroupmemberService.updateByBo(bo));
    }

    /**
     * 删除审批组成员详情
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:fileprocessSet:remove")
    @Log(title = "删除审批组成员", businessType = BusinessType.DELETE)
    @DeleteMapping("/delAuditmenber/{pkids}")
    public R<Void> delAuditmenber(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(ieAuditgroupmemberService.deleteWithValidByIds(List.of(pkids), true));
    }





//    /**
//     * 导出审批流程列表
//     */
//    @SaCheckPermission("system:fileprocessSet:export")
//    @Log(title = "审批流程", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeFileprocessBo bo, HttpServletResponse response) {
//        List<IeFileprocessVo> list = ieFileprocessService.queryList(bo);
//        ExcelUtil.exportExcel(list, "审批流程", IeFileprocessVo.class, response);
//    }
//
//    /**
//     * 获取审批流程详细信息
//     *
//     * @param processid 主键
//     */
//    @SaCheckPermission(value = {"system:fileprocessSet:query","system:basic:query"}, mode = SaMode.OR)
//    @GetMapping("/{processid}")
//    public R<IeFileprocessVo> getInfo(@NotNull(message = "主键不能为空")
//                                      @PathVariable Long processid) {
//        return R.ok(ieFileprocessService.queryById(processid));
//    }
//
//
//    /**
//     * 新增审批流程
//     */
//    @SaCheckPermission("system:fileprocessSet:add")
//    @Log(title = "审批流程", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeFileprocessBo bo) {
//        return toAjax(ieFileprocessService.insertByBo(bo));
//    }
//
//    /**
//     * 修改审批流程
//     */
//    @SaCheckPermission("system:fileprocessSet:edit")
//    @Log(title = "审批流程", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeFileprocessBo bo) {
//        return toAjax(ieFileprocessService.updateByBo(bo));
//    }
//
//    /**
//     * 删除审批流程
//     *
//     * @param processids 主键串
//     */
//    @SaCheckPermission("system:fileprocessSet:remove")
//    @Log(title = "审批流程", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{processids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] processids) {
//        return toAjax(ieFileprocessService.deleteWithValidByIds(List.of(processids), true));
//    }





}
