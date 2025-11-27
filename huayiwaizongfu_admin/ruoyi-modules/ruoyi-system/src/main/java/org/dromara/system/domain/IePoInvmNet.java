package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@DS("sqlserverdb")
@TableName("ie_po_inv_m_net")
public class IePoInvmNet {
    @TableField("pkId")
    private Long pkId;
    @TableField("poInvoiceNo")
    private String poInvoiceNo;
    @TableField("poInvoiceCode")
    private String poInvoiceCode;
    @TableField("detailNo")
    private int detailNo;
    @TableField("pdtName")
    private String pdtName;
    @TableField("pdtName_all")
    private String pdtName_all;
    @TableField("spec")
    private String spec;
    @TableField("unit")
    private String unit;
    @TableField("qty")
    private BigDecimal qty;
    @TableField("unitPrice")
    private BigDecimal unitPrice;
    @TableField("detailAmount")
    private BigDecimal detailAmount;
    @TableField("taxRate")
    private BigDecimal taxRate;
    @TableField("taxAmount")
    private BigDecimal taxAmount;
    @TableField("qty_gx")
    private BigDecimal qtyGx;
    @TableField("unit1")
    private String unit1;
    @TableField("qty1")
    private BigDecimal qty1;
    @TableField("distributeNo")
    private String distributeNo;
    @TableField("orgCoNo")
    private String orgCoNo;
}
