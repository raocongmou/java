package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.BankRemittanceRecBo;
import org.dromara.system.domain.bo.BankRemittanceRecGenBo;
import org.dromara.system.domain.vo.BankRemittanceRecVo;
import org.dromara.system.service.IBankRemittanceRecService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * CBS收汇对账单
 * 前端访问路由地址为:/system/remittanceRec
 *
 * @author Xsx
 * @date 2025-02-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/remittanceRec")
public class BankRemittanceRecController extends BaseController {

    private final IBankRemittanceRecService bankRemittanceRecService;

    /**
     * CBS收汇对账单列表
     */
    @SaCheckPermission("system:shouhuicbs:index")
    @GetMapping("/list")
    public TableDataInfo<BankRemittanceRecVo> list(BankRemittanceRecBo bo, PageQuery pageQuery) {
        return bankRemittanceRecService.queryPageList(bo, pageQuery);
    }

    /**
     * 生成水单
     */
    @SaCheckPermission("system:shouhuicbs:index")
    @PostMapping("gen")
    public R<Void> gen(@RequestBody BankRemittanceRecGenBo bo) {
        bankRemittanceRecService.gen(bo);
        return R.ok();
    }


}
