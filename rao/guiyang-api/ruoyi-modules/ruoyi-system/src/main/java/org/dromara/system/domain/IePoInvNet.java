package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 进项发票对象 ie_po_inv_net
 *
 * @author Xsx
 * @date 2025-02-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_po_inv_net")
public class IePoInvNet extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 1
     */
    @TableId("pkId")
    private Long pkId;

    /**
     * 1
     */
    @TableField("poInvoiceNo")
    private String poInvoiceNo;

    /**
     * 1
     */
    @TableField("poInvoiceCode")
    private String poInvoiceCode;

    /**
     * 1
     */
    @TableField("poInvoiceDate")
    private Date poInvoiceDate;

    /**
     * 1
     */
    @TableField("buyerName")
    private String buyerName;

    /**
     * 1
     */
    @TableField("buyerTaxNo")
    private String buyerTaxNo;

    /**
     * 1
     */
    @TableField("buyerAddress")
    private String buyerAddress;

    /**
     * 1
     */
    @TableField("buyerBank")
    private String buyerBank;

    /**
     * 1
     */
    @TableField("salerName")
    private String salerName;

    /**
     * 1
     */
    @TableField("salerTaxNo")
    private String salerTaxNo;

    /**
     * 1
     */
    @TableField("salerAddress")
    private String salerAddress;

    /**
     * 1
     */
    @TableField("salerBank")
    private String salerBank;

    /**
     * 1
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 1
     */
    @TableField("amountTax")
    private BigDecimal amountTax;

    /**
     * 1
     */
    @TableField("amountDx")
    private String amountDx;

    /**
     * 1
     */
    @TableField("remark")
    private String remark;

    /**
     * 1
     */
    @TableField("orgCoNo")
    private String orgCoNo;

    /**
     * 1
     */
    @TableField("orgNo")
    private String orgNo;

    /**
     * 1
     */
    @TableField("employeeNo")
    private String employeeNo;

    /**
     * 1
     */
    @TableField("empNo")
    private String empNo;

    /**
     * 1
     */
    @TableField("rl_datetime")
    private Date rlDatetime;

    /**
     * 1
     */
    @TableField("rl_type")
    private String rlType;

    /**
     * 1
     */
    @TableField("salerName1")
    private String salerName1;

    /**
     * 1
     */
    @TableField("saler_vendorNo")
    private String salerVendorNo;

    /**
     * 1
     */
    @TableField("rz_flag")
    private Long rzFlag;

    /**
     * 1
     */
    @TableField("rz_user")
    private String rzUser;

    /**
     * 1
     */
    @TableField("rz_time")
    private Date rzTime;

    /**
     * 1
     */
    @TableField("rz_remark")
    private String rzRemark;

    /**
     * 1
     */
    @TableField("rz_type")
    private String rzType;

    /**
     * 1
     */
    @TableField("rz_belongTime")
    private String rzBelongTime;

    /**
     * 1
     */
    @TableField("failureCode")
    private String failureCode;

    /**
     * 1
     */
    @TableField("failureReason")
    private String failureReason;

    /**
     * 1
     */
    @TableField("flag_used")
    private String flagUsed;

    /**
     * 1
     */
    @TableField("flag_convert")
    private String flagConvert;

    /**
     * 1
     */
    @TableField("flag_ly")
    private String flagLy;

    /**
     * 1
     */
    @TableField("flag_zeroRate")
    private String flagZeroRate;

    /**
     * 1
     */
    @TableField("flag_check")
    private String flagCheck;

    /**
     * 1
     */
    @TableField("flag_hl")
    private String flagHl;

    /**
     * 1
     */
    @TableField("flag_receive")
    private String flagReceive;

    /**
     * 1
     */
    @TableField("amt_ws_gx")
    private BigDecimal amtWsGx;

    /**
     * 1
     */
    @TableField("amt_se_gx")
    private BigDecimal amtSeGx;

    /**
     * 1
     */
    @TableField("qty_sum")
    private Long qtySum;

    /**
     * 1
     */
    @TableField("qty_sum_gx")
    private Long qtySumGx;

    /**
     * 1
     */
    @TableField("distributeNo")
    private String distributeNo;

    /**
     * 1
     */
    @TableField("refNo")
    private String refNo;

    /**
     * 1
     */
    @TableField("poInvType")
    private String poInvType;

    /**
     * 1
     */
    @TableField("refNo1")
    private String refNo1;

    /**
     * 1
     */
    @TableField("batchNo")
    private String batchNo;

    /**
     * 1
     */
    @TableField("voucherNo")
    private String voucherNo;

    /**
     * 1
     */
    @TableField("flag_voucher")
    private String flagVoucher;

    /**
     * 1
     */
    @TableField("refNo2")
    private String refNo2;

    /**
     * 1
     */
    @TableField("rlType_flag")
    private Long rlTypeFlag;

    /**
     * 1
     */
    @TableField("pdtName_all")
    private String pdtNameAll;

    /**
     * 1
     */
    @TableField("commonType")
    private String commonType;

    /**
     * 1
     */
    @TableField("flag_hc")
    private Long flagHc;

    /**
     * 1
     */
    @TableField("erpInvClass")
    private String erpInvClass;

    /**
     * 1
     */
    @TableField("erpInvType")
    private String erpInvType;

    /**
     * 1
     */
    @TableField("erpInvPay")
    private Long erpInvPay;

    /**
     * 1
     */
    @TableField("salerTaxNo1")
    private String salerTaxNo1;


}
