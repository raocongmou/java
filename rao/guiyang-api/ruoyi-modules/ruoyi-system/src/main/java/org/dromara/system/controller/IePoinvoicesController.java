package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;

import cn.dev33.satoken.annotation.SaCheckRole;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeJiesuanS;
import org.dromara.system.domain.bo.IeInvoicemBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeInvoicemService;
import org.dromara.system.service.IIeJiesuanSService;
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
import org.dromara.system.domain.vo.IePoinvoicesVo;
import org.dromara.system.domain.bo.IePoinvoicesBo;
import org.dromara.system.service.IIePoinvoicesService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 采购发票登记
 * 前端访问路由地址为:/system/PoinvoiceS
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/PoinvoiceS")
public class IePoinvoicesController extends BaseController {

    private final IIePoinvoicesService iePoinvoicesService;
    private final IIeFileprocessService ieFileprocessService;
    /**
     * 查询采购发票登记列表
     */
    @SaCheckPermission(value = {"system:PoinvoiceS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IePoinvoicesVo> list(IePoinvoicesBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setUserId(1989L);
        }
        return iePoinvoicesService.queryPageList(Convert.toInt(loginUser.getEmployeeid()), bo, pageQuery);
    }

    /**
     * 导出采购发票登记列表
     */
    @SaCheckPermission("system:PoinvoiceS:export")
    @Log(title = "采购发票登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IePoinvoicesBo bo, HttpServletResponse response) {
        List<IePoinvoicesVo> list = iePoinvoicesService.queryList(bo);
        ExcelUtil.exportExcel(list, "采购发票登记", IePoinvoicesVo.class, response);
    }

    /**
     * 获取采购发票登记详细信息
     *
     * @param POInvoiceNo 主键
     */
    @SaCheckPermission(value = {"system:PoinvoiceS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{POInvoiceNo}")
    public R<IePoinvoicesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String POInvoiceNo) {
        return R.ok(iePoinvoicesService.queryById(POInvoiceNo));
    }

    /**
     * 新增采购发票登记
     */
    @SaCheckPermission("system:PoinvoiceS:add")
    @Log(title = "采购发票登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IePoinvoicesVo> add(@RequestBody JSONObject param) {
        IePoinvoicesBo add = iePoinvoicesService.add(param);
        iePoinvoicesService.updateqtysum(param);
        IePoinvoicesVo iePoinvoicesVo = new IePoinvoicesVo();
        iePoinvoicesVo.setPOInvoiceNo(add.getPOInvoiceNo());
        iePoinvoicesVo.setPosid(add.getPosid());

        return R.ok(iePoinvoicesVo);
    }

    /**
     * 修改采购发票登记
     */
    @SaCheckPermission("system:PoinvoiceS:edit")
    @Log(title = "采购发票登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IePoinvoicesVo> edit(@RequestBody JSONObject param) {
        iePoinvoicesService.edit(param);
        //更新采购发票信息的qtysum ， 汇总对应的IE_PoinvoiceM1的notequantity给qtysum
        iePoinvoicesService.updateqtysum(param);

        IePoinvoicesBo iePoinvoicesBo = BeanUtil.toBean(param.get("IePoinvoices"), IePoinvoicesBo.class);

        IePoinvoicesVo iePoinvoicesVo = new IePoinvoicesVo();
        iePoinvoicesVo.setPOInvoiceNo(iePoinvoicesBo.getPOInvoiceNo());
        iePoinvoicesVo.setPosid(iePoinvoicesBo.getPosid());

        return R.ok(iePoinvoicesVo);
    }

    /**
     * 删除采购发票登记
     *
     * @param POInvoiceNos 主键串
     */
    @SaCheckPermission("system:PoinvoiceS:remove")
    @Log(title = "采购发票登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{POInvoiceNos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] POInvoiceNos) {
        return toAjax(iePoinvoicesService.deleteWithValidByIds(List.of(POInvoiceNos), true));
    }

    private final IIeJiesuanSService ieJiesuanSService;

    /**
     * 查询出口单证
     */
    @SaCheckPermission({"system:PoinvoiceS:query"})
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        return ieJiesuanSService.getInvoList(bo, pageQuery);
    }
    private final IIeInvoicemService ieInvoicemService;
    /**
     * 获取商品信息
     */
    @SaCheckPermission(value = {"system:PoinvoiceS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvomlist")
    public TableDataInfo<HashMap<String, Object>> list(IeInvoicemBo bo, PageQuery pageQuery) {
        if (bo.getObjectNo() == null){
            bo.setObjectNo("ED11");
        }
        pageQuery.setOrderByColumn("RefNo");
        pageQuery.setIsAsc("asc");
        TableDataInfo<HashMap<String, Object>> invomlist =  iePoinvoicesService.getInvomlist(bo, pageQuery);
        return invomlist;
    }


    /**
     * 提交审批
     */
    @SaCheckPermission("system:PoinvoiceS:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        iePoinvoicesService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:PoinvoiceS:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        iePoinvoicesService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 判断是否已结算  只要判断发票号是否存在关联的结算单
     */
    @SaCheckPermission(value = {"system:PoinvoiceS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/checkIsJS")
    public R<JSONObject> checkIsJS(IeInvoicesBo bo) {
        LambdaQueryWrapper<IeJiesuanS> law = Wrappers.lambdaQuery(IeJiesuanS.class);
        law.eq(IeJiesuanS::getInvoiceno, bo.getInvoiceNo());
        IeJiesuanS one = ieJiesuanSService.getOne(law);
        JSONObject retJson = new JSONObject();
        if (ObjectUtil.isNotEmpty(one)){
            retJson.put("isJS", true);
        }else{
            retJson.put("isJS", false);
        }
        return R.ok(retJson);
    }

}
