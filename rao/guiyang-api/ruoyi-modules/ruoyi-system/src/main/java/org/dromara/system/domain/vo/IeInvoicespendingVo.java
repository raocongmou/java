package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeInvoicespending;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 单证受理主表视图对象 IE_INVOICESpending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoicespending.class)
public class IeInvoicespendingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InvoiceDate")
    private Date InvoiceDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OrderId")
    private Long OrderId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ContractNo")
    private String ContractNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OrderNo")
    private String OrderNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OrderTypNo")
    private String OrderTypNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OrderType")
    private String OrderType;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PrmyScny")
    private String PrmyScny;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CustomerNo")
    private String CustomerNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CustomerID")
    private String CustomerID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CreditNo")
    private String CreditNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("BANK")
    private String BANK;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("NegoBank")
    private String NegoBank;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("EXPDATE")
    private Date EXPDATE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("IssueDate")
    private Date IssueDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CountryCode")
    private String CountryCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CountryNameC")
    private String CountryNameC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CountryNameE")
    private String CountryNameE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CoNameE")
    private String CoNameE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ReferenceNo")
    private String ReferenceNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExchRate")
    private BigDecimal ExchRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DLVTerm")
    private String DLVTerm;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PayTerm")
    private String PayTerm;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("expectDays")
    private String expectDays;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("LatShipDate")
    private Date LatShipDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DlvPort")
    private String DlvPort;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PortShiping")
    private String PortShiping;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PortShipCode")
    private String PortShipCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PortDesignation")
    private String PortDesignation;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Exptport")
    private String Exptport;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExptportCode")
    private String ExptportCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DeliverPlace")
    private String DeliverPlace;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PdtResource")
    private String PdtResource;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ResourceCode")
    private String ResourceCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Transshipport")
    private String Transshipport;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SHIP_VIA")
    private String shipVia;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ShipViaCode")
    private String ShipViaCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TrnsMthd")
    private String TrnsMthd;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TRANSHIPMENT")
    private String TRANSHIPMENT;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PARTIALSHIPMENT")
    private String PARTIALSHIPMENT;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ShipMark")
    private String ShipMark;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ContainComm")
    private String ContainComm;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("COMMISION1")
    private BigDecimal COMMISION1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("COMMAMOUNT1")
    private BigDecimal COMMAMOUNT1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CMMSNSIGN1")
    private String CMMSNSIGN1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("COMMISION2")
    private BigDecimal COMMISION2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("COMMAMOUNT2")
    private BigDecimal COMMAMOUNT2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CMMSNSIGN2")
    private String CMMSNSIGN2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CMMSMAN1")
    private String CMMSMAN1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CMMSMAN2")
    private String CMMSMAN2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DiscountRate")
    private BigDecimal DiscountRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DISCOUNT1")
    private BigDecimal DISCOUNT1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TotalAmountW")
    private String TotalAmountW;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("STATUS")
    private String STATUS;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("MANAGNO")
    private Long MANAGNO;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("MANAGDATE")
    private Date MANAGDATE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("AUDITSTATU")
    private String AUDITSTATU;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("GroupID")
    private Long GroupID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CONTRLA")
    private String CONTRLA;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CONTRLB")
    private String CONTRLB;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("EMPID")
    private Long EMPID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("JHDATE1")
    private Date JHDATE1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("JHDATE2")
    private Date JHDATE2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UserCommit")
    private String UserCommit;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Otherfee")
    private BigDecimal Otherfee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TitleName")
    private String TitleName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("RefNoTitle")
    private String RefNoTitle;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("settleFlag")
    private String settleFlag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Contrlc")
    private String Contrlc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("RefNoTitle2")
    private String RefNoTitle2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("RefNoTitle3")
    private String RefNoTitle3;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Conform")
    private String Conform;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Conformdate")
    private Date Conformdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Controld")
    private String Controld;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DiscComm")
    private String DiscComm;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExpNoticSId")
    private Long ExpNoticSId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Invoiceno1")
    private String Invoiceno1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExpNoticNo")
    private String ExpNoticNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Recamount")
    private BigDecimal Recamount;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Commodity")
    private String Commodity;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Pingzz")
    private String Pingzz;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Pingzh")
    private Long Pingzh;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Acctmon")
    private String Acctmon;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Control10")
    private String Control10;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SpecialInvoceno")
    private String SpecialInvoceno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InvoiceType")
    private Long InvoiceType;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("NegotiationFlag")
    private String NegotiationFlag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("AgentType")
    private String AgentType;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("continfoid")
    private Long continfoid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("isInvTakeOver")
    private Long isInvTakeOver;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InvTakeOverDate")
    private Date InvTakeOverDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InvTakeOverMan")
    private Long InvTakeOverMan;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("isFinTakeOver")
    private Long isFinTakeOver;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("FinTakeOverDate")
    private Date FinTakeOverDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("FinTakeOverMan")
    private Long FinTakeOverMan;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("invsid")
    private Long invsid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("teamid")
    private Long teamid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("matchflag")
    private Long matchflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("source_objectno")
    private String sourceObjectno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("source_objno")
    private String sourceObjno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("webid")
    private Long webid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("webno")
    private String webno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("workdayflag")
    private Long workdayflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("agentflag")
    private Long agentflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("agentid")
    private Long agentid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("shipdate")
    private Date shipdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("despPortCode")
    private String despPortCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("destination_port_name")
    private String destinationPortName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("flag1")
    private Long flag1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("flag2")
    private Long flag2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("flag3")
    private Long flag3;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("flag4")
    private Long flag4;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("flag5")
    private Long flag5;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("flag6")
    private Long flag6;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("refno1")
    private String refno1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("refno2")
    private String refno2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("refno3")
    private String refno3;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ecomname")
    private String ecomname;

    /**
     * 外部用户在mysql中fa_admin的主键id
     */
    @ExcelProperty(value = "外部用户在mysql中fa_admin的主键id")
    @JsonProperty("admin_id")
    private Long adminId;

    /**
     * 外部用户名称
     */
    @ExcelProperty(value = "外部用户名称")
    @JsonProperty("admin_name")
    private String adminName;

    /**
     * 外部用户昵称
     */
    @ExcelProperty(value = "外部用户昵称")
    @JsonProperty("admin_nickname")
    private String adminNickname;

    /**
     * 流水号
     */
    @ExcelProperty(value = "流水号")
    @JsonProperty("liushuihao")
    private String liushuihao;

    /**
     * 受理状态 N 未受理 Y 已受理  E 受理完成
     */
    @ExcelProperty(value = "受理状态 N 未受理 Y 已受理  E 受理完成")
    @JsonProperty("shouliStatus")
    private String shouliStatus;

    /**
     * 受理日期
     */
    @ExcelProperty(value = "受理日期")
    @JsonProperty("shouliDate")
    private Date shouliDate;

    /**
     * 提交状态 N 未提交 Y 已提交
     */
    @ExcelProperty(value = "提交状态 N 未提交 Y 已提交")
    @JsonProperty("tijiaoStatus")
    private String tijiaoStatus;

    /**
     * 提交日期
     */
    @ExcelProperty(value = "提交日期")
    @JsonProperty("tijiaoDate")
    private Date tijiaoDate;



    /**
     * 退回不予受理原因
     */
    @ExcelProperty(value = "退回不予受理原因")
    @JsonProperty("denymsg1")
    private String denymsg1;

    /**
     * 不予受理原因
     */
    @ExcelProperty(value = "不予受理原因")
    @JsonProperty("denymsg2")
    private String denymsg2;

    @ExcelProperty(value = "制单人")
    @JsonProperty("empname")
    private String EMPName;


    @JsonProperty("deptname")
    private String deptname;

    @JsonProperty("EmployeeName")
    private String EmployeeName;



}
