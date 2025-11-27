package org.dromara.system.controller;

import java.util.List;
import java.util.Objects;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeLegaldoc;
import org.dromara.system.domain.IeVPurchaseOrderS;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.excelvo.IePurchaseordersExcelVo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeVPurchaseOrderSTermsVO;
import org.dromara.system.domain.vo.IeVPurchaseOrderSVO;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeJiesuanSService;
import org.dromara.system.service.IIeLegaldocService;
import org.dromara.system.service.impl.IeLegaldocServiceImpl;
import org.springframework.beans.BeanUtils;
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
import org.dromara.system.domain.vo.IePurchaseordersVo;
import org.dromara.system.domain.bo.IePurchaseordersBo;
import org.dromara.system.service.IIePurchaseordersService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 国内采购合同
 * 前端访问路由地址为:/system/PurchaseOrderS
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/PurchaseOrderS")
public class IePurchaseordersController extends BaseController {

    private final IIePurchaseordersService iePurchaseordersService;
    private final IeLegaldocServiceImpl ieLegaldocService;

    private final IIeFileprocessService ieFileprocessService;
    private final IIeJiesuanSService ieJiesuanSService;

    /**
     * 查询国内采购合同列表
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePurchaseordersVo> list(IePurchaseordersBo bo, PageQuery pageQuery) {
        return iePurchaseordersService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出国内采购合同列表
     */
    @SaCheckPermission("system:PurchaseOrderS:export")
    @Log(title = "国内采购合同", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePurchaseordersBo bo, HttpServletResponse response) {
        List<IePurchaseordersExcelVo> list = iePurchaseordersService.exportList(bo);
        ExcelUtil.exportExcel(list, "国内采购合同", IePurchaseordersExcelVo.class, response);
    }

    /**
     * 获取国内采购合同详细信息
     *
     * @param PONo 主键
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{PONo}")
    public R<IeVPurchaseOrderSVO> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String PONo) {
        return R.ok(iePurchaseordersService.queryVOById(PONo));
    }



    /**
     * 获取国内采购合同详细信息
     *
     * @param PONo 主键
     */
    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/con/{PONo}")
    public R<IePurchaseordersVo> getConTractInfo(@NotNull(message = "主键不能为空")
                                          @PathVariable String PONo) {
        return R.ok(iePurchaseordersService.queryConTractById(PONo));
    }

    /**
     * 新增国内采购合同
     */
    @SaCheckPermission("system:PurchaseOrderS:add")
    @Log(title = "国内采购合同", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IePurchaseordersBo bo) {
        return toAjax(iePurchaseordersService.insertByBo(bo));
    }

    /**
     * 新增国内采购合同-整单新增
     */
    @SaCheckPermission("system:PurchaseOrderS:add")
    @Log(title = "国内采购合同-整单新增", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/addEntirety")
    public R<IePurchaseordersVo> addEntirety(@RequestBody JSONObject param) {
        return R.ok(iePurchaseordersService.insertEntirety(param));
    }

    /**
     * 修改国内采购合同
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IePurchaseordersBo bo) {
        return toAjax(iePurchaseordersService.updateByBo(bo));
    }

    /**
     * 修改国内采购合同
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/editEntirety")
    public R<IePurchaseordersVo> editEntirety(@RequestBody JSONObject param) {
        return R.ok(iePurchaseordersService.updateEntirety(param));
    }

    /**
     * 删除国内采购合同
     *
     * @param PONos 主键串
     */
    @SaCheckPermission("system:PurchaseOrderS:remove")
    @Log(title = "国内采购合同", businessType = BusinessType.DELETE)
    @DeleteMapping("/{PONos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] PONos) {
        return toAjax(iePurchaseordersService.deleteWithValidByIds(PONos, true));
    }

    //
    /**
     * 新增时获取国内采购合同的合同条款
     *
     *
     */
    @GetMapping("/contractTerms")
    public R<IeVPurchaseOrderSTermsVO> getContractTerms() {
        IeVPurchaseOrderSTermsVO vo = new IeVPurchaseOrderSTermsVO();
        LambdaQueryWrapper<IeLegaldoc> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeLegaldoc::getLglType,"PODoc");

        IeLegaldoc ieLegaldocs = ieLegaldocService.getOne(lqw);
        if(Objects.nonNull(ieLegaldocs)){
            vo.setLglName(ieLegaldocs.getLglName());
            vo.setLglContent(ieLegaldocs.getLglContent());
        }

        return R.ok(vo);

    }

    /**
     * 新增国内采购合同-商品计算
     */
    @SaCheckPermission("system:PurchaseOrderS:edit")
    @Log(title = "国内采购合同-商品计算", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @GetMapping("/updateGoodsCalculate")
    public R<String> updateGoodsInvoiceAmount(@RequestParam String PONo) {
        IePurchaseordersVo ieVPurchaseOrderSVO = iePurchaseordersService.queryById(PONo);
        if(Objects.nonNull(ieVPurchaseOrderSVO)){
            IePurchaseordersBo vo = BeanUtil.copyProperties(ieVPurchaseOrderSVO, IePurchaseordersBo.class);
            iePurchaseordersService.goodsInvoiceAmount(vo);
        }
        return R.ok("true");


    }
    /**
     * 提交审批
     */
    @SaCheckPermission("system:PurchaseOrderS:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        iePurchaseordersService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 撤销审批
     */
    @SaCheckPermission("system:PurchaseOrderS:audit")
    @Log(title = "撤销审批", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        iePurchaseordersService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }


    @SaCheckPermission(value = {"system:PurchaseOrderS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        return ieJiesuanSService.getInvoList(bo, pageQuery);
    }
}
