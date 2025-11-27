package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 出口信用证对象 IE_LCDoc
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_LCDoc")
public class IeLcdoc extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "CreditNo", type = IdType.INPUT)
    private String creditNo;

    /**
     *
     */
    @TableField("NoticeNo")
    private String noticeNo;

    /**
     *
     */
    @TableField("Custno")
    private String custno;

    /**
     *
     */
    @TableField("Conamee")
    private String conamee;

    /**
     *
     */
    @TableField("IssueDate")
    private Date issueDate;

    /**
     *
     */
    @TableField("Expdate")
    private Date expdate;

    /**
     *
     */
    @TableField("Expadd")
    private String expadd;

    /**
     *
     */
    @TableField("IssuingBank")
    private String issuingBank;

    /**
     *
     */
    @TableField("NegoBank")
    private String negoBank;

    /**
     *
     */
    @TableField("LastShipDate")
    private Date lastShipDate;

    /**
     *
     */
    @TableField("recievedate")
    private Date recievedate;

    /**
     *
     */
    @TableField("Getdate")
    private Date getdate;

    /**
     *
     */
    @TableField("remark")
    private String remark;

    /**
     *
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     *
     */
    @TableField("groupid")
    private Long groupid;

    /**
     *
     */
    @TableField("Deptid")
    private Long deptid;

    /**
     *
     */
    @TableField("EmpId")
    private Long empId;

    /**
     *
     */
    @TableField("StatusFlag")
    private String statusFlag;

    /**
     *
     */
    @TableField("Senddate")
    private Date senddate;

    /**
     *
     */
    @TableField("CurrencyCode")
    private String currencyCode;

    /**
     *
     */
    @TableField("LCAmount")
    private BigDecimal lCAmount;

    /**
     *
     */
    @TableField("auditstaus")
    private String auditstaus;

    /**
     *
     */
    @TableField("auditor")
    private Long auditor;

    /**
     *
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     *
     */
    @TableField("OrdersId")
    private Long ordersId;

    /**
     *
     */
    @TableField("Contrala")
    private String contrala;

    /**
     *
     */
    @TableField("RefNo")
    private String refNo;

    /**
     *
     */
    @TableField("PortDes")
    private String portDes;

    /**
     *
     */
    @TableField("Pdtname")
    private String pdtname;

    /**
     *
     */
    @TableField("InvoiceNo")
    private String invoiceNo;

    /**
     *
     */
    @TableField("BillType")
    private String billType;

    /**
     *
     */
    @TableField("Conamejc")
    private String conamejc;

    /**
     *
     */
    @TableField("BankNo")
    private String bankNo;

    /**
     *
     */
    @TableField("IssuingAddr")
    private String issuingAddr;

    /**
     *
     */
    @TableField("Applicant")
    private String applicant;

    /**
     *
     */
    @TableField("ExpectDays")
    private String expectDays;

    /**
     *
     */
    @TableField("Shortage")
    private String shortage;

    /**
     *
     */
    @TableField("DocDes")
    private String docDes;

    /**
     *
     */
    @TableField("ModifiedDes")
    private String modifiedDes;

    /**
     *
     */
    @TableField("SendTimes")
    private Long sendTimes;

    /**
     *
     */
    @TableField("NotifyFee")
    private String notifyFee;

    /**
     *
     */
    @TableField("SpecialItem")
    private String specialItem;

    /**
     *
     */
    @TableField("lyempid")
    private Long lyempid;

    /**
     *
     */
    @TableField("lydeptno")
    private String lydeptno;

    /**
     *
     */
    @TableField("lydatetime")
    private Date lydatetime;

    /**
     *
     */
    @TableField("orderno")
    private String orderno;

}
