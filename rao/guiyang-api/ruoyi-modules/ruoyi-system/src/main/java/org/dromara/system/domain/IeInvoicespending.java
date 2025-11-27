package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 单证受理主表对象 IE_INVOICESpending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_INVOICESpending")
public class IeInvoicespending extends MyBaseEntity{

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
     *
     */
    @TableField("OrderId")
    private Long OrderId;

    /**
     * 出口合同号
     */
    @TableField("ContractNo")
    private String ContractNo;

    /**
     * 交单BP号
     */
    @TableField("OrderNo")
    private String OrderNo;

    /**
     *
     */
    @TableField("OrderTypNo")
    private String OrderTypNo;

    /**
     *
     */
    @TableField("OrderType")
    private String OrderType;

    /**
     *
     */
    @TableField("PrmyScny")
    private String PrmyScny;

    /**
     *
     */
    @TableField("CustomerNo")
    private String CustomerNo;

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
     *
     */
    @TableField("ShipViaCode")
    private String ShipViaCode;

    /**
     *
     */
    @TableField("TrnsMthd")
    private String TrnsMthd;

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
     *
     */
    @TableField("ContainComm")
    private String ContainComm;

    /**
     *
     */
    @TableField("COMMISION1")
    private BigDecimal COMMISION1;

    /**
     *
     */
    @TableField("COMMAMOUNT1")
    private BigDecimal COMMAMOUNT1;

    /**
     * 预警信息
     */
    @TableField("CMMSNSIGN1")
    private String CMMSNSIGN1;

    /**
     *
     */
    @TableField("COMMISION2")
    private BigDecimal COMMISION2;

    /**
     *
     */
    @TableField("COMMAMOUNT2")
    private BigDecimal COMMAMOUNT2;

    /**
     * 新上行
     */
    @TableField("CMMSNSIGN2")
    private String CMMSNSIGN2;

    /**
     *
     */
    @TableField("CMMSMAN1")
    private String CMMSMAN1;

    /**
     *
     */
    @TableField("CMMSMAN2")
    private String CMMSMAN2;

    /**
     *
     */
    @TableField("DiscountRate")
    private BigDecimal DiscountRate;

    /**
     *
     */
    @TableField("DISCOUNT1")
    private BigDecimal DISCOUNT1;

    /**
     * 发票金额
     */
    @TableField("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     * 美元金额
     */
    @TableField("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     *
     */
    @TableField("TotalAmountW")
    private String TotalAmountW;

    /**
     * 执行状态
     */
    @TableField("STATUS")
    private String STATUS;

    /**
     *
     */
    @TableField("MANAGNO")
    private Long MANAGNO;

    /**
     *
     */
    @TableField("MANAGDATE")
    private Date MANAGDATE;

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
    private Long GroupID;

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

    /**
     *
     */
    @TableField("CONTRLB")
    private String CONTRLB;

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
     *
     */
    @TableField("JHDATE2")
    private Date JHDATE2;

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
    @TableField("settleFlag")
    private String settleFlag;

    /**
     *
     */
    @TableField("Contrlc")
    private String Contrlc;

    /**
     *
     */
    @TableField("RefNoTitle2")
    private String RefNoTitle2;

    /**
     * 押汇天数
     */
    @TableField("RefNoTitle3")
    private String RefNoTitle3;

    /**
     *
     */
    @TableField("Conform")
    private String Conform;

    /**
     *
     */
    @TableField("Conformdate")
    private Date Conformdate;

    /**
     *
     */
    @TableField("Controld")
    private String Controld;

    /**
     * 贸易国(地区)
     */
    @TableField("DiscComm")
    private String DiscComm;

    /**
     * 物流服务
     */
    @TableField("ExpNoticSId")
    private Long ExpNoticSId;

    /**
     * 发票号(打印用)
     */
    @TableField("Invoiceno1")
    private String Invoiceno1;

    /**
     *
     */
    @TableField("ExpNoticNo")
    private String ExpNoticNo;

    /**
     * 已收汇金额
     */
    @TableField("Recamount")
    private BigDecimal Recamount;

    /**
     *
     */
    @TableField("Commodity")
    private String Commodity;

    /**
     *
     */
    @TableField("Pingzz")
    private String Pingzz;

    /**
     *
     */
    @TableField("Pingzh")
    private Long Pingzh;

    /**
     *
     */
    @TableField("Acctmon")
    private String Acctmon;

    /**
     *
     */
    @TableField("Control10")
    private String Control10;

    /**
     * 专用发票号
     */
    @TableField("SpecialInvoceno")
    private String SpecialInvoceno;

    /**
     * 发票类型
     */
    @TableField("InvoiceType")
    private Long InvoiceType;

    /**
     * 押汇
     */
    @TableField("NegotiationFlag")
    private String NegotiationFlag;

    /**
     * 公司简称
     */
    @TableField("AgentType")
    private String AgentType;

    /**
     *
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     *
     */
    @TableField("continfoid")
    private Long continfoid;

    /**
     * 预录入单单证已交接
     */
    @TableField("isInvTakeOver")
    private Long isInvTakeOver;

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
    private Long isFinTakeOver;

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
    @TableId(value = "invsid", type = IdType.AUTO)
    private Long invsid;

    /**
     * 所属团队
     */
    @TableField("teamid")
    private Long teamid;

    /**
     * 关单匹配
     */
    @TableField("matchflag")
    private Long matchflag;

    /**
     *
     */
    @TableField("source_objectno")
    private String sourceObjectno;

    /**
     *
     */
    @TableField("source_objno")
    private String sourceObjno;

    /**
     *
     */
    @TableField("webid")
    private Long webid;

    /**
     *
     */
    @TableField("webno")
    private String webno;

    /**
     * 非工作日制单
     */
    @TableField("workdayflag")
    private Long workdayflag;

    /**
     * 代班
     */
    @TableField("agentflag")
    private Long agentflag;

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
     *
     */
    @TableField("despPortCode")
    private String despPortCode;

    /**
     * 指运港
     */
    @TableField("destination_port_name")
    private String destinationPortName;

    /**
     * 费用结清
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 外综申报
     */
    @TableField("flag2")
    private Long flag2;

    /**
     *
     */
    @TableField("flag3")
    private Long flag3;

    /**
     *
     */
    @TableField("flag4")
    private Long flag4;

    /**
     *
     */
    @TableField("flag5")
    private Long flag5;

    /**
     *
     */
    @TableField("flag6")
    private Long flag6;

    /**
     *
     */
    @TableField("refno1")
    private String refno1;

    /**
     *
     */
    @TableField("refno2")
    private String refno2;

    /**
     *
     */
    @TableField("refno3")
    private String refno3;

    /**
     * 电商平台
     */
    @TableField("ecomname")
    private String ecomname;

    /**
     * 审批人id
     */
    @TableField("admin_id")
    private Long adminId;

    /**
     * 审批人
     */
    @TableField("admin_name")
    private String adminName;

    /**
     * 审批人昵称
     */
    @TableField("admin_nickname")
    private String adminNickname;

    /**
     * 流水号
     */
    @TableField("liushuihao")
    private String liushuihao;

    /**
     * 受理状态
     */
    @TableField("shouliStatus")
    private String shouliStatus;

    /**
     * 受理日期
     */
    @TableField("shouliDate")
    private Date shouliDate;

    /**
     * 提交状态
     */
    @TableField("tijiaoStatus")
    private String tijiaoStatus;

    /**
     * 提交日期
     */
    @TableField("tijiaoDate")
    private Date tijiaoDate;


    /**
     * 审批结论说明
     */
    @TableField("denymsg1")
    private String denymsg1;

    /**
     *
     */
    @TableField("denymsg2")
    private String denymsg2;


}
