package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.*;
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
import java.util.List;


/**
 * 代理进口结算单主表视图对象 hhyw_impinv_settles
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpinvSettles.class)
public class HhywImpinvSettlesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 结算单号
     */
    @ExcelProperty(value = "结算单号")
    @JsonProperty("settleno")
    private String settleno;

    /**
     * 结算日期
     */
    @ExcelProperty(value = "结算日期")
    @JsonProperty("docdate")
    private Date docdate;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 部门ID
     */
    @ExcelProperty(value = "部门ID")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 合作方ID
     */
    @ExcelProperty(value = "合作方ID")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 业务员ID
     */
    @ExcelProperty(value = "业务员ID")
    @JsonProperty("saleperson")
    private Long saleperson;

    /**
     * 制单人ID
     */
    @ExcelProperty(value = "制单人ID")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 合作协议号
     */
    @ExcelProperty(value = "合作协议号")
    @JsonProperty("protocolno")
    private String protocolno;

    /**
     * 供货商编码
     */
    @ExcelProperty(value = "供货商编码")
    @JsonProperty("vendorno")
    private String vendorno;

    /**
     * 供货商名称
     */
    @ExcelProperty(value = "供货商名称")
    @JsonProperty("vendorname")
    private String vendorname;

    /**
     * 贸易类型编码
     */
    @ExcelProperty(value = "贸易类型编码")
    @JsonProperty("ordertypeno")
    private String ordertypeno;

    /**
     * 贸易类型名称
     */
    @ExcelProperty(value = "贸易类型名称")
    @JsonProperty("ordertype")
    private String ordertype;

    /**
     * 币别
     */
    @ExcelProperty(value = "币别")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 开证兑CNY汇率
     */
    @ExcelProperty(value = "开证兑CNY汇率")
    @JsonProperty("exchrate1")
    private BigDecimal exchrate1;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("exchrate2")
    private BigDecimal exchrate2;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 审批人ID
     */
    @ExcelProperty(value = "审批人ID")
    @JsonProperty("auditorid")
    private Long auditorid;

    /**
     * 审批日期
     */
    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 进口定单金额（原币）
     */
    @ExcelProperty(value = "进口定单金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "原=币")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * 开证金额（原币）合计
     */
    @ExcelProperty(value = "开证金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "原=币")
    @JsonProperty("amount2")
    private BigDecimal amount2;

    /**
     * 到单金额（原币）合计
     */
    @ExcelProperty(value = "到单金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "原=币")
    @JsonProperty("amount3")
    private BigDecimal amount3;

    /**
     * 付汇金额（原币）合计
     */
    @ExcelProperty(value = "付汇金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "原=币")
    @JsonProperty("amount4")
    private BigDecimal amount4;

    /**
     * 付汇金额CNY合计
     */
    @ExcelProperty(value = "付汇金额CNY合计")
    @JsonProperty("amount5")
    private BigDecimal amount5;

    /**
     * 收款金额
     */
    @ExcelProperty(value = "收款金额")
    @JsonProperty("amount6")
    private BigDecimal amount6;

    /**
     * 手续费金额
     */
    @ExcelProperty(value = "手续费金额")
    @JsonProperty("amount7")
    private BigDecimal amount7;

    /**
     * 需支付金额
     */
    @ExcelProperty(value = "需支付金额")
    @JsonProperty("amount8")
    private BigDecimal amount8;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("amount9")
    private BigDecimal amount9;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("amount10")
    private BigDecimal amount10;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("amount11")
    private BigDecimal amount11;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("amount12")
    private BigDecimal amount12;

    /**
     * 进口增值税
     */
    @ExcelProperty(value = "进口增值税")
    @JsonProperty("taxamount1")
    private BigDecimal taxamount1;

    /**
     * 进口关税
     */
    @ExcelProperty(value = "进口关税")
    @JsonProperty("taxamount2")
    private BigDecimal taxamount2;

    /**
     * 消费税
     */
    @ExcelProperty(value = "消费税")
    @JsonProperty("taxamount3")
    private BigDecimal taxamount3;

    /**
     * 增值税率
     */
    @ExcelProperty(value = "增值税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("accounttype")
    private String accounttype;

    /**
     * 手续费率
     */
    @ExcelProperty(value = "手续费率")
    @JsonProperty("feerate")
    private BigDecimal feerate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("memo")
    private String memo;

    /**
     * 进口定单号
     */
    @ExcelProperty(value = "进口定单号")
    @JsonProperty("docid")
    private Long docid;

    /**
     * 进口定单ID
     */
    @ExcelProperty(value = "进口定单ID")
    @JsonProperty("docno")
    private String docno;

    /**
     * 开票方式
     */
    @ExcelProperty(value = "开票方式")
    @JsonProperty("basetype")
    private String basetype;

    /**
     * 外商合同号
     */
    @ExcelProperty(value = "外商合同号")
    @JsonProperty("refno1")
    private String refno1;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("setdate")
    private Date setdate;

    /**
     * 系统时间
     */
    @ExcelProperty(value = "系统时间")
    @JsonProperty("sysdate")
    private Date sysdate;


    /** 业务员姓名 */
    private String salepersonName;

    /** 制单人姓名 */
    private String empName;

    /** 合作方姓名 */
    private String employeeName;

    /** 部门名称 */
    private String deptName;

    /** 合作方工号 */
    private String employeeNo;

    /** 结算数量 */
    private BigDecimal jssl;

    /**
     * 已付金额
     */
    private BigDecimal feeamount;


    /**
     * 结算金额
     */
    private BigDecimal jsamount;

    /**
     * 费用合计
     */
    private BigDecimal fyamount;


    private List<HhywImpinvSetPdt> pdtList;
    private List<HhywImpinvSetRec> recList;
    private List<HhywImpinvSetPayfee> payfeeList;
    private List<HhywImpinvSetWare> wareList;

    private String pdtnames;

    /**
     * 应收金额
     */
    private BigDecimal ysje;



    /**
     * 付款金额
     */
    private BigDecimal fkje;



}
