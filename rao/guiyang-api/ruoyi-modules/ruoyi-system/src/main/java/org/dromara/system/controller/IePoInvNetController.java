package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.condition.IePoInvDecCondition;
import org.dromara.system.domain.condition.IePoInvNetCondition;
import org.dromara.system.domain.form.*;
import org.dromara.system.domain.vo.IePoInvNetClaimVo;
import org.dromara.system.domain.vo.IePoInvNetVo;
import org.dromara.system.service.ErpEnumDataService;
import org.dromara.system.service.ErpIePoInvDecCrossCheckingService;
import org.dromara.system.service.ErpIePoInvNetService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 进项发票
 * 前端访问路由地址为:/system/poInvNet
 *
 * @author Xsx
 * @date 2025-02-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/poInvNet")
public class IePoInvNetController extends BaseController {

    private final ErpIePoInvNetService iePoInvNetService;
    private final ErpEnumDataService erpEnumDataService;
    private final ErpIePoInvDecCrossCheckingService erpIePoInvDecCrossCheckingService;

    /**
     * 查询进项发票列表
     */
    @SaCheckPermission(value = {"system:poInvNet:query","system:basic:query"}, mode = SaMode.OR)
    @PostMapping("/list")
    public TableDataInfo<IePoInvNetVo> list(@RequestBody IePoInvNetCondition iePoInvNetCondition) {
        iePoInvNetCondition.setUserId(getRequestUserId());
        return iePoInvNetService.queryPageList(iePoInvNetCondition);
    }

    /**
     * 进项发票认领列表查询
     */
    @SaCheckPermission("system:poInvNet:claimList")
    @PostMapping("/claimList")
    public R<List<IePoInvNetClaimVo>> claimList(@RequestBody IePoInvNetCondition iePoInvNetCondition) {
        iePoInvNetCondition.setUserId(getRequestUserId());
        List<IePoInvNetClaimVo> list = iePoInvNetService.queryClaimPageList(iePoInvNetCondition);
        return R.ok(list);
    }

    /**
     * 进项发票认领列表查询
     */
    @SaCheckPermission("system:poInvNet:claimList")
    @PostMapping("/doClaim")
    public R<List<IePoInvNetClaimVo>> doClaim(@RequestBody IePoInvNetClaimDto iePoInvNetCondition) {
        iePoInvNetCondition.setEmpId(getRequestUserId());
        iePoInvNetService.doClaim(iePoInvNetCondition);
        return R.ok("认领成功!");
    }

    /**
     * 进项发票认领列表查询
     */
    @SaCheckPermission("system:poInvNet:claimList")
    @PostMapping("/cancelClaim")
    public R<List<IePoInvNetClaimVo>> cancelClaim(@RequestBody IePoInvNetClaimDto iePoInvNetCondition) {
        iePoInvNetCondition.setEmpId(getRequestUserId());
        iePoInvNetService.cancelClaim(iePoInvNetCondition);
        return R.ok("撤销成功!");
    }

    /**
     * 认领的是检验 销售方是否有效。
     *
     * @param iePoInvNetCondition
     * @return
     */
    @PostMapping("/querySalerName")
    public R<Map<String, String>> querySalerName(@RequestBody IePoInvNetCondition iePoInvNetCondition) {
        iePoInvNetCondition.setUserId(getRequestUserId());
        Map<String, String> stringStringMap = iePoInvNetService.querySalerName(iePoInvNetCondition);
        return R.ok(stringStringMap);
    }

//    /**
//     * 导出进项发票列表
//     */
//    @SaCheckPermission("system:poInvNet:export")
//    @Log(title = "进项发票", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IePoInvNetBo bo, HttpServletResponse response) {
//        List<IePoInvNetVo> list = iePoInvNetService.queryList(bo);
//        ExcelUtil.exportExcel(list, "进项发票", IePoInvNetVo.class, response);
//    }
//

    /**
     * 获取进项发票详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:poInvNet:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<ErpIePoInvFo> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long pkid) {
        return R.ok(iePoInvNetService.detail(pkid, getRequestUserId()));
    }


    /**
     * 获取一个出口发票的数据
     *
     * @param iePoInvDecCondition 主键
     */
    @SaCheckPermission("system:poInvNet:check")
    @PostMapping("/crossChecking/invNet")
    public R<ErpDiCheckingDecInvDto> crossCheckingInvNet(@RequestBody IePoInvDecCondition iePoInvDecCondition) {
        iePoInvDecCondition.setUserId(getRequestUserId());
        return R.ok(erpIePoInvDecCrossCheckingService.crossCheckingInvNet(iePoInvDecCondition));
    }


    /**
     * 取待核销的数据记录
     *
     * @param iePoInvDecCondition 主键
     */
    @SaCheckPermission("system:poInvNet:check")
    @PostMapping("/crossChecking/dec")
    public R<ErpDiCheckingDecInvDto> crossCheckingDec(@RequestBody IePoInvDecCondition iePoInvDecCondition) {
        iePoInvDecCondition.setUserId(getRequestUserId());
        return R.ok(erpIePoInvDecCrossCheckingService.crossCheckingDec(iePoInvDecCondition));
    }


    /**
     * 执行核销逻辑
     *
     * @param iePoInvDecDoCrossCheckDto 主键
     */
    @SaCheckPermission("system:poInvNet:check")
    @PostMapping("/doCrossCheck")
    public R doCrossCheck(@RequestBody IePoInvDecDoCrossCheckDto iePoInvDecDoCrossCheckDto) {
        iePoInvDecDoCrossCheckDto.setUserId(getRequestUserId());
        String s = erpIePoInvDecCrossCheckingService.doCrossCheck(iePoInvDecDoCrossCheckDto);
        return R.ok(s);
    }

    @PostMapping("/doTestCrossCheck")
    public R doTestCrossCheck(@RequestBody String jsonStr) {
        erpIePoInvDecCrossCheckingService.testCrossCheck(jsonStr);
        return R.ok();
    }

    @GetMapping("/baseDataEnum")
    public R<Map<String, List<BaseDataEnum>>> baseDataEnum() {
        Map<String, List<BaseDataEnum>> baseMap = erpEnumDataService.selectPoInvNet();
        return R.ok(baseMap);
    }

    private Long getRequestUserId() {
        return LoginHelper.getLoginUser().getEmployeeid();
//        return 5717L;
    }

}
