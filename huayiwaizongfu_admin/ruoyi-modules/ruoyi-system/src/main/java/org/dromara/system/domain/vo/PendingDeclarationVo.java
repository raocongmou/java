package org.dromara.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 待申报清单对象，包含申报相关信息。
 */
@Data
@Schema
public class PendingDeclarationVo  implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    @NotNull
    private Long pkId;

    /**
     * 申报标志
     */
    private Integer sbFlag;

    /**
     * 公司简称
     */
    private String companyShortName;

    /**
     * 出口发票号
     */
    private String exportInvoiceNo;

    /**
     * 出口日期
     */
    private String exportDate;

    /**
     * 报关单号
     */
    private String customsDeclaration;

    /**
     * 项号
     */
    private String gNo;

    /**
     * 品名
     */
    private String gName;

    /**
     * 海关编码
     */
    private String customsCode;

    /**
     * 单位
     */
    private String unit;

    /**
     * 数量
     */
    private BigDecimal quantity;

    /**
     * 法定单位
     */
    private String legalUnit;

    /**
     * 法定数量
     */
    private BigDecimal legalQuantity;

    /**
     * 第二单位
     */
    private String secondaryUnit;

    /**
     * 第二数量
     */
    private BigDecimal secondaryQuantity;

    /**
     * 美元离岸价
     */
    private BigDecimal usdOffshorePrice;

    /**
     * 开票标志
     */
    private Integer invoicingFlag;

    /**
     * 退税标志
     */
    private Integer taxRefundFlag;

    /**
     * 进项核销标志 (0 未核销 1 部分核销 2 全部核销)
     */
    private Integer inputVerifiFlag;

    /**
     * 进项认证标志
     */
    private Integer inputCertFlag;


    /**
     * 进项单位
     */
    private String inputUnit;

    /**
     * 进项数量
     */
    private BigDecimal inputQuantity;

    /**
     * 退税代码
     */
    private String taxCode;

    /**
     * 征税率
     */
    private BigDecimal taxRate;

    /**
     * 退税率
     */
    private BigDecimal refundRate;

    /**
     * 退税品名
     */
    private String taxItemName;
}
