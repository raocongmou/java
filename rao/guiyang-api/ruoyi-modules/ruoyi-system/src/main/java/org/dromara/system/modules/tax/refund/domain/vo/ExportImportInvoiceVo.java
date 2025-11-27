package org.dromara.system.modules.tax.refund.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 出口进项发票对象，包含发票相关信息。
 */
@Data
@Schema
@ApiResponse(description = "出口进项发票对象")
public class    ExportImportInvoiceVo implements Serializable {
    /**
     * 出口发票号
     */
    private String exportInvoice;

    /**
     * 关单项号
     */
    private String gNo;

    /**
     * 认证
     */
    private String rzFlag;

    /**
     * 发票代码
     */
    private String invoiceCode;

    /**
     * 发票号码
     */
    private String invoiceNo;

    /**
     * 发票项号
     */
    private String invoiceItemNo;

    /**
     * 品名
     */
    private String itemName;

    /**
     * 单位
     */
    private String unit;

    /**
     * 数量
     */
    private BigDecimal quantity;

    /**
     * 增值税率
     */
    private BigDecimal vatRate;

    /**
     * 计税金额
     */
    private BigDecimal taxableAmount;

    /**
     * 税额
     */
    private BigDecimal seaAmount;

    /**
     * 发票日期
     */
    private String invoiceDate;

    /**
     * 供货商
     */
    private String supplier;
}
