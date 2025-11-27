package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeInvoices;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 出口单证制作业务对象 IE_INVOICES
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeInvoices.class, reverseConvertGenerate = false)
public class IeInvoicesBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 发票号
     */
    private String InvoiceNo;

    /**
     * 单据类型
     */
    private String ObjectNo;

    /**
     * 制作日期
     */
    private Date InvoiceDate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long OrderId;

    /**
     * 出口合同号
     */
    private String ContractNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrderNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrderTypNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrderType;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PrmyScny;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CustomerNo;

    /**
     * 委托方级别
     */
    @NotBlank(message = "委托方级别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CustomerID;

    /**
     * 信用证号
     */
    private String CreditNo;

    /**
     * 开证银行
     */
    private String BANK;

    /**
     * 议付银行
     */
    private String NegoBank;

    /**
     * 有效期
     */
    private Date EXPDATE;

    /**
     * 提单日期
     */
    private Date IssueDate;

    /**
     * 运抵国/地区编码
     */
    private String CountryCode;



    /**
     * 运抵国/地区
     */
    private String CountryNameC;

    /**
     * 贸易国(地区)
     */
    private String CountryNameE;

    /**
     * 公司名
     */
    private String CoNameE;

    /**
     * 相关单据号
     */
    private String ReferenceNo;

    /**
     * 发票币种
     */
    private String CurrencyCode;

    /**
     * 汇率
     */
    private BigDecimal ExchRate;

    /**
     * 价格条款
     */
    private String DLVTerm;

    /**
     * 付款方式
     */
    private String PayTerm;

    /**
     * 付款期限
     */
    private String expectDays;

    /**
     * 截止船运期
     */
    private Date LatShipDate;

    /**
     * 价格条款港口
     */
    private String DlvPort;

    /**
     * 装运港
     */
    private String PortShiping;

    /**
     * 装运港口岸代码
     */
    private String PortShipCode;

    /**
     * 到达港
     */
    private String PortDesignation;

    /**
     * 出口口岸
     */
    private String Exptport;

    /**
     * 出口口岸代码
     */
    private String ExptportCode;

    /**
     * 目的地
     */
    private String DeliverPlace;

    /**
     * 货源地
     */
    private String PdtResource;

    /**
     * 货源地口岸代码
     */
    private String ResourceCode;

    /**
     * 转运港
     */
    private String Transshipport;

    /**
     * 运输方式
     */
    private String shipVia;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ShipViaCode;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TrnsMthd;

    /**
     * 转运标识
     */
    private String TRANSHIPMENT;

    /**
     * 分运标识
     */
    private String PARTIALSHIPMENT;

    /**
     * 唛头信息
     */
    private String ShipMark;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ContainComm;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal COMMISION1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal COMMAMOUNT1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CMMSNSIGN1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal COMMISION2;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal COMMAMOUNT2;

    /**
     * 新上行
     */
    @NotBlank(message = "新上行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CMMSNSIGN2;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CMMSMAN1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CMMSMAN2;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal DiscountRate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal DISCOUNT1;

    /**
     * 发票金额
     */
    private Double TotalPrice;

    /**
     * 美元金额
     */
    private Double TotalPriceA;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TotalAmountW;

    /**
     * 执行状态
     */
    private String STATUS;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long MANAGNO;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date MANAGDATE;

    /**
     * 审批状态
     */
    private String AUDITSTATU;

    /**
     * 客户
     */
    private Long EmployeeId;

    /**
     * 绩效新客户前三
     */
    @NotNull(message = "绩效新客户前三不能为空", groups = { AddGroup.class, EditGroup.class })
    private String GroupID;

    /**
     * 部门
     */
    private Long DeptId;

    /**
     * 制单方式
     */
    private String CONTRLA;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CONTRLB;

    /**
     * 制单人
     */
    private Long EMPID;

    /**
     * 预计收汇日期
     */
    private Date JHDATE1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date JHDATE2;

    /**
     * 备忘录
     */
    private String UserCommit;

    /**
     * 国内其他费用(rmb)
     */
    private BigDecimal Otherfee;

    /**
     * 题头
     */
    private String TitleName;

    /**
     * 押汇天数
     */
    private String RefNoTitle;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settleFlag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlc;

    /**
     * 自理报关
     */
    @NotBlank(message = "自理报关不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNoTitle2;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "押汇天数不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNoTitle3;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Conform;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Conformdate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Controld;

    /**
     * 贸易国(地区)
     */
    private String DiscComm;

    /**
     * 物流服务
     */
    @NotNull(message = "物流服务不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ExpNoticSId;

    /**
     * 发票号(打印用)
     */
    private String Invoiceno1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ExpNoticNo;

    /**
     * 已收汇金额
     */
    private BigDecimal Recamount;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Commodity;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Pingzz;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Pingzh;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Acctmon;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Control10;

    /**
     * 专用发票号
     */
    private String SpecialInvoceno;

    /**
     * 发票类型
     */
    private Long InvoiceType;

    /**
     * 押汇
     */
    private String NegotiationFlag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AgentType;

    /**
     * 公司简称
     */
    private String conamejc;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long continfoid;

    /**
     * 预录入单单证已交接
     */
    private Long isInvTakeOver;

    /**
     * 预录入单日期
     */
    private Date InvTakeOverDate;

    /**
     * 接收人
     */
    private Long InvTakeOverMan;

    /**
     * 退单单证交接
     */
    private Long isFinTakeOver;

    /**
     * 退单单证日期
     */
    private Date FinTakeOverDate;

    /**
     * 接收人
     */
    private Long FinTakeOverMan;

    /**
     * 发票主键
     */
    private Long invsid;

    /**
     * 所属团队
     */
    @NotNull(message = "所属团队不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer teamid;

    /**
     * 关单匹配
     */
    @NotNull(message = "关单匹配不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long matchflag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceObjectno;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceObjno;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long webid;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String webno;

    /**
     * 非工作日制单
     */
    @NotNull(message = "非工作日制单不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long workdayflag;

    /**
     * 代班
     */
    @NotNull(message = "代班不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long agentflag;

    /**
     * 代班人
     */
    @NotNull(message = "代班人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long agentid;

    /**
     * 交单时间
     */
    @NotNull(message = "交单时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date shipdate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String despPortCode;

    /**
     * 指运港
     */
    @NotBlank(message = "指运港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String destinationPortName;

    /**
     * 费用结清
     */
    @NotNull(message = "费用结清不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 外综申报
     */
    @NotNull(message = "外综申报不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag4;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag5;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag6;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno2;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno3;

    /**
     * 电商平台
     */
    @NotBlank(message = "电商平台不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ecomname;


    /****  以下是搜索字段  *****/

    /**
     * 发票外币金额开始
     */
    private Double beginTotalPriceA;
    /**
     * 发票外币金额结束
     */
    private Double endTotalPriceA;
    /**
     * 发票金额开始
     */
    private Double beginTotalPrice;
    /**
     * 发票金额结束
     */
    private Double endTotalPrice;


    /**
     * 统计是否
     */
    private String invoices1contral;
    /**
     * 结算员
     */
    private String jiesuanyuanid;

    /**
     * 报关单号
     */
    private String invoices1RefranceNo;

    /**
     * 贸易方式
     */
    private String invoices1controlb;

    /**
     * 录入人部门
     */
    private Integer empdeptid;


    /**
     * 所属团队
     */

    private String teamtitle;

    /**
     * 委托方物流服务
     */
    private Integer personid;

    /**
     * 关单状态
     */
    private String docstatus;

    /**
     * 商品大类
     */

    private String invoicemrefno3;

}
