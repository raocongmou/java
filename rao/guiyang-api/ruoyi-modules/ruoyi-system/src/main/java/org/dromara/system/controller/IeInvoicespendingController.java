package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeInvoicespending;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoicesVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IIeInvoicesService;
import org.dromara.system.tools.CommTools;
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
import org.dromara.system.domain.vo.IeInvoicespendingVo;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.system.service.IIeInvoicespendingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import static org.checkerframework.checker.units.qual.Prefix.one;

/**
 * 单证受理主表
 * 前端访问路由地址为:/system/INVOICESpending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/INVOICESpending")
public class IeInvoicespendingController extends BaseController {

    private final IIeInvoicespendingService ieInvoicespendingService;
    private final IIeInvoicesService ieInvoicesService;

    /**
     * 查询单证受理主表列表
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeInvoicespendingVo> list(IeInvoicespendingBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
//            loginUser.setUserId(1989L);
            loginUser.setEmployeeid(1989L);
        }

        if (LoginHelper.isTenantAdmin()){
            throw new ServiceException("不能用管理员制单");
        }
        return ieInvoicespendingService.queryPageList(bo, pageQuery);
    }



    /**
     * 导出单证受理主表列表
     */
    @SaCheckPermission("system:invpending:export")
    @Log(title = "单证受理主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoicespendingBo bo, HttpServletResponse response) {
        List<IeInvoicespendingVo> list = ieInvoicespendingService.queryList(bo);
        ExcelUtil.exportExcel(list, "单证受理主表", IeInvoicespendingVo.class, response);
    }

    /**
     * 获取单证受理主表详细信息
     *
     * @param invsid 主键
     */
    @SaCheckPermission(value = {"system:invpending:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{invsid}")
    public R<IeInvoicespendingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Integer invsid) {

        if (LoginHelper.isTenantAdmin()){
            throw new ServiceException("不能用管理员制单");
        }
        IeInvoicespendingBo bo = new IeInvoicespendingBo();
        bo.setInvsid(Long.valueOf(invsid));

        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(-1);
        pageQuery.setPageNum(1);
        TableDataInfo<IeInvoicespendingVo> res = ieInvoicespendingService.queryPageList(bo, pageQuery);
        IeInvoicespendingVo ieInvoicespendingVo = null;
        if (res.getRows() != null && res.getRows().size() > 0) {
            ieInvoicespendingVo = res.getRows().get(0);
        }



        if (!StpUtil.hasPermission("system:fileprocess:audit")) {
            HashMap<String, String> checkmp = MapUtil.newHashMap();
            checkmp.put("InvoiceNo", ieInvoicespendingVo.getInvoiceNo());
            ieInvoicespendingService.checkUser(checkmp);

        } else if (StpUtil.hasPermission("system:fileprocess:audit")) {
            // 更新状态
            if(ObjectUtil.notEqual("E",ieInvoicespendingVo.getShouliStatus())){
                bo.setShouliStatus("Y");
                ieInvoicespendingService.updateByBo(bo);
            }


        }




        return R.ok(ieInvoicespendingVo);
    }





    /**
     * 新增单证受理主表
     */
    @SaCheckPermission("system:invpending:add")
    @Log(title = "单证受理主表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IeInvoicespendingVo> add(@RequestBody JSONObject param) {

        if (LoginHelper.isTenantAdmin()){
            throw new ServiceException("不能用管理员制单");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {
            throw new ServiceException("内部员工不能制单");
        }

        IeInvoicespendingBo add = ieInvoicespendingService.add(param);
        IeInvoicespendingVo ieInvoicespendingVo = new IeInvoicespendingVo();
        ieInvoicespendingVo.setInvoiceNo(add.getInvoiceNo());
        ieInvoicespendingVo.setInvsid(add.getInvsid());
        return R.ok(ieInvoicespendingVo);
    }

    /**
     * 新增单证受理主表
     */
    @SaCheckPermission("system:invpending:add")
    @Log(title = "单证受理主表拷贝", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/copy")
    public R<IeInvoicespendingVo> copy(@RequestBody JSONObject param) {

        if (LoginHelper.isTenantAdmin()){
            throw new ServiceException("不能用管理员制单");
        }

        LoginUser loginUser = LoginHelper.getLoginUser();

        JSONObject ieInvoices = param.getJSONObject("IeInvoices");
        ieInvoices.remove("invsid");
        param.set("IeInvoices",ieInvoices);

        JSONObject ieInvoicem = param.getJSONObject("IeInvoicem");
        JSONArray ieInvoicemarr = ieInvoicem.getJSONArray("insertRecords");

        for (int i = 0; i < ieInvoicemarr.size(); i++) {
            JSONObject jsonObject = ieInvoicemarr.getJSONObject(i);
            jsonObject.remove("InvoiceMId");
            ieInvoicemarr.set(i,jsonObject);
        }

        ieInvoicem.set("insertRecords",ieInvoicemarr);
        param.set("IeInvoicem",ieInvoicem);




        IeInvoicespendingBo add = ieInvoicespendingService.add(param);
        IeInvoicespendingVo ieInvoicespendingVo = new IeInvoicespendingVo();
        ieInvoicespendingVo.setInvoiceNo(add.getInvoiceNo());
        ieInvoicespendingVo.setInvsid(add.getInvsid());
        return R.ok(ieInvoicespendingVo);
    }





    /**
     * 修改单证受理主表
     */
    @SaCheckPermission("system:invpending:edit")
    @Log(title = "单证受理主表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IeInvoicespendingVo> edit(@RequestBody JSONObject param) {
        if (LoginHelper.isTenantAdmin()){
            throw new ServiceException("不能用管理员制单");
        }
        int edit = ieInvoicespendingService.edit(param);
        IeInvoicespendingBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicespendingBo.class);
        //在保存后，需要统一修改下商品的美元价格
        ieInvoicespendingService.updateInvoiceMPrice(param);
        IeInvoicespendingVo ieInvoicesVo = new IeInvoicespendingVo();
        ieInvoicesVo.setInvoiceNo(ieInvoicesBo.getInvoiceNo());
        ieInvoicesVo.setInvsid(ieInvoicesBo.getInvsid());
        return R.ok(ieInvoicesVo);
    }

    /**
     * 删除单证受理主表
     *
     * @param InvoiceNos 主键串
     */
    @SaCheckPermission("system:invpending:remove")
    @Log(title = "单证受理主表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InvoiceNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] InvoiceNos) {
        if (LoginHelper.isTenantAdmin()){
            throw new ServiceException("不能用管理员制单");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieInvoicespendingService.remove(InvoiceNos, loginUser.getEmployeeid());
        return toAjax(1);
    }

    /**
     * 提交审核
     */
    @SaCheckPermission("system:invpending:tijiao")
    @PostMapping("/tijiaoshenhe")
    public R<Void> tijiaoshenhe(@RequestBody JSONObject param) {
        ieInvoicespendingService.tijiaoshenhe(param);
        return toAjax(1);
    }


    /**
     * 通过审批
     */
    @SaCheckPermission("system:invpending:audit")
    @PostMapping("/passshenpi")
    public R<Void> passshenpi(@RequestBody JSONObject param) {
        ieInvoicespendingService.passshenpi(param);
        return toAjax(1);
    }


    /**
     * 退回和不予受理按钮
     */
    @SaCheckPermission("system:invpending:audit")
    @PostMapping("/denyinvo")
    public R<String> denyinvo(@RequestBody JSONObject param) {
        String denymsg = ieInvoicespendingService.denyinvo(param);
        return R.ok(denymsg);
    }

    /**
     * 生成单证后回写状态
     * @param param
     * @return
     */
    @SaCheckPermission("system:invpending:audit")
    @Log(title = "生成单证后回写状态", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/afterpass")
    public R<IeInvoicesVo> afterpass(@RequestBody JSONObject param) {
        JSONObject ieInvoices = param.getJSONObject("IeInvoices");

        ieInvoices.remove("invsid");
        param.set("IeInvoices",ieInvoices);

        JSONObject ieInvoicem = param.getJSONObject("IeInvoicem");
        JSONArray ieInvoicemarr = ieInvoicem.getJSONArray("insertRecords");

        for (int i = 0; i < ieInvoicemarr.size(); i++) {
            JSONObject jsonObject = ieInvoicemarr.getJSONObject(i);
            jsonObject.remove("InvoiceMId");
            ieInvoicemarr.set(i,jsonObject);
        }

        ieInvoicem.set("insertRecords",ieInvoicemarr);
        param.set("IeInvoicem",ieInvoicem);

        IeInvoicesBo add = ieInvoicesService.add(param,true);
        param.set("invoiceno",add.getInvoiceNo());
        ieInvoicespendingService.afterpass(param);

        IeInvoicesVo ieInvoicesVo = new IeInvoicesVo();
        ieInvoicesVo.setInvoiceNo(add.getInvoiceNo());
        ieInvoicesVo.setInvsid(add.getInvsid());
        return R.ok(ieInvoicesVo);
    }

}
