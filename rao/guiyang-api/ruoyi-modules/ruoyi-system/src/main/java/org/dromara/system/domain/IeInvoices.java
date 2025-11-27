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
 * 出口单证制作对象 IE_INVOICES
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_INVOICES")
public class IeInvoices extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 发票号
     */
    @TableField("InvoiceNo")
    private String InvoiceNo;

    /**
     * 单据类型
     */
    @TableField("ObjectNo")
    private String ObjectNo;

    /**
     * 制作日期
     */
    @TableField("InvoiceDate")
    private Date InvoiceDate;

    /**
     * 出口合同号
     */
    @TableField("ContractNo")
    private String ContractNo;

    /**
     * 委托方级别
     */
    @TableField("CustomerID")
    private String CustomerID;

    /**
     * 信用证号
     */
    @TableField("CreditNo")
    private String CreditNo;

    /**
     * 开证银行
     */
    @TableField("BANK")
    private String BANK;

    /**
     * 议付银行
     */
    @TableField("NegoBank")
    private String NegoBank;

    /**
     * 有效期
     */
    @TableField("EXPDATE")
    private Date EXPDATE;

    /**
     * 提单日期
     */
    @TableField("IssueDate")
    private Date IssueDate;

    /**
     * 运抵国/地区编码
     */
    @TableField("CountryCode")
    private String CountryCode;

    /**
     * 运抵国/地区
     */
    @TableField("CountryNameC")
    private String CountryNameC;

    /**
     * 贸易国(地区)
     */
    @TableField("CountryNameE")
    private String CountryNameE;

    /**
     * 公司名
     */
    @TableField("CoNameE")
    private String CoNameE;

    /**
     * 相关单据号
     */
    @TableField("ReferenceNo")
    private String ReferenceNo;

    /**
     * 发票币种
     */
    @TableField("CurrencyCode")
    private String CurrencyCode;

    /**
     * 汇率
     */
    @TableField("ExchRate")
    private BigDecimal ExchRate;

    /**
     * 价格条款
     */
    @TableField("DLVTerm")
    private String DLVTerm;

    /**
     * 付款方式
     */
    @TableField("PayTerm")
    private String PayTerm;

    /**
     * 付款期限
     */
    @TableField("expectDays")
    private String expectDays;

    /**
     * 截止船运期
     */
    @TableField("LatShipDate")
    private Date LatShipDate;

    /**
     * 价格条款港口
     */
    @TableField("DlvPort")
    private String DlvPort;

    /**
     * 装运港
     */
    @TableField("PortShiping")
    private String PortShiping;

    /**
     * 装运港口岸代码
     */
    @TableField("PortShipCode")
    private String PortShipCode;

    /**
     * 到达港
     */
    @TableField("PortDesignation")
    private String PortDesignation;

    /**
     * 出口口岸
     */
    @TableField("Exptport")
    private String Exptport;

    /**
     * 出口口岸代码
     */
    @TableField("ExptportCode")
    private String ExptportCode;

    /**
     * 目的地
     */
    @TableField("DeliverPlace")
    private String DeliverPlace;

    /**
     * 货源地
     */
    @TableField("PdtResource")
    private String PdtResource;

    /**
     * 货源地口岸代码
     */
    @TableField("ResourceCode")
    private String ResourceCode;

    /**
     * 转运港
     */
    @TableField("Transshipport")
    private String Transshipport;

    /**
     * 运输方式
     */
    @TableField("SHIP_VIA")
    private String shipVia;

    /**
     * 转运标识
     */
    @TableField("TRANSHIPMENT")
    private String TRANSHIPMENT;

    /**
     * 分运标识
     */
    @TableField("PARTIALSHIPMENT")
    private String PARTIALSHIPMENT;

    /**
     * 唛头信息
     */
    @TableField("ShipMark")
    private String ShipMark;

    /**
     * 新上行
     */
    @TableField("CMMSNSIGN2")
    private String CMMSNSIGN2;
    /**
     * 预警信息
     */
    @TableField("CMMSNSIGN1")
    private String CMMSNSIGN1;



    /**
     * 发票金额
     */
    @TableField("TotalPrice")
    private Double TotalPrice;

    /**
     * 美元金额
     */
    @TableField("TotalPriceA")
    private Double TotalPriceA;

    @TableField("TotalAmountW")
    private String TotalAmountW;

    /**
     * 执行状态
     */
    @TableField("STATUS")
    private String STATUS;

    /**
     * 审批状态
     */
    @TableField("AUDITSTATU")
    private String AUDITSTATU;

    /**
     * 客户
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     * 绩效新客户前三
     */
    @TableField("GroupID")
    private String GroupID;

    /**
     * 部门
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     * 制单方式
     */
    @TableField("CONTRLA")
    private String CONTRLA;

    @TableField("Contrlc")
    private String Contrlc;

    /**
     * 制单人
     */
    @TableField("EMPID")
    private Long EMPID;

    /**
     * 预计收汇日期
     */
    @TableField("JHDATE1")
    private Date JHDATE1;

    /**
     * 备忘录
     */
    @TableField("UserCommit")
    private String UserCommit;

    /**
     * 国内其他费用(rmb)
     */
    @TableField("Otherfee")
    private BigDecimal Otherfee;

    /**
     * 题头
     */
    @TableField("TitleName")
    private String TitleName;

    /**
     * 押汇天数
     */
    @TableField("RefNoTitle")
    private String RefNoTitle;

    /**
     * 自理报关
     */
    @TableField("RefNoTitle2")
    private String RefNoTitle2;

    /**
     * 贸易国(地区)
     */
    @TableField("DiscComm")
    private String DiscComm;

    /**
     * 物流服务
     */
    @TableField("ExpNoticSId")
    private String ExpNoticSId;

    /**
     * 发票号(打印用)
     */
    @TableField("Invoiceno1")
    private String Invoiceno1;

    /**
     * 已收汇金额
     */
    @TableField("Recamount")
    private BigDecimal Recamount;

    /**
     * 专用发票号
     */
    @TableField("SpecialInvoceno")
    private String SpecialInvoceno;

    /**
     * 发票类型
     */
    @TableField("InvoiceType")
    private String InvoiceType;

    /**
     * 押汇
     */
    @TableField("NegotiationFlag")
    private String NegotiationFlag;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 预录入单单证已交接
     */
    @TableField("isInvTakeOver")
    private String isInvTakeOver;

    /**
     * 预录入单日期
     */
    @TableField("InvTakeOverDate")
    private Date InvTakeOverDate;

    /**
     * 接收人
     */
    @TableField("InvTakeOverMan")
    private Long InvTakeOverMan;

    /**
     * 退单单证交接
     */
    @TableField("isFinTakeOver")
    private String isFinTakeOver;

    /**
     * 退单单证日期
     */
    @TableField("FinTakeOverDate")
    private Date FinTakeOverDate;

    /**
     * 接收人
     */
    @TableField("FinTakeOverMan")
    private Long FinTakeOverMan;

    /**
     * 发票主键
     */
    @TableId(value = "invsid",type = IdType.AUTO)
    private Long invsid;

    /**
     * 所属团队
     */
    @TableField("teamid")
    private Integer teamid;

    /**
     * 关单匹配
     */
    @TableField("matchflag")
    private String matchflag;

    @TableField("OrderType")
    private String OrderType;

    @TableField("PrmyScny")
    private String PrmyScny;

    @TableField("ContainComm")
    private String ContainComm;

    @TableField("COMMAMOUNT1")
    private BigDecimal COMMAMOUNT1;


    @TableField("COMMAMOUNT2")
    private BigDecimal COMMAMOUNT2;

    @TableField("Controld")
    private String Controld;

    @TableField("AgentType")
    private String AgentType;

    @TableField("CONTRLB")
    private String CONTRLB;

    @TableField("settleFlag")
    private String settleFlag;

    /**
     * 非工作日制单
     */
    @TableField("workdayflag")
    private Long workdayflag;

    /**
     * 代班
     */
    @TableField("agentflag")
    private String agentflag;

    /**
     * 代班人
     */
    @TableField("agentid")
    private Long agentid;

    /**
     * 交单时间
     */
    @TableField("shipdate")
    private Date shipdate;

    /**
     * 指运港
     */
    @TableField("destination_port_name")
    private String destinationPortName;

    /**
     * 费用结清
     */
    @TableField("flag1")
    private String flag1;

    /**
     * 外综申报
     */
    @TableField("flag2")
    private String flag2;

    /**
     * 电商平台
     */
    @TableField("ecomname")
    private String ecomname;
    /**
     * 交单BP号
     */
    @TableField("OrderNo")
    private String OrderNo;

    @TableField("OrderTypNo")
    private String OrderTypNo;

    @TableField("continfoid")
    private Long continfoid;
    /**
     * 押汇天数
     */
    @TableField("RefNoTitle3")
    private String RefNoTitle3;


    @TableField("ispending")
    private Integer ispending;


    private String tenantId;

}
