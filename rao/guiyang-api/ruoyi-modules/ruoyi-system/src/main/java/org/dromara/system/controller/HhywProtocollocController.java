package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.system.domain.vo.HhywProtocollocVo;
import org.dromara.system.domain.bo.HhywProtocollocBo;
import org.dromara.system.service.IHhywProtocollocService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 协议相关信息存储
 * 前端访问路由地址为:/system/hhprotocolloc
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/hhprotocolloc")
public class HhywProtocollocController extends BaseController {

    private final IHhywProtocollocService hhywProtocollocService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询协议相关信息存储列表
     */
    @SaCheckPermission(value = {"system:hhprotocolloc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<HhywProtocollocVo> list(HhywProtocollocBo bo, PageQuery pageQuery) {
        return hhywProtocollocService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询合作协议，审批状态通过且在有效期内的数据
     */
    @SaCheckPermission(value = {"system:hhprotocolloc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getHZXYDate")
    public TableDataInfo<HhywProtocollocVo> getHZXYDate(HhywProtocollocBo bo, PageQuery pageQuery) {
        return hhywProtocollocService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出协议相关信息存储列表
     */
    @SaCheckPermission("system:hhprotocolloc:export")
    @Log(title = "协议相关信息存储", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywProtocollocBo bo, HttpServletResponse response) {
        List<HhywProtocollocVo> list = hhywProtocollocService.queryList(bo);
        ExcelUtil.exportExcel(list, "协议相关信息存储", HhywProtocollocVo.class, response);
    }

    /**
     * 获取协议相关信息存储详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:hhprotocolloc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<Map> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
//        HhywProtocollocVo vo = hhywProtocollocService.queryById(pkid); // 获取原始数据
        HhywProtocollocVo vo = hhywProtocollocService.selectDetail(pkid); // 获取原始数据
        Map<String, Object> result = new HashMap<>();
        result.put("HhywProtocolloc", vo); // 包装成新的结构
        return R.ok(result);
    }


    /**
     * 新增协议相关信息存储
     */
    @SaCheckPermission("system:hhprotocolloc:add")
    @Log(title = "协议相关信息存储", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywProtocollocVo> add(@RequestBody JSONObject param) {
        HhywProtocollocBo hBo = hhywProtocollocService.add(param,true);
        HhywProtocollocVo hVo = BeanUtil.toBean(hBo, HhywProtocollocVo.class);
        return R.ok(hVo);
    }

    /**
     * 修改协议相关信息存储
     */
    @SaCheckPermission("system:hhprotocolloc:edit")
    @Log(title = "协议相关信息存储", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywProtocollocVo> edit(@RequestBody JSONObject param) {
        int edit = hhywProtocollocService.edit(param);
        HhywProtocollocBo hBo = BeanUtil.toBean(param.get("HhywProtocolloc"), HhywProtocollocBo.class);
//        hhywProtocollocService.updateInvoiceMPrice(param);//更新发票金额
        HhywProtocollocVo hVo = new HhywProtocollocVo();
        hVo.setPkid(hBo.getPkid());
        hVo.setProtocolno(hBo.getProtocolno());
        return R.ok(hVo);
    }

    /**
     * 删除协议相关信息存储
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:hhprotocolloc:remove")
    @Log(title = "协议相关信息存储", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        Boolean b = hhywProtocollocService.remove(pkids, loginUser.getEmployeeid());
        return toAjax( b);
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
//        hhywProtocollocService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf,loginUser.getEmployeeid());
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
//        hhywProtocollocService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf,loginUser.getEmployeeid());
        return toAjax(true);
    }
}
