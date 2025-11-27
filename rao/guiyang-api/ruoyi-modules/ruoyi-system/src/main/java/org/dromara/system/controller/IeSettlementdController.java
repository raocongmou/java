package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson2.JSONObject;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IeSettlementsBo;
import org.dromara.system.domain.vo.IeSettlementdVo;
import org.dromara.system.domain.vo.IeSettlementsVo;
import org.dromara.system.service.IIeSettlementdService;
import org.dromara.system.service.IIeSettlementsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/settlementd")
public class IeSettlementdController extends BaseController {

    private final IIeSettlementdService ieSettlementdService;
    private final IIeSettlementsService ieSettlementsService;

    /**
     * 查询收汇水单列表
     */
    @SaCheckPermission("system:settlements:lingyong")
    @GetMapping("/settlements/list")
    public TableDataInfo<IeSettlementsVo> list(IeSettlementsBo bo, PageQuery pageQuery) {
        return ieSettlementsService.queryPageListForLingyong(bo, pageQuery);
    }

    @SaCheckPermission("system:settlements:lingyong")
    @GetMapping("/settlements/{pkid}")
    public R<IeSettlementsVo> getInfo(@NotNull(message = "主键不能为空")
                                      @PathVariable Long pkid) {
        return R.ok(ieSettlementsService.queryById(pkid));
    }

    /**
     * 领用列表
     */
    @SaCheckPermission("system:settlements:lingyong")
    @GetMapping("/list")
    public R<List<IeSettlementdVo>> list(@RequestParam("fpkid") Long fpkid) {
        return R.ok(ieSettlementdService.getByFpkid(fpkid));
    }

    /**
     * 合作方
     */
    @SaCheckPermission("system:settlements:lingyong")
    @GetMapping("/employee")
    public R<VEmp> getEmployee(@RequestParam("employeeno") String employeeno) {
        return R.ok(ieSettlementdService.getEmployee(employeeno));
    }

    /**
     * 维护领用表
     */
    @SaCheckPermission("system:settlements:lingyong")
    @RepeatSubmit()
    @PostMapping()
    public R<HashMap<String, Object>> manage(@RequestBody JSONObject param) {

        IeSettlementsVo manage = ieSettlementdService.manage(param);
        //修改国别
//        JSONObject settlements = param.getJSONObject("settlements");
//        IIeSettlementsService settlementsService = SpringUtils.getBean(IIeSettlementsService.class);
//        settlementsService.updateByBo(settlements);

        List<String> checkList = ieSettlementdService.checkBeforeClaim(manage);
        HashMap<String, Object> res = MapUtil.newHashMap();
        res.put("checkList", checkList);
        res.put("ieSettlements", manage);
        return R.ok(res);
    }

    /**
     * 确认领用
     */
    @SaCheckPermission("system:settlements:lingyong")
    @RepeatSubmit()
    @PostMapping("/confirm/{pkdid}")
    public R<List<String>> confirm(@PathVariable("pkdid") Long pkdid) {
        return R.ok(ieSettlementdService.confirm(pkdid));
    }

    /**
     * 取消确认领用
     */
    @SaCheckPermission("system:settlements:lingyong")
    @RepeatSubmit()
    @PostMapping("/cancel/confirm/{pkdid}")
    public R<List<String>> cancelConfirm(@PathVariable("pkdid") Long pkdid) {
        return R.ok(ieSettlementdService.cancelConfirm(pkdid));
    }

}
