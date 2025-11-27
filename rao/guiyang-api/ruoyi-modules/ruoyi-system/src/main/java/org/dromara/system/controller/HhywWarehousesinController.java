package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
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
import org.dromara.system.domain.ErpImWareInRefOrderItem;
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.system.domain.condition.ImWareInRefOrderCondition;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.system.service.ErpImWarehousesService;
import org.dromara.system.service.IHhywWarehousesService;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 入库单/出库单主表
 * 前端访问路由地址为:/system/warehousesin
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/warehousesin")
public class HhywWarehousesinController extends BaseController {

    private final ErpImWarehousesService erpImWarehousesService;
    private final IHhywWarehousesService hhywWarehousesService;
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 查询出入库单列表
     */
    @SaCheckPermission(value = {"system:warehousesin:query","system:basic:query"}, mode = SaMode.OR)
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
    @SaCheckPermission("system:warehousesin:export")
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
    @SaCheckPermission(value = {"system:warehousesin:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{WareHsId}")
    public R<HhywWarehousesVo> getInfo(@NotNull(message = "主键不能为空")
                                       @PathVariable Long WareHsId) {
        HhywWarehousesVo vo = hhywWarehousesService.selectDetail(WareHsId); // 获取原始数据
        HhywWarehousesVo bean = BeanUtil.toBean(vo, HhywWarehousesVo.class);
        return R.ok(bean);
    }

    /**
     * 新增入库单
     */
    @SaCheckPermission("system:warehousesin:add")
    @Log(title = "新增入库单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywWarehousesVo> add(@RequestBody JSONObject param) {
        HhywWarehousesBo Bo = hhywWarehousesService.insertByBo(param);
        HhywWarehousesVo hVo = BeanUtil.toBean(Bo, HhywWarehousesVo.class);
        return R.ok(hVo);
    }

    /**
     * 入库单选择上游单据 主表子表混合查询
     */
    @SaCheckPermission("system:warehousesin:edit")
    @PostMapping("/getRefOrderItem")
    public TableDataInfo<ErpImWareInRefOrderItem> getRefOrderItem(@RequestBody ImWareInRefOrderCondition imWareInRefOrderCondition) {
        imWareInRefOrderCondition.setUserId(LoginHelper.getLoginUser().getEmployeeid());
        return erpImWarehousesService.getWareInRefOrder(imWareInRefOrderCondition);
    }

    /**
     * 修改入库单
     */
    @SaCheckPermission("system:warehousesin:edit")
    @Log(title = "修改入库单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywWarehousesVo> edit(@RequestBody JSONObject param) {
        int edit = hhywWarehousesService.editin(param);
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
    @SaCheckPermission("system:warehousesin:remove")
    @Log(title = "出入库单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{WareHsIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] WareHsIds) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        hhywWarehousesService.removein(WareHsIds, loginUser.getEmployeeid());
        return toAjax(1);
    }

    /**
     * 提交审批
     */
    @SaCheckPermission("system:warehousesin:audit")
    @Log(title = "提交审批", businessType = BusinessType.UPDATE)
    @PostMapping("/apply")
    public R<Void> apply(@RequestBody JSONObject param) {
        spFileaudit spf = param.toBean(spFileaudit.class);
        LoginUser loginUser = LoginHelper.getLoginUser();
        //提交审批前需要做校验，
//        hhywWarehousesService.checkinQforApproval(spf.getObjid());
//        hhywWarehousesService.auditapply(spf,loginUser.getEmployeeid());
        ieFileprocessService.auditapply(spf, loginUser.getEmployeeid());
        return toAjax(true);
    }


    /**
     * 申请撤销
     */
    @SaCheckPermission("system:warehousesin:audit")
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
     * 入库单验收
     */
    @SaCheckPermission("system:warehousescheckin:check")
    @Log(title = "出入库单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/check")
    public R<HhywWarehousesVo> check(@RequestBody JSONObject param) {

        // 直接调用 Service 中封装好的验收处理方法
        hhywWarehousesService.checkAndSave(param);
        JSONObject warehouses = param.getJSONObject("Warehouses");
        Long wareHsId = warehouses.getLong("WaresId");
        Long wareHsNo = warehouses.getLong("WareHsNo");
        HhywWarehousesVo vo = new HhywWarehousesVo();
        vo.setWareHsId(wareHsId);
        vo.setWareHsNo(wareHsNo);
        return R.ok("验收并保存成功", vo);
    }

    /**
     * 查询可出库的入库单列表
     * 入库单要求：审批通过且已验收，可出库数量 > 0
     * 可出库数量 = 结余数量 - 出库未验收数量
     */
    @SaCheckPermission("system:warehousesin:list")
    @GetMapping("/availList")
    public TableDataInfo<HhywWarehousesVo> availList(HhywWarehousesBo bo, PageQuery pageQuery) {
        return hhywWarehousesService.availList(bo, pageQuery);
    }
}
