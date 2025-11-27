package org.dromara.system.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.VStatInvinfoBo;
import org.dromara.system.domain.bo.VStatInvinfoDetailBo;
import org.dromara.system.domain.vo.VStatInvinfoDetailVo;
import org.dromara.system.domain.vo.VStatInvinfoVo;
import org.dromara.system.domain.vo.baobiao.*;
import org.dromara.system.service.IBaobiaoService;
import org.dromara.system.service.IVStatInvinfoDetailService;
import org.dromara.system.service.IVStatInvinfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 报表
 * 前端访问路由地址为:/system/baobiao
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/baobiao")
public class BaobiaoController extends BaseController {

    @Autowired
    private IBaobiaoService iBaobiaoService;

    /**
     * 收汇统计 -- 客户
     */
    @SaCheckPermission("system:baobiao:settleDeptEmp")
    @GetMapping("/getSettleDeptEmpList")
    public TableDataInfo<SettleDeptEmpVO> getSettleDeptEmpList(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);

        return iBaobiaoService.getSettleDeptEmpList(bo, pageQuery);
    }


    /**
     * 收汇统计 -- 部门
     */
    @SaCheckPermission("system:baobiao:statSettleDept")
    @GetMapping("/getStatSettleDept")
    public TableDataInfo<StatSettleDeptVo> getStatSettleDept(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);

        return iBaobiaoService.getStatSettleDept(bo, pageQuery);
    }

    /**
     * 报关统计-客户
     */
    @SaCheckPermission("system:baobiao:invDeptEmp")
    @GetMapping("/getInvDeptEmp")
    public TableDataInfo<InvDeptEmpVo> getInvDeptEmp(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);

        return iBaobiaoService.getInvDeptEmp(bo, pageQuery);
    }


    /**
     * 报关统计-部门
     */
    @SaCheckPermission("system:baobiao:decDept")
    @GetMapping("/getDecDept")
    public TableDataInfo<DecDeptVo> getDecDept(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);

        return iBaobiaoService.getDecDept(bo, pageQuery);
    }


    /**
     * 报关统计-国别
     */
    @SaCheckPermission("system:baobiao:baobiaocountry")
    @GetMapping("/getBaobiaoCountry")
    public TableDataInfo<BaobiaoCountryVo> getBaobiaoCountry(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoCountry(bo, pageQuery);
    }

    /**
     * 报关统计-商品
     */
    @SaCheckPermission("system:baobiao:baobiaopdt")
    @GetMapping("/getBaobiaoPdt")
    public TableDataInfo<BaobiaoPdtVo> getBaobiaoPdt(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoPdt(bo, pageQuery);
    }


    /**
     * 出口环比
     */
    @SaCheckPermission("system:baobiao:invCompare")
    @GetMapping("/getInvCompare")
    public TableDataInfo<InvCompareVo> getInvComparegs(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getInvCompare(bo, pageQuery);
    }


    private final IVStatInvinfoService vStatInvinfoService;

    /**
     * 出口信息查询
     */
    @SaCheckPermission("system:baobiao:baobiaoInvInfo")
    @GetMapping("/getBaobiaoInvInfo")
    public TableDataInfo<VStatInvinfoVo> getBaobiaoInvInfo(VStatInvinfoBo bo, PageQuery pageQuery) {
        return vStatInvinfoService.queryPageList(bo, pageQuery);
    }

    private final IVStatInvinfoDetailService vStatInvinfoDetailService;

    /**
     * 出口单证明细表
     */
    @SaCheckPermission("system:baobiao:baobiaoInvInfoDetail")
    @GetMapping("/getBaobiaoInvInfoDetail")
    public TableDataInfo<VStatInvinfoDetailVo> getBaobiaoInvInfoDetail(VStatInvinfoDetailBo bo, PageQuery pageQuery) {
        return vStatInvinfoDetailService.queryPageDetailList(bo, pageQuery);
    }

    /**
     * 报关VIP客户
     */
    @SaCheckPermission("system:baobiao:baobiaoInvvip")
    @GetMapping("/getBaobiaoInvvip")
    public TableDataInfo<BaobiaoInvvipVo> getBaobiaoInvvip(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoInvvip(bo, pageQuery);
    }

    /**
     * 合作方开票付款情况
     */
    @SaCheckPermission("system:baobiao:consignerInv")
    @GetMapping("/getConsignerInv")
    public TableDataInfo<ConsignerInvVo> getConsignerInv(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getConsignerInv(bo, pageQuery);
    }

    /**
     * 合作方开票付款情况 明细
     */
    @SaCheckPermission("system:baobiao:consignerInv")
    @GetMapping("/getConsignerInvDetail")
    public TableDataInfo<ConsignerInvDetailVo> getConsignerInvDetail(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getConsignerInvDetail(bo, pageQuery);
    }


    /**
     * 签约出货信息表
     */
    @SaCheckPermission("system:baobiao:baobiaoSignout")
    @GetMapping("/getBaobiaoSignout")
    public TableDataInfo<BaobiaoSignoutVo> getBaobiaoSignout(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoSignout(bo, pageQuery);
    }

    /**
     * 结算票数统计
     */
    @SaCheckPermission("system:baobiao:baobiaoJiesuan")
    @GetMapping("/getBaobiaoJiesuan")
    public TableDataInfo<BaobiaoJiesuanVo> getBaobiaoJiesuan(@RequestParam Map<String, Object> param) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoJiesuan(bo);
    }

    /**
     * 代办退税
     */
    @SaCheckPermission("system:baobiao:baobiaoAgenttax")
    @GetMapping("/getBaobiaoAgenttax")
    public TableDataInfo<BaobiaoAgenttaxVo> getBaobiaoAgenttax(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoAgenttax(bo, pageQuery);
    }


    /**
     * 一般退税
     */
    @SaCheckPermission("system:baobiao:baobiaoDrawback")
    @GetMapping("/getBaobiaoDrawback")
    public TableDataInfo<BaobiaoDrawbackVo> getBaobiaoDrawback(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getBaobiaoDrawback(bo, pageQuery);
    }


    /**
     * 单据票数统计 -- 单证员
     */
    @SaCheckPermission("system:baobiao:statInvoiceDept")
    @GetMapping("/getStatInvoiceDeptDZ")
    public TableDataInfo<StatInvoiceDeptDZVo> getStatInvoiceDeptDZ(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getStatInvoiceDeptDZ(bo, pageQuery);
    }

    /**
     * 单据票数统计 -- 结算员
     */
    @SaCheckPermission("system:baobiao:statInvoiceDept")
    @GetMapping("/getStatInvoiceDeptJS")
    public TableDataInfo<StatInvoiceDeptJSVo> getStatInvoiceDeptJS(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getStatInvoiceDeptJS(bo, pageQuery);
    }

    /**
     * 单据票数统计 -- 客户
     */
    @SaCheckPermission("system:baobiao:statInvoiceDept")
    @GetMapping("/getStatInvoiceDeptKehu")
    public TableDataInfo<StatInvoiceDeptKehuVo> getStatInvoiceDeptKehu(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getStatInvoiceDeptKehu(bo, pageQuery);
    }

    /**
     * 单据票数统计 -- 业务部
     */
    @SaCheckPermission("system:baobiao:statInvoiceDept")
    @GetMapping("/getStatInvoiceDeptYewubu")
    public TableDataInfo<StatInvoiceDeptYewubuVo> getStatInvoiceDeptYewubu(@RequestParam Map<String, Object> param, PageQuery pageQuery) {
        Dict bo = Dict.parse(param);
        return iBaobiaoService.getStatInvoiceDeptYewubu(bo, pageQuery);
    }






}
