package org.dromara.system.modules.tax.refund.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotBlank;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.modules.tax.refund.domain.bo.CreateDeclarationBatchBo;
import org.dromara.system.modules.tax.refund.domain.bo.DeclarationMatchListBo;
import org.dromara.system.modules.tax.refund.domain.bo.PendingDeclarationBo;
import org.dromara.system.modules.tax.refund.domain.vo.*;
import org.dromara.system.modules.tax.refund.service.PendingDeclarationService;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;


/**
 * 出口退税申报管理
 */
@RestController
@RequestMapping("/pendingDeclaration")
@Validated
public class PendingDeclarationController {

    @Resource
    private PendingDeclarationService pendingDeclarationService;

    /**
     * 开票和退税标志修改接口
     */
    @PutMapping("/updateInvoicingAndTaxRefund")
    @RepeatSubmit()
    @SaCheckPermission("system:ckhw:edit")
    @Log(title = "开票和退税标志修改", businessType = BusinessType.UPDATE)
    public R<?> updateInvoicingAndTaxRefund(@RequestBody PendingDeclarationVo vo) {
        Assert.notNull(vo, "系统异常,请联系技术人员");
        Assert.notNull(vo.getPkId(), "系统异常,请联系技术人员");
        Assert.isTrue(vo.getInvoicingFlag() != null || vo.getTaxRefundFlag() != null, "系统异常,请联系技术人员");
        pendingDeclarationService.updateInvoicingAndTaxRefund(vo);
        return R.ok();
    }

    /**
     * 查询待申报清单
     *
     * @param bo
     * @return
     */
    @PostMapping("/list")
    @SaCheckPermission("system:ckhw:list")
    public TableDataInfo<PendingDeclarationVo> getPendingDeclarationListByPage(@RequestBody PendingDeclarationBo bo) {
        return pendingDeclarationService.selectPendingDeclarationListByPage(bo);
    }

    /**
     * 查询进项发票
     *
     * @param exportInvoiceNo 出口发票编号
     * @param query           查询
     * @return {@link TableDataInfo<ExportImportInvoiceVo>}
     * @author xy
     * @date 2025/05/16 13:53
     */
    @GetMapping("/exportInvoice/{exportInvoiceNo}")
    @SaCheckPermission("system:ckhw:list")
    public TableDataInfo<ExportImportInvoiceVo> getPendingDeclarationByExportInvoice(@PathVariable("exportInvoiceNo") String exportInvoiceNo, PageQuery query) {
        return pendingDeclarationService.selectExportImportInvoiceVo(exportInvoiceNo, query);
    }

    /**
     * 查询出口发票号列表
     */
    @GetMapping("/exportInvoice/list/")
    @SaCheckPermission("system:ckhw:list")
    public TableDataInfo<QueryLabel> queryInvoiceNoList(@RequestParam(value = "keyword", required = false) String keyword, PageQuery query) {
        return pendingDeclarationService.queryInvoiceNoList(keyword, query);
    }

    /**
     * 查询报关单号列表
     */
    @GetMapping("/customsDeclaration/list/")
    @SaCheckPermission("system:ckhw:list")
    public TableDataInfo<QueryLabel> queryCustomsDeclarationList(@RequestParam(value = "keyword", required = false) String keyword, PageQuery query) {
        return pendingDeclarationService.queryCustomsDeclarationList(keyword, query);
    }

    /**
     * 查询公司简称列表
     */
    @GetMapping("/companyShortName/list/")
    @SaCheckPermission("system:ckhw:list")
    public R<?> queryCompanyShortNameList(@RequestParam(value = "keyword", required = false) String keyword) {
        return R.ok(pendingDeclarationService.queryCompanyShortNameList(keyword));
    }

    /**
     * 查询最新的批次号
     */
    @GetMapping("/batch/latest")
    @SaCheckPermission("system:ckhw:list")
    public R<?> getLatestBatchNo(@RequestParam(value = "yearMonth", required = false) String yearMonth) {
        return R.ok(pendingDeclarationService.getLatestBatchNo(yearMonth));
    }

    /**
     * 创建申报批次
     * 调用 sqlserver 函数 返回数据给前端
     */
    @PostMapping("/newBatch")
    @SaCheckPermission("system:ckhw:list")
    @Log(title = "创建申报批次", businessType = BusinessType.INSERT)
    public R<TempDeclarationListVo> createDeclarationBatch(@RequestBody @Validated CreateDeclarationBatchBo bo) {

        return R.ok(pendingDeclarationService.createDeclarationBatch(bo));
    }


    /**
     * 添加到当前批次
     */
    @PostMapping("/addToBatch")
    @SaCheckPermission("system:ckhw:add")
    @Log(title = "添加到当前批次", businessType = BusinessType.INSERT)
    public R<?> addToCurrentBatch(@RequestBody CreateDeclarationBatchBo bo) {
        return R.ok(pendingDeclarationService.addToCurrentBatch(bo));
    }


    /**
     * 查询申报匹配列表
     *
     * @param bo
     * @return
     */
    @PostMapping("/matchList")
    @SaCheckPermission("system:ckhw:list")
    public R<TempDeclarationTblVo> queryDeclarationMatchList(@RequestBody DeclarationMatchListBo bo) {
        return R.ok(pendingDeclarationService.queryDeclarationMatchList(bo));
    }

    /**
     * 删除申报匹配列表
     *
     * @param bo
     * @return
     */
    @DeleteMapping("/remove/matchList")
    @SaCheckPermission("system:ckhw:list")
    public R<?> removeDeclarationMatchList(@RequestBody DeclarationMatchListBo bo) {
        if( (StringUtils.isBlank(bo.getSbpc()) && StringUtils.isBlank(bo.getSbym())) && StringUtils.isEmpty(bo.getExportInvoiceNo()) ){
            return R.fail("参数错误,请传递申报年月批次或者选中对应的出口发票号");
        }
        pendingDeclarationService.removeDeclarationMatchList(bo);
        return R.ok();
    }


    /**
     * 确定保存申报数据
     * 修改申报数据接口
     */
    @PostMapping("/saveBatch")
    @SaCheckPermission("system:ckhw:add")
    @Log(title = "保存或修改申报数据", businessType = BusinessType.INSERT)
    public R<?> saveCurrentBatch(@RequestBody @Parameter @Validated TempDeclarationListVo bo) {
        return R.ok(pendingDeclarationService.saveCurrentBatch(bo));
    }

    /**
     * 正式申报数据接口
     * 修改标志位
     *
     * @param ids 主键id
     * @return
     */
    @PostMapping("/official")
    @Log(title = "正式申报数据接口", businessType = BusinessType.UPDATE)
    @SaCheckPermission("system:ckhw:edit")
    public R<?> officialDeclarationBatch(@RequestBody List<Integer> ids) {
        pendingDeclarationService.officialDeclarationBatch(ids);
        return R.ok();
    }

    /**
     * 撤销申报数据接口
     * 修改标志位
     *
     * @param ids
     * @return
     */
    @PostMapping("/revocation")
    @SaCheckPermission("system:ckhw:remove")
    @Log(title = "撤销申报数据接口", businessType = BusinessType.UPDATE)
    public R<?> revocationDeclarationBatch(@RequestBody List<Integer> ids) {
        pendingDeclarationService.revocationDeclarationBatch(ids);
        return R.ok();
    }

    /**
     * 校验出口发票号
     *
     * @param exportInvoiceNo
     * @return
     */
    @GetMapping("/check/{exportInvoiceNo}")
    @SaCheckPermission("system:ckhw:list")
    public R<?> checkExportInvoiceNo(@PathVariable("exportInvoiceNo") @NotBlank String exportInvoiceNo) {
        pendingDeclarationService.checkExportInvoiceNo(exportInvoiceNo);
        return R.ok();
    }

    /**
     * 导出
     *
     * @param type      类型 1 进项明细、 2 出口明细
     * @param bo
     * @param response  返回表格数据流
     */
    @ApiResponse(
        responseCode = "200",
        description = "Excel 文件流",
        content = @Content(
            mediaType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
            schema = @Schema(type = "string", format = "binary")
        ))
    @PostMapping("/export/{type}")
    @Log(title = "导出", businessType = BusinessType.EXPORT)
    @SaCheckPermission("system:ckhw:export")
    public void exportPendingDeclaration(@PathVariable("type") Integer type, @RequestBody DeclarationMatchListBo bo, HttpServletResponse response) {
        if( (StringUtils.isBlank(bo.getSbpc()) && StringUtils.isBlank(bo.getSbym())) && StringUtils.isEmpty(bo.getExportInvoiceNo()) ){
            throw new ServiceException("参数错误,请传递申报年月批次或者选中对应的出口发票号");
        }
        bo.setPageSize(-1);
        bo.setPageNum(-1);
        TempDeclarationTblVo tempDeclarationTblVo = pendingDeclarationService.queryDeclarationMatchList(bo);
        if(tempDeclarationTblVo==null || tempDeclarationTblVo.getTsCkhwVos()==null){
            throw new ServiceException("数据为空,无法导出!");
        }
        List<TsCkhwVo> tsCkhwVos = tempDeclarationTblVo.getTsCkhwVos().getRows();
        if (CollectionUtils.isEmpty(tsCkhwVos)) {
            throw new ServiceException("申报数据为空!无法导出数据!");
        }
        TsCkhwVo tsCkhwVo = tsCkhwVos.get(0);
        String filenamePrefix = tsCkhwVo.getSbym() + tsCkhwVo.getSbpc() + "_" + tsCkhwVo.getConamejc().trim() + "_";
        // 导出出口货物明细数据
        if (2 == type) {
            String filename = filenamePrefix + "出口货物明细";
            ExcelUtil.exportTemplate(Collections.singletonList(tsCkhwVos), filename, "./template/出口货物明细.xlsx", response);
        }

        // 导出进项明细数据
        if (1 == type) {
            List<TsJxhwVo> tsJxhwVos = tempDeclarationTblVo.getTsJxhwVos().getRows();
            if (CollectionUtils.isEmpty(tsJxhwVos)) {
                throw new ServiceException("进货明细为空!无法导出数据!");
            }
            String filename = filenamePrefix + "进货明细";
            ExcelUtil.exportTemplate(Collections.singletonList(tsJxhwVos), filename, "./template/进货明细.xlsx", response);

        }


    }
}


