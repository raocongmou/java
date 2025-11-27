package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 报表出口单证明细对象 v_stat_invinfodetail
 *
 * @author Xsx
 * @date 2025-07-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("v_stat_invinfodetail")
public class VStatInvinfoDetail extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableField("qyrq")
    private Date qyrq;                      // 起运日期

    @TableField("contractno")
    private String contractno;              // 合同号

    @TableField("invoiceno")
    private String invoiceno;               // 发票号

    @TableField("conamejc")
    private String conamejc;                // 公司简称

    @TableField("confirmno")
    private String confirmno;               // 确认号

    @TableField("coname")
    private String coname;                  // 公司英文名

    @TableField("countrynamee")
    private String countrynamee;            // 国家英文名

    @TableField("pdtcodec")
    private String pdtcodec;                // 产品代码

    @TableField("pdtname")
    private String pdtname;                 // 产品名称

    @TableField("refno3")
    private String refno3;                  // 参考号3

    @TableField("dlvterm")
    private String dlvterm;                 // 交货条款

    @TableField("portshiping")
    private String portshiping;            // 装运港口

    @TableField("portdesignation")
    private String portdesignation;        // 目的港口

    @TableField("currencycode")
    private String currencycode;           // 货币代码

    @TableField("quatity")
    private BigDecimal quatity;             // 数量

    @TableField("unitprice")
    private BigDecimal unitprice;           // 单价

    @TableField("subprice")
    private BigDecimal subprice;           // 小计价格

    @TableField("subpricea")
    private BigDecimal subpricea;           // 小计价格A

    @TableField("shippfee")
    private BigDecimal shippfee;           // 运费

    @TableField("estiminsurfee")
    private BigDecimal estiminsurfee;      // 预估保险费

    @TableField("fob")
    private BigDecimal fob;                // FOB价格

    @TableField("noteqty")
    private String noteqty;                // 备注数量

    @TableField("noteuom")
    private String noteuom;                // 备注单位

    @TableField("amount_sg")
    private BigDecimal amountSg;          // SG金额

    @TableField("amount_sgws")
    private BigDecimal amountSgws;        // SGWS金额

    @TableField("taxamount")
    private BigDecimal taxamount;          // 税额

    @TableField("amount_tax")
    private BigDecimal amountTax;          // 含税金额

    @TableField("atr")
    private BigDecimal atr;                // ATR

    @TableField("dtra")
    private BigDecimal dtra;               // DTRA

    @TableField("amount_yg")
    private BigDecimal amountYg;          // YG金额

    @TableField("latshipdate")
    private Date latshipdate;               // 最后发货日期

    @TableField("ReferenceNo")
    private String referenceNo;             // 参考号

    @TableField("exportDate")
    private Date exportDate;                // 出口日期

    @TableField("employeeid")
    private String employeeid;              // 员工ID

    @TableField("deptid")
    private String deptid;                  // 部门ID

    @TableField("empid")
    private String empid;                   // 员工ID

    @TableField("jobdutyid")
    private String jobdutyid;               // 职务ID

    @TableField("strength")
    private String strength;                // 强度

    @TableField("employeeno")
    private String employeeno;              // 员工编号

    @TableField("deptname")
    private String deptname;                // 部门名称

    @TableField("employeename")
    private String employeename;            // 员工姓名

    @TableField("empname")
    private String empname;                 // 员工姓名

    @TableField("employeename_js")
    private Long employeenameJs;          // 员工姓名JS

    @TableField("exptport")
    private String exptport;                // 出口港口

    @TableField("uom")
    private String uom;                     // 单位

    @TableField("exchrate")
    private BigDecimal exchrate;            // 汇率

    @TableField("invoicemid")
    private String invoicemid;              // 发票明细ID

    @TableField("netweighsum")
    private BigDecimal netweighsum;         // 净重总和

    @TableField("unitpricenetweigh")
    private BigDecimal unitpricenetweigh;   // 单位净重价格

    @TableField("jsname")
    private String jsname;




}
