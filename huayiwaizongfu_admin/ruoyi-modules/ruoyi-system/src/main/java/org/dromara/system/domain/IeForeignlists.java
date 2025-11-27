package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 *
 * @TableName IE_ForeignListS
 *
 */
@TableName(value ="IE_ForeignListS")
@Data
public class IeForeignlists implements Serializable {
    /**
     *
     */
    @TableId(value = "FrgnARCNo")
    private String frgnarcno;

    /**
     *
     */
    @TableField(value = "InvoiceNo")
    private String invoiceno;

    /**
     *
     */
    @TableField(value = "OrdersId")
    private Integer ordersid;

    /**
     *
     */
    @TableField(value = "Amount1")
    private BigDecimal amount1;

    /**
     *
     */
    @TableField(value = "Getdate")
    private Date getdate;

    /**
     *
     */
    @TableField(value = "Userdate")
    private Date userdate;

    /**
     *
     */
    @TableField(value = "Manager")
    private Integer manager;

    /**
     *
     */
    @TableField(value = "ARCmanager")
    private Integer arcmanager;

    /**
     *
     */
    @TableField(value = "Deptid")
    private Integer deptid;

    /**
     *
     */
    @TableField(value = "Groupid")
    private Integer groupid;

    /**
     *
     */
    @TableField(value = "Employeeid")
    private Integer employeeid;

    /**
     *
     */
    @TableField(value = "Comfirm")
    private String comfirm;

    /**
     *
     */
    @TableField(value = "Status")
    private String status;

    /**
     *
     */
    @TableField(value = "remark")
    private String remark;

    /**
     *
     */
    @TableField(value = "Controla")
    private String controla;

    /**
     *
     */
    @TableField(value = "Controlb")
    private String controlb;

    /**
     *
     */
    @TableField(value = "Overduedate")
    private Date overduedate;

    /**
     *
     */
    @TableField(value = "FrgnType")
    private String frgntype;

    /**
     *
     */
    @TableField(value = "FrgnCFM")
    private Integer frgncfm;

    /**
     *
     */
    @TableField(value = "Collflag")
    private String collflag;

    /**
     *
     */
    @TableField(value = "FGID")
    private Integer fgid;

    /**
     *
     */
    @TableField(value = "Exptport")
    private String exptport;

    /**
     *
     */
    @TableField(value = "CurrencyCode")
    private String currencycode;

    /**
     *
     */
    @TableField(value = "ExchRate")
    private BigDecimal exchrate;

    /**
     *
     */
    @TableField(value = "StateAmount")
    private BigDecimal stateamount;

    /**
     *
     */
    @TableField(value = "Retractdate")
    private Date retractdate;

    /**
     *
     */
    @TableField(value = "OverdueDay")
    private Integer overdueday;

    /**
     *
     */
    @TableField(value = "refno1")
    private String refno1;

    /**
     *
     */
    @TableField(value = "refno")
    private String refno;

    /**
     *
     */
    @TableField(value = "CustomNo")
    private String customno;

    /**
     *
     */
    @TableField(value = "Conamejc")
    private String conamejc;

    /**
     *
     */
    @TableField(value = "syd")
    private String syd;

    /**
     *
     */
    @TableField(value = "hzbdate")
    private Date hzbdate;

    /**
     *
     */
    @TableField(value = "otherdate")
    private Date otherdate;

    /**
     *
     */
    @TableField(value = "otherdec")
    private BigDecimal otherdec;

    /**
     *
     */
    @TableField(value = "otherstring1")
    private String otherstring1;

    /**
     *
     */
    @TableField(value = "otherstring2")
    private String otherstring2;

    /**
     *
     */
    @TableField(value = "otherstring3")
    private String otherstring3;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
