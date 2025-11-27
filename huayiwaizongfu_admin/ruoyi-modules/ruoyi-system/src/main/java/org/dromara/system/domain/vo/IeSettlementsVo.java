package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.IeSettlements;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 收汇水单视图对象 ie_settlements
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeSettlements.class)
public class IeSettlementsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;

    @ExcelProperty(value = "收汇单号", index = 11)
    private String settlementno;

    @ExcelProperty(value = "结汇日期", index = 1)
    @DateTimeFormat("yyyy-MM-dd")
    private Date settlementdate;

    @ExcelProperty(value = "结汇银行", index = 15)
    private String settlementbank;

    @ExcelProperty(value = "付款公司", index = 7)
    private String cmpid;

    @ExcelProperty(value = "币种", index = 3)
    private String currencycode;

    @ExcelProperty(value = "应收汇金额", index = 10)
    private BigDecimal totalmoney;

    private BigDecimal totalmoneystat;

    @ExcelProperty(value = "外币入账金额", index = 4)
    private BigDecimal settlementmoney;

    private BigDecimal settlementmoneystat;

    @ExcelProperty(value = "折RMB汇率", index = 5)
    private BigDecimal exchangerate;

    private BigDecimal exchangeratestat;

    private BigDecimal abroadcharge;

    private BigDecimal commision;

    private BigDecimal abroadbankcharge;

    private BigDecimal foreigncurrencypostage;

    private BigDecimal bankcharge;

    private BigDecimal postage;

    private BigDecimal othercharge;

    private Long negotiatingdays;

    private BigDecimal negotiatingrate;

    private BigDecimal negotiatinginterest;

    @ExcelProperty(value = "人民币入账金额", index = 6)
    private BigDecimal enteraccountmoney;

    @ExcelProperty(value = "申报单号", index = 14)
    private String applyno;

    private String verifyno;

    private Long deptid;

    private Long groupid;

    private Long empid;

    private String empno;

    @ExcelProperty(value = "录入人", index = 17)
    private String empname;

    private String summary;

    @ExcelProperty(value = "新收汇", index = 20, converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "settlement_whether_status")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long control1;

    @ExcelProperty(value = "财务记账", index = 13, converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "settlement_whether_status")
    private Long control2;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long control3;

    private BigDecimal borrowm;

    private Date inputdate;

    private String Rectype;

    private String Pingzz;

    private Long Pingzh;

    private String Acctmon;

    private String Control10;

    @ExcelProperty(value = "公司简称", index = 2)
    private String conamejc;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long isAudit;

    private Date AuditDate;

    private Long AuditMan;

    private String AuditManName;

    private String AuditDes;

    private String countrycode;

    private String countryzjm;

    @ExcelProperty(value = "国别", index = 9)
    private String countryname;

    @ExcelProperty(value = "银行账号", index = 16)
    private String accountno;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long flag1;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long flag2;

    @ExcelProperty(value = "确认", index = 0, converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "settlement_whether_status")
    private Long flag3;

    private String senno;

    private String senmatter;

    private String sencomment;

    private Long employeeid;

    @ExcelProperty(value = "合作方编码", index = 8)
    private String employeeno;

    private String serialno;

    private Date exchangedate;

    private Long docid;

    @ExcelProperty(value = "远结编号", index = 18)
    private String docno;

    @ExcelProperty(value = "释放保证金", index = 19)
    private BigDecimal relamount;

    private String accountno1;

    private String refno1;

    private String refno2;

    private String refno3;

    private Long flag4;

    private Long flag5;

    private Long flag6;

    @ExcelProperty(value = "统计币入账金额", index = 12)
    private BigDecimal tongjimoney;

    private boolean isEditFlag = true;

    @JsonProperty("isLingyong")
    private String isLingyong;

}
