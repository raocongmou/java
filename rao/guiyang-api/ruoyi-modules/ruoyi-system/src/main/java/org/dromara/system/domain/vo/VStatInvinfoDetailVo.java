package org.dromara.system.domain.vo;

import org.dromara.system.domain.VStatInvinfoDetail;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 报表出口单证明细视图对象 v_stat_invinfodetail
 *
 * @author Xsx
 * @date 2025-07-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = VStatInvinfoDetail.class)
public class VStatInvinfoDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Date qyrq;                      // 起运日期
    private String contractno;              // 合同号
    private String invoiceno;               // 发票号
    private String conamejc;                // 公司简称
    private String confirmno;               // 确认号
    private String coname;                  // 公司英文名
    private String countrynamee;            // 国家英文名
    private String pdtcodec;                // 产品代码
    private String pdtname;                 // 产品名称
    private String refno3;                  // 参考号3
    private String dlvterm;                 // 交货条款
    private String portshiping;            // 装运港口
    private String portdesignation;        // 目的港口
    private String currencycode;           // 货币代码
    private BigDecimal quatity;             // 数量
    private BigDecimal unitprice;           // 单价
    private BigDecimal subprice;           // 小计价格
    private BigDecimal subpricea;           // 小计价格A
    private BigDecimal shippfee;           // 运费
    private BigDecimal estiminsurfee;      // 预估保险费
    private BigDecimal fob;                // FOB价格
    private String noteqty;                // 备注数量
    private String noteuom;                // 备注单位
    @JsonProperty("amountSg")
    private BigDecimal amountSg;          // SG金额
    @JsonProperty("amountSgws")
    private BigDecimal amountSgws;        // SGWS金额
    private BigDecimal taxamount;          // 税额
    @JsonProperty("amountTax")
    private BigDecimal amountTax;          // 含税金额
    private BigDecimal atr;                // ATR
    private BigDecimal dtra;               // DTRA
    @JsonProperty("amountYg")
    private BigDecimal amountYg;          // YG金额
    private Date latshipdate;               // 最后发货日期
    private String referenceNo;             // 参考号
    private String refranceNo;//报关单号
    private Date exportDate;                // 出口日期
    private String employeeid;              // 员工ID
    private String deptid;                  // 部门ID
    private String empid;                   // 员工ID
    private String jobdutyid;               // 职务ID
    private String strength;                // 强度
    private String employeeno;              // 员工编号
    private String deptname;                // 部门名称
    private String employeename;            // 员工姓名
    private String empname;                 // 员工姓名
    @JsonProperty("employeenameJs")
    private Long employeenameJs;          // 员工姓名JS
    private String jsname;          // 员工姓名JS
    private String exptport;                // 出口港口
    private String uom;                     // 单位
    private BigDecimal exchrate;            // 汇率
    private String invoicemid;              // 发票明细ID
    private BigDecimal netweighsum;         // 净重总和
    private BigDecimal unitpricenetweigh;   // 单位净重价格

    private String dalei;


}
