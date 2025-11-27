package org.dromara.system.controller;

import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.system.domain.HhywRecpayregists;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.system.domain.vo.HhywRecpayregistsVo;
import org.dromara.system.domain.bo.HhywRecpayregistsBo;
import org.dromara.system.service.IHhywRecpayregistsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 收款登记
 * 前端访问路由地址为:/system/recpayregists
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/recpayregists")
public class HhywRecpayregistsController extends BaseController {

    private final IHhywRecpayregistsService hhywRecpayregistsService;


    /**
     * 查询收款登记列表
     */
    @SaCheckPermission("system:recpayregists:list")
    @GetMapping("/list")
    public TableDataInfo<HhywRecpayregistsVo> list(HhywRecpayregistsBo bo, PageQuery pageQuery) {
        return hhywRecpayregistsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出收款登记列表
     */
    @SaCheckPermission("system:recpayregists:export")
    @Log(title = "收款登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywRecpayregistsBo bo, HttpServletResponse response) {
        List<HhywRecpayregistsVo> list = hhywRecpayregistsService.queryList(bo);
        ExcelUtil.exportExcel(list, "收款登记", HhywRecpayregistsVo.class, response);
    }

    /**
     * 获取收款登记详细信息
     *
     * @param rano 主键
     */
    @SaCheckPermission(value = {"system:recpayregists:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{rano}")
    public R<Map<String, Object>> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String rano) {
//        return R.ok(hhywRecpayregistsService.queryById(rano));
        return R.ok(hhywRecpayregistsService.queryById(rano));
    }

    /**
     * 新增收款登记
     */
    @SaCheckPermission("system:recpayregists:add")
    @Log(title = "收款登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywRecpayregistsVo> add(@RequestBody JSONObject param) {
//        return toAjax(hhywRecpayregistsService.insertByBo(param));
        // 调用支持 JSONObject 的新增方法
        HhywRecpayregistsVo vo = hhywRecpayregistsService.insertByBo(param);
        return R.ok(vo);
    }

    /**
     * 修改收款登记
     */
    @SaCheckPermission("system:recpayregists:edit")
    @Log(title = "收款登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywRecpayregistsVo> edit(@RequestBody JSONObject param) {
//        HhywRecpayregistsBo bo = hhywRecpayregistsService.updateByBo(param);
//        HhywRecpayregistsVo vo = new HhywRecpayregistsVo();
//        vo.setRano(bo.getRano());
//        vo.setAmntfeesum(bo.getAmntfeesum());
//        vo.setRecievedate(bo.getRecievedate());
//        return R.ok(vo);
        HhywRecpayregistsVo vo = hhywRecpayregistsService.updateByBo(param);
        return R.ok(vo);
    }

    /**
     * 删除收款登记
     *
     * @param ranos 主键串
     */
    @SaCheckPermission("system:recpayregists:remove")
    @Log(title = "收款登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ranos}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] ranos) {
        return toAjax(hhywRecpayregistsService.deleteWithValidByIds(List.of(ranos), true));
    }

    /**
     * 确认收款
     * @param param
     * @return
     */
    @SaCheckPermission("system:recpayregists:confirm")
    @PostMapping("/confirm")
    public R<Map<String, Object>> confirm(@RequestBody JSONObject param) {
        String rano = param.getStr("rano");
        if (StrUtil.isBlank(rano)) {
            throw new ServiceException("参数[rano]不能为空");
        }
        return R.ok(hhywRecpayregistsService.confirmByRano(rano));
    }

    /**
     * 取消确认收款
     * @param param JSON 参数，包含 rano
     * @return 取消结果
     */
    @SaCheckPermission("system:recpayregists:unconfirm")
    @PostMapping("/unconfirm")
    public R<Map<String, Object>> unconfirm(@RequestBody JSONObject param) {
        String rano = param.getStr("rano");
        if (StrUtil.isBlank(rano)) {
            throw new ServiceException("参数[rano]不能为空");
        }
        return R.ok(hhywRecpayregistsService.unconfirmByRano(rano));
    }

    /**
     * 根据进口发票号获取收款登记详细信息
     *
     * @param invoicNo 发票号
     */
    @SaCheckPermission("system:recpayregists:queryck")
    @GetMapping("/orderno/{invoicNo}")
    public  R<List<Map<String, Object>>> getInfoByOrderno(
        @NotNull(message = "订单号不能为空")
        @PathVariable String invoicNo) {
        return R.ok(hhywRecpayregistsService.queryFlatByOrderno(invoicNo));
    }





}
