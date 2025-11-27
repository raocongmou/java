package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.DecMatchM;
import org.dromara.system.domain.DecMatchS;
import org.dromara.system.domain.SysDictData;
import org.dromara.system.domain.bo.DecHeadPageBo;
import org.dromara.system.domain.bo.DecSaveMatchBo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.IDecHeadService;
import org.dromara.system.service.IDecMatchMService;
import org.dromara.system.service.IDecMatchSService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报关单
 * 前端访问路由地址为:/system/head
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@DS("kingbase")
@RequestMapping("/dechead")
public class DecHeadController extends BaseController {

    private final IDecHeadService decHeadService;
    private final IDecMatchSService decMatchSService;
    private final IDecMatchMService decMatchMService;

    /**
     * 查询报关单列表
     */
    @SaCheckPermission(value = {"system:dechead:query","system:basic:query","system:jkbaoguanim:import"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<DecHeadPageVo> list(DecHeadPageBo bo, PageQuery pageQuery) {
        return decHeadService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出
     */
    @Log(title = "报关单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecHeadPageBo bo, HttpServletResponse response) {
        if ("E".equals(bo.getIEFlag())) {
            List<DecHeadOutExcelVo> list = decHeadService.getExportList(bo);
            ExcelUtil.exportExcel(list, "出口报关单查询", DecHeadOutExcelVo.class, response);
        } else {
            List<DecHeadInExcelVo> list = decHeadService.getExportListIn(bo);
            ExcelUtil.exportExcel(list, "进口报关单查询", DecHeadInExcelVo.class, response);
        }
    }

    /**
     * 查询人员列表字典
     *
     * @param keyword
     * @return
     */
    @GetMapping("/employeex")
    public TableDataInfo<SysDictData> employeex(String keyword) {
        return decHeadService.employeexPageList(keyword);
    }

    /**
     * 获取报关单详细信息
     *
     * @param entryId 主键
     */
    @SaCheckPermission(value = {"system:dechead:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{entryId}")
    public R<DecHeadVo> getInfo(@NotNull(message = "主键不能为空")
                                @PathVariable String entryId) {
        return R.ok(decHeadService.queryById(entryId));
    }

    /**
     * 取消关联
     *
     * @param entryId
     */
    @SaCheckPermission("system:dechead:cancel")
    @GetMapping("/cancel")
    public R<?> cancel(String entryId, String invNo) {
        decHeadService.cancel(entryId, invNo);
        return R.ok();
    }

    /**
     * 重新匹配
     *
     * @param entryId
     */
    @SaCheckPermission("system:dechead:match")
    @GetMapping("/match")
    public R<?> match(String entryId, String invNo) {
        R<?> r = decHeadService.match(entryId, invNo);
        return r;
    }

    /**
     * 匹配分析主列表
     *
     * @param entryId
     * @return
     */
    @GetMapping("/listMatchs/{entryId}")
    public R<List<DecMatchS>> listMatchs(@PathVariable String entryId) {
        return R.ok(decMatchSService.listMatchs(entryId));
    }

    /**
     * 匹配分析商品列表
     *
     * @param entryId
     * @return
     */
    @GetMapping("/listMatchm/{entryId}")
    public R<List<DecMatchM>> listMatchm(@PathVariable String entryId) {
        return R.ok(decMatchMService.listMatchm(entryId));
    }



    /**
     * 查询未匹配发票号，公司简称匹配
     */
//    @SaCheckPermission(value = {"system:INVOICES:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getInvoList")
    public TableDataInfo<VIeInvoicesVo> getInvoList(String invoiceNo , PageQuery pageQuery) {
        return decMatchMService.getInvoList(invoiceNo, pageQuery);
    }



    /**
     * 手动分析
     *
     * @param invNo 出口发票号
     * @param entryId 报关单号
     * @return
     */
    @GetMapping("/matchManual/{invno}")
    public R<?> matchManual(@RequestParam(value = "invNo") String invNo,@RequestParam(value = "entryId") String entryId) {
        decHeadService.match(entryId, invNo);
       return R.ok();
    }

    /**
     * 匹配分析保存
     *
     * @param bo
     * @return
     */
    @PostMapping("/saveMatch")
    @Transactional(rollbackFor = Exception.class)
    public R<?> saveMatch(@RequestBody DecSaveMatchBo bo) {
        if (CollUtil.isNotEmpty(bo.getMatchS()))
            decMatchSService.saveProcess(bo);
        if (CollUtil.isNotEmpty(bo.getMatchM()))
            decMatchMService.saveProcess(bo);
        return R.ok();
    }
}
