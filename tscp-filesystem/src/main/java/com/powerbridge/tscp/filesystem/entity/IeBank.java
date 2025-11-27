package com.powerbridge.tscp.filesystem.entity;


import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * @Description: IE_InlandSaleS
 * @author: powerbridge@powerbridge.com
 * @Date: 2022年05月29日
 */
@TableName("IE_Bank")
public class IeBank implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @TableId("pkid")
    @TableField("pkid")
    @ApiModelProperty(value = "主键", name="pkid", example="")
    private Integer pkid;

    @Max(value = 20, message = "参数值最大值为20")
    @TableField("bankCode")
    @ApiModelProperty(value = "银行代码", name="bankCode", example="")
    private String bankCode;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("bankNameC")
    @ApiModelProperty(value = "银行名称(中)", name="bankNameC", example="")
    private String bankNameC;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("banknameE")
    @ApiModelProperty(value = "银行名称(英)", name="banknameE", example="")
    private String banknameE;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField("fromDate")
    @ApiModelProperty(value = "日期", name="fromDate", example="")
    private Date fromDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField("ToDate")
    @ApiModelProperty(value = "日期", name="ToDate", example="")
    private Date ToDate;

    @TableField("dpSum1")
    @ApiModelProperty(value = "字段名称", name="dpSum1", example="")
    private BigDecimal dpSum1;

    @TableField("dpSum2")
    @ApiModelProperty(value = "字段名称", name="dpSum2", example="")
    private BigDecimal dpSum2;

    @TableField("dpSum3")
    @ApiModelProperty(value = "字段名称", name="dpSum3", example="")
    private BigDecimal dpSum3;

    @TableField("dpSum4")
    @ApiModelProperty(value = "字段名称", name="dpSum4", example="")
    private BigDecimal dpSum4;

    @TableField("dpSum5")
    @ApiModelProperty(value = "字段名称", name="dpSum5", example="")
    private BigDecimal dpSum5;

    @TableField("dpSum6")
    @ApiModelProperty(value = "字段名称", name="dpSum6", example="")
    private BigDecimal dpSum6;

    @TableField("dpSum7")
    @ApiModelProperty(value = "字段名称", name="dpSum7", example="")
    private BigDecimal dpSum7;

    @TableField("dpSum8")
    @ApiModelProperty(value = "字段名称", name="dpSum8", example="")
    private BigDecimal dpSum8;

    @TableField("dpSum9")
    @ApiModelProperty(value = "字段名称", name="dpSum9", example="")
    private BigDecimal dpSum9;

    @TableField("dpSum10")
    @ApiModelProperty(value = "字段名称", name="dpSum10", example="")
    private BigDecimal dpSum10;

    @TableField("depositSum")
    @ApiModelProperty(value = "字段名称", name="depositSum", example="")
    private BigDecimal depositSum;

    @TableField("issueRate1")
    @ApiModelProperty(value = "字段名称", name="issueRate1", example="")
    private BigDecimal issueRate1;

    @TableField("minissuefee1")
    @ApiModelProperty(value = "字段名称", name="minissuefee1", example="")
    private BigDecimal minissuefee1;

    @TableField("dpPercent1")
    @ApiModelProperty(value = "字段名称", name="dpPercent1", example="")
    private BigDecimal dpPercent1;

    @TableField("telCharge1")
    @ApiModelProperty(value = "字段名称", name="telCharge1", example="")
    private BigDecimal telCharge1;

    @Max(value = 50, message = "参数值最大值为50")
    @TableField("telRmk1")
    @ApiModelProperty(value = "字段名称", name="telRmk1", example="")
    private String telRmk1;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("Remark1")
    @ApiModelProperty(value = "字段名称", name="Remark1", example="")
    private String Remark1;

    @TableField("issueRate2")
    @ApiModelProperty(value = "字段名称", name="issueRate2", example="")
    private BigDecimal issueRate2;

    @TableField("minIssueFee2")
    @ApiModelProperty(value = "字段名称", name="minIssueFee2", example="")
    private BigDecimal minIssueFee2;

    @TableField("telCharge2")
    @ApiModelProperty(value = "字段名称", name="telCharge2", example="")
    private BigDecimal telCharge2;

    @Max(value = 50, message = "参数值最大值为50")
    @TableField("telRmk2")
    @ApiModelProperty(value = "字段名称", name="telRmk2", example="")
    private String telRmk2;

    @TableField("acFeeRate2")
    @ApiModelProperty(value = "字段名称", name="acFeeRate2", example="")
    private BigDecimal acFeeRate2;

    @TableField("acfeerate21")
    @ApiModelProperty(value = "字段名称", name="acfeerate21", example="")
    private BigDecimal acfeerate21;

    @TableField("acfeerate22")
    @ApiModelProperty(value = "字段名称", name="acfeerate22", example="")
    private BigDecimal acfeerate22;

    @TableField("acfeerate23")
    @ApiModelProperty(value = "字段名称", name="acfeerate23", example="")
    private BigDecimal acfeerate23;

    @TableField("dpPercent2")
    @ApiModelProperty(value = "字段名称", name="dpPercent2", example="")
    private BigDecimal dpPercent2;

    @TableField("dpRate2")
    @ApiModelProperty(value = "字段名称", name="dpRate2", example="")
    private BigDecimal dpRate2;

    @TableField("intrnalRate2")
    @ApiModelProperty(value = "字段名称", name="intrnalRate2", example="")
    private BigDecimal intrnalRate2;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("remark2")
    @ApiModelProperty(value = "字段名称", name="remark2", example="")
    private String remark2;

    @TableField("dpPercent3")
    @ApiModelProperty(value = "字段名称", name="dpPercent3", example="")
    private BigDecimal dpPercent3;

    @TableField("feeRate3")
    @ApiModelProperty(value = "字段名称", name="feeRate3", example="")
    private BigDecimal feeRate3;

    @TableField("acFeeRate31")
    @ApiModelProperty(value = "字段名称", name="acFeeRate31", example="")
    private BigDecimal acFeeRate31;

    @TableField("acFeeRate32")
    @ApiModelProperty(value = "字段名称", name="acFeeRate32", example="")
    private BigDecimal acFeeRate32;

    @TableField("acFeeRate33")
    @ApiModelProperty(value = "字段名称", name="acFeeRate33", example="")
    private BigDecimal acFeeRate33;

    @TableField("discntRate3")
    @ApiModelProperty(value = "字段名称", name="discntRate3", example="")
    private BigDecimal discntRate3;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("remark3")
    @ApiModelProperty(value = "字段名称", name="remark3", example="")
    private String remark3;

    @TableField("dpPercent4")
    @ApiModelProperty(value = "字段名称", name="dpPercent4", example="")
    private BigDecimal dpPercent4;

    @TableField("issueRate4")
    @ApiModelProperty(value = "字段名称", name="issueRate4", example="")
    private BigDecimal issueRate4;

    @TableField("acFeeRate4")
    @ApiModelProperty(value = "字段名称", name="acFeeRate4", example="")
    private BigDecimal acFeeRate4;

    @TableField("negoRate4")
    @ApiModelProperty(value = "字段名称", name="negoRate4", example="")
    private BigDecimal negoRate4;

    @TableField("discntRate4")
    @ApiModelProperty(value = "字段名称", name="discntRate4", example="")
    private BigDecimal discntRate4;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("remark4")
    @ApiModelProperty(value = "字段名称", name="remark4", example="")
    private String remark4;

    @TableField("rate51")
    @ApiModelProperty(value = "字段名称", name="rate51", example="")
    private BigDecimal rate51;

    @TableField("rate52")
    @ApiModelProperty(value = "字段名称", name="rate52", example="")
    private BigDecimal rate52;

    @TableField("rate53")
    @ApiModelProperty(value = "字段名称", name="rate53", example="")
    private BigDecimal rate53;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("remark5")
    @ApiModelProperty(value = "字段名称", name="remark5", example="")
    private String remark5;

    @TableField("rate61")
    @ApiModelProperty(value = "字段名称", name="rate61", example="")
    private BigDecimal rate61;

    @Max(value = 10, message = "参数值最大值为10")
    @TableField("expectDays")
    @ApiModelProperty(value = "字段名称", name="expectDays", example="")
    private Integer expectDays;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("remark6")
    @ApiModelProperty(value = "字段名称", name="remark6", example="")
    private String remark6;

    @TableField("dpRate7")
    @ApiModelProperty(value = "字段名称", name="dpRate7", example="")
    private BigDecimal dpRate7;

    @Max(value = 100, message = "参数值最大值为100")
    @TableField("remark7")
    @ApiModelProperty(value = "字段名称", name="remark7", example="")
    private String remark7;

    @Max(value = 10, message = "参数值最大值为10")
    @TableField("currencycode")
    @ApiModelProperty(value = "字段名称", name="currencycode", example="")
    private String currencycode;

    @Max(value = 255, message = "参数值最大值为255")
    @TableField("guaranteecond")
    @ApiModelProperty(value = "字段名称", name="guaranteecond", example="")
    private String guaranteecond;

    @Max(value = 255, message = "参数值最大值为255")
    @TableField("memo")
    @ApiModelProperty(value = "字段名称", name="memo", example="")
    private String memo;

    @Max(value = 30, message = "参数值最大值为30")
    @TableField("applyman")
    @ApiModelProperty(value = "字段名称", name="applyman", example="")
    private String applyman;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField("applydate")
    @ApiModelProperty(value = "日期", name="applydate", example="")
    private Date applydate;

    @Max(value = 30, message = "参数值最大值为30")
    @TableField("szno")
    @ApiModelProperty(value = "收支号", name="szno", example="")
    private String szno;

    @Max(value = 50, message = "参数值最大值为50")
    @TableField("banknameabbr")
    @ApiModelProperty(value = "简称", name="banknameabbr", example="")
    private String banknameabbr;

    @Max(value = 1, message = "参数值最大值为1")
    @TableField("usedflag")
    @ApiModelProperty(value = "字段名称", name="usedflag", example="")
    private String usedflag;

    @Max(value = 30, message = "参数值最大值为30")
    @TableField("snapsno")
    @ApiModelProperty(value = "联行号(CNAPS)", name="snapsno", example="")
    private String snapsno;

    public Integer getPkid() {
        return pkid;
    }

    public void setPkid(Integer pkid) {
        this.pkid = pkid;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getBankNameC() {
        return bankNameC;
    }

    public void setBankNameC(String bankNameC) {
        this.bankNameC = bankNameC;
    }

    public String getBanknameE() {
        return banknameE;
    }

    public void setBanknameE(String banknameE) {
        this.banknameE = banknameE;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return ToDate;
    }

    public void setToDate(Date toDate) {
        ToDate = toDate;
    }

    public BigDecimal getDpSum1() {
        return dpSum1;
    }

    public void setDpSum1(BigDecimal dpSum1) {
        this.dpSum1 = dpSum1;
    }

    public BigDecimal getDpSum2() {
        return dpSum2;
    }

    public void setDpSum2(BigDecimal dpSum2) {
        this.dpSum2 = dpSum2;
    }

    public BigDecimal getDpSum3() {
        return dpSum3;
    }

    public void setDpSum3(BigDecimal dpSum3) {
        this.dpSum3 = dpSum3;
    }

    public BigDecimal getDpSum4() {
        return dpSum4;
    }

    public void setDpSum4(BigDecimal dpSum4) {
        this.dpSum4 = dpSum4;
    }

    public BigDecimal getDpSum5() {
        return dpSum5;
    }

    public void setDpSum5(BigDecimal dpSum5) {
        this.dpSum5 = dpSum5;
    }

    public BigDecimal getDpSum6() {
        return dpSum6;
    }

    public void setDpSum6(BigDecimal dpSum6) {
        this.dpSum6 = dpSum6;
    }

    public BigDecimal getDpSum7() {
        return dpSum7;
    }

    public void setDpSum7(BigDecimal dpSum7) {
        this.dpSum7 = dpSum7;
    }

    public BigDecimal getDpSum8() {
        return dpSum8;
    }

    public void setDpSum8(BigDecimal dpSum8) {
        this.dpSum8 = dpSum8;
    }

    public BigDecimal getDpSum9() {
        return dpSum9;
    }

    public void setDpSum9(BigDecimal dpSum9) {
        this.dpSum9 = dpSum9;
    }

    public BigDecimal getDpSum10() {
        return dpSum10;
    }

    public void setDpSum10(BigDecimal dpSum10) {
        this.dpSum10 = dpSum10;
    }

    public BigDecimal getDepositSum() {
        return depositSum;
    }

    public void setDepositSum(BigDecimal depositSum) {
        this.depositSum = depositSum;
    }

    public BigDecimal getIssueRate1() {
        return issueRate1;
    }

    public void setIssueRate1(BigDecimal issueRate1) {
        this.issueRate1 = issueRate1;
    }

    public BigDecimal getMinissuefee1() {
        return minissuefee1;
    }

    public void setMinissuefee1(BigDecimal minissuefee1) {
        this.minissuefee1 = minissuefee1;
    }

    public BigDecimal getDpPercent1() {
        return dpPercent1;
    }

    public void setDpPercent1(BigDecimal dpPercent1) {
        this.dpPercent1 = dpPercent1;
    }

    public BigDecimal getTelCharge1() {
        return telCharge1;
    }

    public void setTelCharge1(BigDecimal telCharge1) {
        this.telCharge1 = telCharge1;
    }

    public String getTelRmk1() {
        return telRmk1;
    }

    public void setTelRmk1(String telRmk1) {
        this.telRmk1 = telRmk1;
    }

    public String getRemark1() {
        return Remark1;
    }

    public void setRemark1(String remark1) {
        Remark1 = remark1;
    }

    public BigDecimal getIssueRate2() {
        return issueRate2;
    }

    public void setIssueRate2(BigDecimal issueRate2) {
        this.issueRate2 = issueRate2;
    }

    public BigDecimal getMinIssueFee2() {
        return minIssueFee2;
    }

    public void setMinIssueFee2(BigDecimal minIssueFee2) {
        this.minIssueFee2 = minIssueFee2;
    }

    public BigDecimal getTelCharge2() {
        return telCharge2;
    }

    public void setTelCharge2(BigDecimal telCharge2) {
        this.telCharge2 = telCharge2;
    }

    public String getTelRmk2() {
        return telRmk2;
    }

    public void setTelRmk2(String telRmk2) {
        this.telRmk2 = telRmk2;
    }

    public BigDecimal getAcFeeRate2() {
        return acFeeRate2;
    }

    public void setAcFeeRate2(BigDecimal acFeeRate2) {
        this.acFeeRate2 = acFeeRate2;
    }

    public BigDecimal getAcfeerate21() {
        return acfeerate21;
    }

    public void setAcfeerate21(BigDecimal acfeerate21) {
        this.acfeerate21 = acfeerate21;
    }

    public BigDecimal getAcfeerate22() {
        return acfeerate22;
    }

    public void setAcfeerate22(BigDecimal acfeerate22) {
        this.acfeerate22 = acfeerate22;
    }

    public BigDecimal getAcfeerate23() {
        return acfeerate23;
    }

    public void setAcfeerate23(BigDecimal acfeerate23) {
        this.acfeerate23 = acfeerate23;
    }

    public BigDecimal getDpPercent2() {
        return dpPercent2;
    }

    public void setDpPercent2(BigDecimal dpPercent2) {
        this.dpPercent2 = dpPercent2;
    }

    public BigDecimal getDpRate2() {
        return dpRate2;
    }

    public void setDpRate2(BigDecimal dpRate2) {
        this.dpRate2 = dpRate2;
    }

    public BigDecimal getIntrnalRate2() {
        return intrnalRate2;
    }

    public void setIntrnalRate2(BigDecimal intrnalRate2) {
        this.intrnalRate2 = intrnalRate2;
    }

    public String getRemark2() {
        return remark2;
    }

    public void setRemark2(String remark2) {
        this.remark2 = remark2;
    }

    public BigDecimal getDpPercent3() {
        return dpPercent3;
    }

    public void setDpPercent3(BigDecimal dpPercent3) {
        this.dpPercent3 = dpPercent3;
    }

    public BigDecimal getFeeRate3() {
        return feeRate3;
    }

    public void setFeeRate3(BigDecimal feeRate3) {
        this.feeRate3 = feeRate3;
    }

    public BigDecimal getAcFeeRate31() {
        return acFeeRate31;
    }

    public void setAcFeeRate31(BigDecimal acFeeRate31) {
        this.acFeeRate31 = acFeeRate31;
    }

    public BigDecimal getAcFeeRate32() {
        return acFeeRate32;
    }

    public void setAcFeeRate32(BigDecimal acFeeRate32) {
        this.acFeeRate32 = acFeeRate32;
    }

    public BigDecimal getAcFeeRate33() {
        return acFeeRate33;
    }

    public void setAcFeeRate33(BigDecimal acFeeRate33) {
        this.acFeeRate33 = acFeeRate33;
    }

    public BigDecimal getDiscntRate3() {
        return discntRate3;
    }

    public void setDiscntRate3(BigDecimal discntRate3) {
        this.discntRate3 = discntRate3;
    }

    public String getRemark3() {
        return remark3;
    }

    public void setRemark3(String remark3) {
        this.remark3 = remark3;
    }

    public BigDecimal getDpPercent4() {
        return dpPercent4;
    }

    public void setDpPercent4(BigDecimal dpPercent4) {
        this.dpPercent4 = dpPercent4;
    }

    public BigDecimal getIssueRate4() {
        return issueRate4;
    }

    public void setIssueRate4(BigDecimal issueRate4) {
        this.issueRate4 = issueRate4;
    }

    public BigDecimal getAcFeeRate4() {
        return acFeeRate4;
    }

    public void setAcFeeRate4(BigDecimal acFeeRate4) {
        this.acFeeRate4 = acFeeRate4;
    }

    public BigDecimal getNegoRate4() {
        return negoRate4;
    }

    public void setNegoRate4(BigDecimal negoRate4) {
        this.negoRate4 = negoRate4;
    }

    public BigDecimal getDiscntRate4() {
        return discntRate4;
    }

    public void setDiscntRate4(BigDecimal discntRate4) {
        this.discntRate4 = discntRate4;
    }

    public String getRemark4() {
        return remark4;
    }

    public void setRemark4(String remark4) {
        this.remark4 = remark4;
    }

    public BigDecimal getRate51() {
        return rate51;
    }

    public void setRate51(BigDecimal rate51) {
        this.rate51 = rate51;
    }

    public BigDecimal getRate52() {
        return rate52;
    }

    public void setRate52(BigDecimal rate52) {
        this.rate52 = rate52;
    }

    public BigDecimal getRate53() {
        return rate53;
    }

    public void setRate53(BigDecimal rate53) {
        this.rate53 = rate53;
    }

    public String getRemark5() {
        return remark5;
    }

    public void setRemark5(String remark5) {
        this.remark5 = remark5;
    }

    public BigDecimal getRate61() {
        return rate61;
    }

    public void setRate61(BigDecimal rate61) {
        this.rate61 = rate61;
    }

    public Integer getExpectDays() {
        return expectDays;
    }

    public void setExpectDays(Integer expectDays) {
        this.expectDays = expectDays;
    }

    public String getRemark6() {
        return remark6;
    }

    public void setRemark6(String remark6) {
        this.remark6 = remark6;
    }

    public BigDecimal getDpRate7() {
        return dpRate7;
    }

    public void setDpRate7(BigDecimal dpRate7) {
        this.dpRate7 = dpRate7;
    }

    public String getRemark7() {
        return remark7;
    }

    public void setRemark7(String remark7) {
        this.remark7 = remark7;
    }

    public String getCurrencycode() {
        return currencycode;
    }

    public void setCurrencycode(String currencycode) {
        this.currencycode = currencycode;
    }

    public String getGuaranteecond() {
        return guaranteecond;
    }

    public void setGuaranteecond(String guaranteecond) {
        this.guaranteecond = guaranteecond;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getApplyman() {
        return applyman;
    }

    public void setApplyman(String applyman) {
        this.applyman = applyman;
    }

    public Date getApplydate() {
        return applydate;
    }

    public void setApplydate(Date applydate) {
        this.applydate = applydate;
    }

    public String getSzno() {
        return szno;
    }

    public void setSzno(String szno) {
        this.szno = szno;
    }

    public String getBanknameabbr() {
        return banknameabbr;
    }

    public void setBanknameabbr(String banknameabbr) {
        this.banknameabbr = banknameabbr;
    }

    public String getUsedflag() {
        return usedflag;
    }

    public void setUsedflag(String usedflag) {
        this.usedflag = usedflag;
    }

    public String getSnapsno() {
        return snapsno;
    }

    public void setSnapsno(String snapsno) {
        this.snapsno = snapsno;
    }
}


