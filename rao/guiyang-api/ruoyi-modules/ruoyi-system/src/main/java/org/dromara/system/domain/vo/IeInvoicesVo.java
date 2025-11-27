package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.IeInvoices;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 出口单证制作视图对象 IE_INVOICES
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoices.class)
public class IeInvoicesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 发票号
     */
    @ExcelProperty(value = "发票号")
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;

    /**
     * 单据类型
     */
    @ExcelProperty(value = "单据类型")
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    public Date getInvoiceDate() {
        return InvoiceDate;
    }

    /**
     * 制作日期
     */
    @ExcelProperty(value = "制作日期")
    @JsonProperty("InvoiceDate")
    private Date InvoiceDate;



    /**
     * 出口合同号
     */
    @ExcelProperty(value = "出口合同号")
    @JsonProperty("ContractNo")
    private String ContractNo;

    /**
     * 委托方级别
     */
    @ExcelProperty(value = "委托方级别")
    @JsonProperty("CustomerID")
    private String CustomerID;

    /**
     * 信用证号
     */
    @ExcelProperty(value = "信用证号")
    @JsonProperty("CreditNo")
    private String CreditNo;

    /**
     * 开证银行
     */
    @ExcelProperty(value = "开证银行")
    @JsonProperty("BANK")
    private String BANK;

    /**
     * 议付银行
     */
    @ExcelProperty(value = "议付银行")
    @JsonProperty("NegoBank")
    private String NegoBank;

    /**
     * 有效期
     */
    @ExcelProperty(value = "有效期")
    @JsonProperty("EXPDATE")
    private Date EXPDATE;

    /**
     * 提单日期
     */
    @ExcelProperty(value = "提单日期")
    @JsonProperty("IssueDate")
    private Date IssueDate;

    /**
     * 运抵国/地区编码
     */
    @ExcelProperty(value = "运抵国/地区编码")
    @JsonProperty("CountryCode")
    private String CountryCode;

    /**
     * 运抵国/地区
     */
    @ExcelProperty(value = "运抵国/地区")
    @JsonProperty("CountryNameC")
    private String CountryNameC;

    /**
     * 贸易国(地区)
     */
    @ExcelProperty(value = "贸易国(地区)")
    @JsonProperty("CountryNameE")
    private String CountryNameE;

    /**
     * 公司名
     */
    @ExcelProperty(value = "公司名")
    @JsonProperty("CoNameE")
    private String CoNameE;

    /**
     * 相关单据号
     */
    @ExcelProperty(value = "相关单据号")
    @JsonProperty("ReferenceNo")
    private String ReferenceNo;

    /**
     * 发票币种
     */
    @ExcelProperty(value = "发票币种")
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("ExchRate")
    private BigDecimal ExchRate;

    /**
     * 价格条款
     */
    @ExcelProperty(value = "价格条款")
    @JsonProperty("DLVTerm")
    private String DLVTerm;

    /**
     * 付款方式
     */
    @ExcelProperty(value = "付款方式")
    @JsonProperty("PayTerm")
    private String PayTerm;

    /**
     * 付款期限
     */
    @ExcelProperty(value = "付款期限")
    @JsonProperty("expectDays")
    private String expectDays;

    /**
     * 截止船运期
     */
    @ExcelProperty(value = "截止船运期")
    @JsonProperty("LatShipDate")
    private Date LatShipDate;

    /**
     * 价格条款港口
     */
    @ExcelProperty(value = "价格条款港口")
    @JsonProperty("DlvPort")
    private String DlvPort;

    /**
     * 装运港
     */
    @ExcelProperty(value = "装运港")
    @JsonProperty("PortShiping")
    private String PortShiping;

    /**
     * 装运港口岸代码
     */
    @ExcelProperty(value = "装运港口岸代码")
    @JsonProperty("PortShipCode")
    private String PortShipCode;

    /**
     * 到达港
     */
    @ExcelProperty(value = "到达港")
    @JsonProperty("PortDesignation")
    private String PortDesignation;

    /**
     * 出口口岸
     */
    @ExcelProperty(value = "出口口岸")
    @JsonProperty("Exptport")
    private String Exptport;

    /**
     * 出口口岸代码
     */
    @ExcelProperty(value = "出口口岸代码")
    @JsonProperty("ExptportCode")
    private String ExptportCode;

    /**
     * 目的地
     */
    @ExcelProperty(value = "目的地")
    @JsonProperty("DeliverPlace")
    private String DeliverPlace;

    /**
     * 货源地
     */
    @ExcelProperty(value = "货源地")
    @JsonProperty("PdtResource")
    private String PdtResource;

    /**
     * 货源地口岸代码
     */
    @ExcelProperty(value = "货源地口岸代码")
    @JsonProperty("ResourceCode")
    private String ResourceCode;

    /**
     * 转运港
     */
    @ExcelProperty(value = "转运港")
    @JsonProperty("Transshipport")
    private String Transshipport;

    /**
     * 运输方式
     */
    @ExcelProperty(value = "运输方式")
    @JsonProperty("shipVia")
    private String shipVia;

    /**
     * 转运标识
     */
    @ExcelProperty(value = "转运标识")
    @JsonProperty("TRANSHIPMENT")
    private String TRANSHIPMENT;

    /**
     * 分运标识
     */
    @ExcelProperty(value = "分运标识")
    @JsonProperty("PARTIALSHIPMENT")
    private String PARTIALSHIPMENT;

    /**
     * 唛头信息
     */
    @ExcelProperty(value = "唛头信息")
    @JsonProperty("ShipMark")
    private String ShipMark;

    /**
     * 新上行
     */
    @ExcelProperty(value = "新上行")
    @JsonProperty("CMMSNSIGN2")
    private String CMMSNSIGN2;

    /**
     * 发票金额
     */
    @ExcelProperty(value = "发票金额")
    @JsonProperty("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     * 美元金额
     */
    @ExcelProperty(value = "美元金额")
    @JsonProperty("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     * 执行状态
     */

    @JsonProperty("STATUS")
    private String STATUS;

    /**
     * 审批状态
     */
//    @ExcelProperty(value = "审批状态")
    @JsonProperty("AUDITSTATU")
    private String AUDITSTATU;

    /**
     * 客户
     */
    @ExcelProperty(value = "客户")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     * 绩效新客户前三
     */
    @ExcelProperty(value = "绩效新客户前三")
    @JsonProperty("GroupID")
    private String GroupID;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     * 制单方式
     */
    @ExcelProperty(value = "制单方式")
    @JsonProperty("CONTRLA")
    private String CONTRLA;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("EMPID")
    private Long EMPID;

    /**
     * 预计收汇日期
     */
    @ExcelProperty(value = "预计收汇日期")
    @JsonProperty("JHDATE1")
    private Date JHDATE1;

    /**
     * 备忘录
     */
    @ExcelProperty(value = "备忘录")
    @JsonProperty("UserCommit")
    private String UserCommit;

    /**
     * 国内其他费用(rmb)
     */
    @ExcelProperty(value = "国内其他费用(rmb)")
    @JsonProperty("Otherfee")
    private BigDecimal Otherfee;

    /**
     * 题头
     */
    @ExcelProperty(value = "题头")
    @JsonProperty("TitleName")
    private String TitleName;

    /**
     * 押汇天数
     */
    @ExcelProperty(value = "押汇天数")
    @JsonProperty("RefNoTitle")
    private String RefNoTitle;

    /**
     * 自理报关
     */
    @ExcelProperty(value = "自理报关")
    @JsonProperty("RefNoTitle2")
    private String RefNoTitle2;

    /**
     * 贸易国(地区)
     */
    @ExcelProperty(value = "贸易国(地区)")
    @JsonProperty("DiscComm")
    private String DiscComm;

    /**
     * 物流服务
     */
    @ExcelProperty(value = "物流服务")
    @JsonProperty("ExpNoticSId")
    private String ExpNoticSId;

    /**
     * 发票号(打印用)
     */
    @ExcelProperty(value = "发票号(打印用)")
    @JsonProperty("Invoiceno1")
    private String Invoiceno1;

    /**
     * 已收汇金额
     */
    @ExcelProperty(value = "已收汇金额")
    @JsonProperty("Recamount")
    private BigDecimal Recamount;

    /**
     * 专用发票号
     */
    @ExcelProperty(value = "专用发票号")
    @JsonProperty("SpecialInvoceno")
    private String SpecialInvoceno;

    /**
     * 发票类型
     */
    @ExcelProperty(value = "发票类型")
    @JsonProperty("InvoiceType")
    private String InvoiceType;

    /**
     * 押汇
     */
    @ExcelProperty(value = "押汇")
    @JsonProperty("NegotiationFlag")
    private String NegotiationFlag;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 预录入单单证已交接
     */
    @ExcelProperty(value = "预录入单单证已交接")
    @JsonProperty("isInvTakeOver")
    private String isInvTakeOver;

    /**
     * 预录入单日期
     */
    @ExcelProperty(value = "预录入单日期")
    @JsonProperty("InvTakeOverDate")
    private Date InvTakeOverDate;

    /**
     * 接收人
     */
    @ExcelProperty(value = "接收人")
    @JsonProperty("InvTakeOverMan")
    private Long InvTakeOverMan;

    /**
     * 退单单证交接
     */
    @ExcelProperty(value = "退单单证交接")
    @JsonProperty("isFinTakeOver")
    private String isFinTakeOver;

    /**
     * 退单单证日期
     */
    @ExcelProperty(value = "退单单证日期")
    @JsonProperty("FinTakeOverDate")
    private Date FinTakeOverDate;

    /**
     * 接收人
     */
    @ExcelProperty(value = "接收人")
    @JsonProperty("FinTakeOverMan")
    private Long FinTakeOverMan;

    /**
     * 发票主键
     */
    @ExcelProperty(value = "发票主键")
    @JsonProperty("invsid")
    private Long invsid;

    /**
     * 所属团队
     */
    @ExcelProperty(value = "所属团队")
    @JsonProperty("teamid")
    private Integer teamid;

    /**
     * 关单匹配
     */
    @ExcelProperty(value = "关单匹配")
    @JsonProperty("matchflag")
    private String matchflag;

    /**
     * 非工作日制单
     */
    @ExcelProperty(value = "非工作日制单")
    @JsonProperty("workdayflag")
    private String workdayflag;

    /**
     * 代班
     */
    @ExcelProperty(value = "代班")
    @JsonProperty("agentflag")
    private String agentflag;

    /**
     * 代班人
     */
    @ExcelProperty(value = "代班人")
    @JsonProperty("agentid")
    private Long agentid;

    /**
     * 交单时间
     */
    @ExcelProperty(value = "交单时间")
    @JsonProperty("shipdate")
    private Date shipdate;

    /**
     * 指运港
     */
    @ExcelProperty(value = "指运港")
    @JsonProperty("destination_port_name")
    private String destinationPortName;

    /**
     * 费用结清
     */
    @ExcelProperty(value = "费用结清")
    @JsonProperty("flag1")
    private String flag1;

    /**
     * 外综申报
     */
    @ExcelProperty(value = "外综申报")
    @JsonProperty("flag2")
    private String flag2;

    /**
     * 电商平台
     */
    @ExcelProperty(value = "电商平台")
    @JsonProperty("ecomname")
    private String ecomname;


    @ExcelProperty(value = "交单BP号")
    @JsonProperty("OrderNo")
    private String OrderNo;

    @ExcelProperty(value = "押汇天数")
    @JsonProperty("RefNoTitle3")
    private String RefNoTitle3;

    /**
     * 预警
     */
    @JsonProperty("CMMSNSIGN1")
    private String CMMSNSIGN1;

    @JsonProperty("TotalAmountW")
    private String TotalAmountW;

    @JsonProperty("continfoid")
    private Integer continfoid;
    private String salepersonName;
    private String empName;
    private String employeeName;
    private String deptName;
    private String e3EmployeeNo;

}
