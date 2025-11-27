package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.system.domain.condition.ImWareInRefOrderCondition;
import org.dromara.system.domain.form.ErpImWareOutRefOrderDto;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.system.service.ErpImWarehousesService;
import org.dromara.system.service.IHhywWarehousesService;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 入库单/出库单主表
 * 前端访问路由地址为:/system/warehousesout
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/warehousesout")
public class HhywWarehousesoutController extends BaseController {

    private final IHhywWarehousesService hhywWarehousesService;
    private final IIeFileprocessService ieFileprocessService;
    private final ErpImWarehousesService erpImWarehousesService;

    /**
     * 查询出入库单列表
     */
    @SaCheckPermission("system:warehousesout:list")
    @GetMapping("/list")
    public TableDataInfo<HhywWarehousesVo> list(HhywWarehousesBo bo, PageQuery pageQuery) {
//        return hhywWarehousesService.queryPageList(bo, pageQuery);
        LoginUser loginUser = LoginHelper.getLoginUser();
        //从视图读取
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        return hhywWarehousesService.getImpcontractsList(loginUser.getEmployeeid().intValue(), bo, pageQuery);
    }

    /**
     * 导出出入库单列表
     */
    @SaCheckPermission("system:warehousesout:export")
    @Log(title = "出入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywWarehousesBo bo, HttpServletResponse response) {
        List<HhywWarehousesVo> list = hhywWarehousesService.queryList(bo);
        ExcelUtil.exportExcel(list, "出入库导出", HhywWarehousesVo.class, response);
    }

    /**
     * 获取出入库单详细信息
     *
     * @param WareHsId 主键
     */
    @SaCheckPermission(value = {"system:warehousesout:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{WareHsId}")
    public R<HhywWarehousesVo> getInfo(@NotNull(message = "主键不能为空")
                                       @PathVariable Long WareHsId) {
        HhywWarehousesVo vo = hhywWarehousesService.selectDetail(WareHsId); // 获取原始数据
        HhywWarehousesVo bean = BeanUtil.toBean(vo, HhywWarehousesVo.class);
        return R.ok(bean);
    }

    /**
     * 新增出入库单
     */
    @SaCheckPermission("system:warehousesout:add")
    @Log(title = "出入库单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywWarehousesVo> add(@RequestBody JSONObject param) {
        HhywWarehouses hBo = hhywWarehousesService.addout(param, true);
        HhywWarehousesVo hVo = BeanUtil.toBean(hBo, HhywWarehousesVo.class);
        return R.ok(hVo);
    }


    /**
     * 修改出入库单
     */
    @SaCheckPermission("system:warehousesout:edit")
    @Log(title = "出入库单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywWarehousesVo> edit(@RequestBody JSONObject param) {
        int edit = hhywWarehousesService.editout(param);
        HhywWarehousesBo hBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);
        HhywWarehousesVo hVo = new HhywWarehousesVo();
        hVo.setWareHsId(Long.valueOf(hBo.getWareHsId()));
        hVo.setWareHsNo(hBo.getWareHsNo());
        return R.ok(hVo);
    }


    /**
     * 删除出入库单
     *
     * @param WareHsIds 主键串
     */
    @SaCheckPermission("system:warehousesout:remove")
    @Log(title = "出入库单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{WareHsIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] WareHsIds) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywWarehousesService.removeout(WareHsIds, loginUser.getEmployeeid());
        return toAjax(1);
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:warehousesout:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywWarehousesService.auditapply(spf,loginUser.getEmployeeid());
        //提交审批前需要做校验，
        hhywWarehousesService.checkoutQforApproval(spf.getObjid());
        ieFileprocessService.auditapply(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:warehousesout:audit")
    @Log(title = "申请撤销", businessType = BusinessType.UPDATE)
    @PostMapping("/auditcancel")
    public R<Void> auditcancel(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
//        hhywWarehousesService.auditcancel(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditcancel(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }

    /**
     * 出库单验收
     */
    @SaCheckPermission("system:warehousescheckout:check")
    @Log(title = "出库单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/check")
    public R<HhywWarehousesVo> check(@RequestBody JSONObject param) {
        // 验收时根据进口发票号下的所有实入数量检查，数量累计<=进口到单数量*（1+溢装）
        HhywWarehousesBo warehousesBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);
//        if (warehousesBo != null && warehousesBo.getWareHsId() != null) {
//            hhywWarehousesService.checkoutQforAcceptance(warehousesBo.getWareHsId().intValue());
//        }
        JSONObject warehousemJson = param.getJSONObject("Warehousem");
        List<HhywWarehousemBo> updateRecords = BeanUtil.copyToList(warehousemJson.getJSONArray("updateRecords"), HhywWarehousemBo.class);
        erpImWarehousesService.checkOut(warehousesBo, updateRecords, LoginHelper.getUserId());
        // 5. 提取主表参数用于返回
        JSONObject warehousesJson = param.getJSONObject("Warehouses");
        Long wareHsId = warehousesJson.getLong("WaresId");
        Long wareHsNo = warehousesJson.getLong("WareHsNo");

        HhywWarehousesVo vo = new HhywWarehousesVo();
        vo.setWareHsId(wareHsId);
        vo.setWareHsNo(wareHsNo);

        // 6. 返回带友好提示的数据（推荐方式）
        return R.ok("验收并更新成功", vo);
    }


    /**
     * 出库单选择入库单
     */
    @SaCheckPermission("system:warehousescheckout:edit")
    @RepeatSubmit()
    @PostMapping("/getRefOrder")
    public TableDataInfo<ErpImWareOutRefOrderDto> getRefOrder(@RequestBody ImWareInRefOrderCondition imWareInRefOrderCondition) {
        imWareInRefOrderCondition.setUserId(LoginHelper.getUserId());
        return erpImWarehousesService.getImwareOutRefOrder(imWareInRefOrderCondition);
    }


}
