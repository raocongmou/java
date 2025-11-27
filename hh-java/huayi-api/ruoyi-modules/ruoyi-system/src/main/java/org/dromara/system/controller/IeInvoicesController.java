package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.core.validate.QueryGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.VInvoicesJd;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.VInvoicesJdBo;
import org.dromara.system.domain.excelvo.IeInvoicesExcelVo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeInvoicesVo;
import org.dromara.system.domain.vo.IeProtocollocVo;
import org.dromara.system.domain.vo.THscodeFlNewVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.exceltp.invoices.CommonExcelService;
import org.dromara.system.exceltp.invoices.ExportDetailExcelService;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 出口单证制作
 * 前端访问路由地址为:/system/INVOICES
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/INVOICES")
public class IeInvoicesController extends BaseController {

    private final IIeInvoicesService ieInvoicesService;

    private final VIeInvoicesService vieInvoicesService;

    private final IIeInvoicemService ieInvoicemService;

    private final IIeFileprocessService ieFileprocessService;


    /**
     * 查询出口单证制作列表
     */
    @SaCheckPermission("system:INVOICES:query")
    @GetMapping("/list")
    public TableDataInfo<VIeInvoicesVo> list(IeInvoicesBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setUserId(1989L);
        }


        return vieInvoicesService.getvInvoiceList(loginUser.getUserId().intValue(),bo, pageQuery);
    }

    /**
     * 导出出口单证制作列表
     */
    @SaCheckPermission("system:INVOICES:export")
    @Log(title = "出口单证制作", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeInvoicesBo bo, HttpServletResponse response) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setUserId(1989L);
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(99999);
        List<IeInvoicesExcelVo> list = vieInvoicesService.getExportList(loginUser.getUserId().intValue(),bo);
        ExcelUtil.exportExcel(list, "出口单证查询", IeInvoicesExcelVo.class, response);
    }

    @Autowired
    private VEmpService vEmpService;

    /**
     * 获取出口单证制作详细信息
     *
     * @param invsid 主键
     */
    @SaCheckPermission("system:INVOICES:query")
    @GetMapping("/{invsid}")
    public R<VIeInvoicesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Integer invsid) {

        QueryWrapper<VIeInvoices> wq = new QueryWrapper<>();
        wq.eq("invsid", invsid);
        VIeInvoices one = vieInvoicesService.getOne(wq);
        CommTools.clearStrBlankone(one);
        if (!StpUtil.hasPermission("system:fileprocess:audit")) {
            HashMap<String, String> checkmp = MapUtil.newHashMap();
            checkmp.put("InvoiceNo", one.getInvoiceNo());
            vieInvoicesService.checkUser(checkmp);
        }

        VIeInvoicesVo bean = BeanUtil.toBean(one, VIeInvoicesVo.class);
        if(one.getAgentid() != null){
            //获取代班人信息
            QueryWrapper<VEmp> wqvem = new QueryWrapper<>();
            wqvem.eq("employeeid", one.getAgentid());
            VEmp one1 = vEmpService.getOne(wqvem);

            bean.setAgentname(one1.getEmployeename());
        }

        return R.ok(bean);
    }

    /**
     * 保存前的检查
     */
    @SaCheckPermission("system:INVOICES:query")
    @RepeatSubmit()
    @PostMapping("/checkBfSave")
    public R<List<HashMap<String, Object>>> checkBfSave(@RequestBody JSONObject param) {
        ieInvoicesService.checkBfSave(param);
        return R.ok(ieInvoicesService.checkPdt(param));
    }

    /**
     * 新增出口单证制作
     */
    @SaCheckPermission("system:INVOICES:add")
    @Log(title = "出口单证制作", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IeInvoicesVo> add(@RequestBody JSONObject param) {
        //toAjax(ieInvoicesService.insertByBo(bo));


        IeInvoicesBo add = ieInvoicesService.add(param);
        IeInvoicesVo ieInvoicesVo = new IeInvoicesVo();
        ieInvoicesVo.setInvoiceNo(add.getInvoiceNo());
        ieInvoicesVo.setInvsid(add.getInvsid());
        //修改Cmmsnsign1字段
        vieInvoicesService.updateCmmsnsign1(add.getInvoiceNo());
        return R.ok(ieInvoicesVo);
    }

    /**
     * 修改出口单证制作
     */
    @SaCheckPermission("system:INVOICES:edit")
    @Log(title = "出口单证制作", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IeInvoicesVo> edit(@RequestBody JSONObject param) {
//        return toAjax(ieInvoicesService.updateByBo(bo));
        int edit = ieInvoicesService.edit(param);
        //修改Cmmsnsign1字段
        IeInvoicesBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicesBo.class);
        vieInvoicesService.updateCmmsnsign1(ieInvoicesBo.getInvoiceNo());
        //在保存后，需要统一修改下商品的美元价格
        ieInvoicesService.updateInvoiceMPrice(param);
        IeInvoicesVo ieInvoicesVo = new IeInvoicesVo();
        ieInvoicesVo.setInvoiceNo(ieInvoicesBo.getInvoiceNo());
        ieInvoicesVo.setInvsid(ieInvoicesBo.getInvsid());
        return R.ok(ieInvoicesVo);
    }

    /**
     * 删除出口单证制作
     *
     * @param InvoiceNos 主键串
     */
    @SaCheckPermission("system:INVOICES:remove")
    @Log(title = "出口单证制作", businessType = BusinessType.DELETE)
    @DeleteMapping("/{InvoiceNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] InvoiceNos) {
//        return toAjax(ieInvoicesService.deleteWithValidByIds(List.of(InvoiceNos), true));
        LoginUser loginUser = LoginHelper.getLoginUser();
        ieInvoicesService.remove(InvoiceNos, loginUser.getUserId());
        return toAjax(1);
    }
    @Autowired
    private final ITHscodeFlNewService hscodeFlNewService;

    /**
     * 商品大类
     * @param hscode
     * @return
     */
    @SaCheckPermission("system:INVOICES:queryex")
    @GetMapping("/dalei")
    public R<THscodeFlNewVo> dalei(@NotNull(message = "编码不能为空")
                                   @RequestParam("hscode") String hscode) {

        return R.ok(hscodeFlNewService.getOne(hscode));
    }



    /**
     * 提交审批
     */
    @SaCheckPermission("system:INVOICES:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieInvoicesService.auditapply(spf,loginUser.getUserId());
        ieFileprocessService.auditapply(spf,loginUser.getUserId());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:INVOICES:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        ieInvoicesService.auditcancel(spf,loginUser.getUserId());
        ieFileprocessService.auditcancel(spf, loginUser.getUserId());
        return toAjax(true);
    }

    /**
     * 获取新上行
     */
    @SaCheckPermission("system:INVOICES:queryex")
    @GetMapping("/getCMMSNSIGN2Info")
    public R<String> getCMMSNSIGN2Info(@RequestParam("employeeid") @NotNull(message = "employeeid不能为空") Integer employeeid,
                                                @RequestParam("InvoiceNo") @NotNull(message = "InvoiceNo不能为空") String InvoiceNo,
                                                @RequestParam("InvoiceDate") @NotNull(message = "InvoiceDate不能为空") String InvoiceDate
                                               ) {

        return R.ok("操作成功",ieInvoicesService.getCMMSNSIGN2Info(employeeid,InvoiceNo,InvoiceDate));
    }


    /**
     * 查询预录入单单证交接列表
     */
    @SaCheckPermission("system:INVOICES:listdz")
    @GetMapping("/listdz")
    public TableDataInfo<VInvoicesJd> listdz(VInvoicesJdBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setUserId(1989L);
        }

        return vieInvoicesService.getvInvoiceListLy(bo, pageQuery);
    }


    /**
     * 预录入单证交接
     */
    @SaCheckPermission("system:INVOICES:listdz")
    @Log(title = "预录入单证交接", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/dzjiaojie")
    public R<Void> dzjiaojie(@RequestBody JSONObject param) {

        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setUserId(1989L);
        }

        JSONArray invos = param.getJSONArray("invos");

        List<VInvoicesJdBo> listVerified = CollUtil.map(invos, (item) -> {
            JSONObject item1 =(JSONObject) item;
            VInvoicesJdBo vInvoicesJdBo = new VInvoicesJdBo();
            vInvoicesJdBo.setInvsid(item1.getLong("invsid"));
            vInvoicesJdBo.setIsInvTakeOver(item1.getStr("isInvTakeOver"));
            if (StrUtil.isNotBlank(item1.getStr("InvTakeOverDate")) && "1".equals(item1.getStr("isInvTakeOver"))) {
                vInvoicesJdBo.setInvTakeOverDate(DateUtil.parse(item1.getStr("InvTakeOverDate")));
            }
            if (loginUser != null) {
                vInvoicesJdBo.setInvTakeOverMan(Convert.toLong(loginUser.getUserId()));
            }

            //校验
            ValidatorUtils.validate(vInvoicesJdBo, EditGroup.class);

            return vInvoicesJdBo;
        }, true);


        ieInvoicesService.dzjiaojie(listVerified);


        return toAjax(true);
    }


    /**
     * 查询预录入单财务交接列表
     */
    @SaCheckPermission("system:INVOICES:listcw")
    @GetMapping("/listcw")
    public TableDataInfo<VInvoicesJd> listcw(VInvoicesJdBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setUserId(1989L);
        }

        return vieInvoicesService.getvInvoiceListCw(bo, pageQuery);
    }


    /**
     * 预录入单证交接
     */
    @SaCheckPermission("system:INVOICES:listcw")
    @Log(title = "预录入单财务交接", businessType = BusinessType.UPDATE)
    @PostMapping("/cwjiaojie")
    public R<Void> cwjiaojie(@RequestBody JSONObject param) {

        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()){
            loginUser.setUserId(1989L);
        }

        JSONArray invos = param.getJSONArray("invos");

        List<VInvoicesJdBo> listVerified = CollUtil.map(invos, (item) -> {
            JSONObject item1 =(JSONObject) item;
            VInvoicesJdBo vInvoicesJdBo = new VInvoicesJdBo();
            vInvoicesJdBo.setInvsid(item1.getLong("invsid"));
            vInvoicesJdBo.setIsFinTakeOver(item1.getStr("isFinTakeOver"));
            if (StrUtil.isNotBlank(item1.getStr("FinTakeOverDate"))) {
                vInvoicesJdBo.setFinTakeOverDate(DateUtil.parse(item1.getStr("FinTakeOverDate")));
            }
            if (loginUser != null) {
                vInvoicesJdBo.setFinTakeOverMan(Convert.toInt(loginUser.getUserId()));
            }

            //校验
            ValidatorUtils.validate(vInvoicesJdBo, QueryGroup.class);

            return vInvoicesJdBo;
        }, true);


        ieInvoicesService.cwjiaojie(listVerified);


        return toAjax(true);
    }





    /**
     * 根据合作方获取出口协议信息
     */
    @SaCheckPermission("system:INVOICES:queryex")
    @GetMapping("/getProtocolLocinfo")
    public R<IeProtocollocVo> getProtocolLocinfo(@RequestParam("employeeid") @NotNull(message = "employeeid不能为空") Integer employeeid) {

        IeProtocollocVo res = vieInvoicesService.getProtocolLocinfo(employeeid);

        return R.ok("操作成功",res);
    }

    /**
     * 获取出口发票信息包含了运输资料等等信息
     * @param InvoiceNo   /system/INVOICES/getFP
     * @return
     */
    @SaCheckPermission("system:INVOICES:query")
    @GetMapping("/getFP")
    public R<Map<String, Object>> getFpinfo(@NotNull(message = "发票号不能为空")
                                            @RequestParam String InvoiceNo) {
        return R.ok(vieInvoicesService.getFpinfo(InvoiceNo));
    }


    /**
     * 匹配分析
     */
    @SaCheckPermission("system:INVOICES:edit")
    @Log(title = "出口单证匹配分析", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/pipeifenxi")
    public R<Void> pipeifenxi(@RequestBody JSONObject param) {
        ieInvoicesService.pipeifenxi(param);
        return toAjax(1);
    }

    /**
     * 查询出口单证制作列表，用当前登陆人作为单证员来搜索
     */
    @SaCheckPermission("system:INVOICES:query")
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        return ieInvoicesService.getInvoList(bo, pageQuery);
    }


    /**
     * 导出excel格式的单据
     */
    @SaCheckPermission("system:INVOICES:export")
    @Log(title = "出口单证制作", businessType = BusinessType.EXPORT)
    @PostMapping("/exportExcel")
    public void exportExcel(@RequestParam Map<String,String> map, HttpServletResponse response) {

        String type = map.get("type");
        if (ObjectUtil.isEmpty(type)){
            throw new ServiceException("请选择导出的单据类型");
        }

        String invoiceNo = map.get("InvoiceNo");
        if (ObjectUtil.isEmpty(invoiceNo)){
            throw new ServiceException("请选择导出的单据号");
        }
        CommonExcelService exportExcel = SpringUtils.getBean("exportDetailExcel");
        exportExcel.exportExcel(map, response);
    }

}
