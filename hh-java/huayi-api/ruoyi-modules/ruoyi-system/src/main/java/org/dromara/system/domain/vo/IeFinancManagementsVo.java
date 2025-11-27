package org.dromara.system.domain.vo;

import cn.hutool.core.util.NumberUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.IeFinancManagements;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 融资管理主视图对象 ie_financ_managements
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeFinancManagements.class)
public class IeFinancManagementsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 融资编号
     */
    @ExcelProperty(value = "融资编号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 还款状态（0：未还款；1：部分还款；2：全部还款）
     */
    @ExcelProperty(value = "还款状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=：未还款；1：部分还款；2：全部还款")
    @JsonProperty("paystatus")
    private String paystatus;

    /**
     * 融资类型（XYZ：信用证融资；XB：信保融资；XY：信用融资）
     */
    @ExcelProperty(value = "融资类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "X=YZ：信用证融资；XB：信保融资；XY：信用融资")
    @JsonProperty("finatype")
    private String finatype;

    /**
     * 融资日期
     */
    @ExcelProperty(value = "融资日期")
    @JsonProperty("startdate")
    private Date startdate;

    /**
     * 到期日期
     */
    @ExcelProperty(value = "到期日期")
    @JsonProperty("enddate")
    private Date enddate;

    /**
     * 融资金额
     */
    @ExcelProperty(value = "融资金额")
    @JsonProperty("amount1")
    private String amount1;




    /**
     * 融资月利率
     */
    @ExcelProperty(value = "融资月利率")
    @JsonProperty("finamonrate")
    private String finamonrate;

    public void setFinamonrate(BigDecimal finamonrate) {
        if(finamonrate == null){
            this.finamonrate = "0";
        }else {
            this.finamonrate = NumberUtil.decimalFormat("#.########", finamonrate);
        }
    }

    /**
     * 融资利息
     */
    @ExcelProperty(value = "融资利息")
    @JsonProperty("amount2")
    private String amount2;


    /**
     * 融资本加息
     */
    @ExcelProperty(value = "融资本加息")
    @JsonProperty("financingInterest")
    private String financingInterest;


    /**
     * 还款本加息
     */
    @ExcelProperty(value = "还款本加息")
    @JsonProperty("payamountInterest")
    private String payamountInterest;

    /**
     * 还款金额
     */
    @ExcelProperty(value = "还款金额")
    @JsonProperty("payamount")
    private String payamount;

    @ExcelProperty(value = "未还款金额")
    private String unPayAmount;

    /**
     * 还款利息
     */
    @ExcelProperty(value = "还款利息")
    @JsonProperty("payamtrest")
    private String payamtrest;

    /**
     * 年化利率
     */
    @ExcelProperty(value = "年化利率")
    @JsonProperty("finayearrate")
    private String finayearrate;

    /**
     * 资金成本
     */
    @ExcelProperty(value = "资金成本")
    @JsonProperty("amount3")
    private String amount3;

    /**
     * 实际融资收益
     */
    @ExcelProperty(value = "实际融资收益")
    @JsonProperty("amount4")
    private String amount4;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeno")
    private String employeeno;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 业务员名称
     */
    @ExcelProperty(value = "业务员名称")
    @JsonProperty("employeename")
    private String employeename;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 部门名称
     */
    @ExcelProperty(value = "部门名称")
    @JsonProperty("deptname")
    private String deptname;

    /**
     * 所属团队
     */
    @ExcelProperty(value = "所属团队")
    @JsonProperty("teamid")
    private Long teamid;


    @ExcelProperty(value = "所属团队")
    @JsonProperty("deptTeam")
    private String deptTeam;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("empid")
    private Long empid;

    @ExcelProperty(value = "录入人名称")
    @JsonProperty("empname")
    private String empname;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("docdate")
    private Date docdate;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 审批人
     */
    @ExcelProperty(value = "审批人")
    @JsonProperty("auditman")
    private Long auditman;

    /**
     * 审批日期
     */
    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    public void setAmount1(BigDecimal amount1) {
        if(amount1 == null){
            this.amount1 = "0";
        }else {
        this.amount1 = NumberUtil.decimalFormat("#.########", amount1);}
    }

    public void setAmount2(BigDecimal amount2) {
        if(amount2 == null){
            this.amount2 = "0";
        }else {
        this.amount2 = NumberUtil.decimalFormat("#.########", amount2);}
    }





    public void setPayamount(BigDecimal payamount) {
        if(payamount == null){
            this.payamount = "0";
        }else {
        this.payamount = NumberUtil.decimalFormat("#.########", payamount);}
    }

    public void setPayamtrest(BigDecimal payamtrest) {
        if(payamtrest == null){
            this.payamtrest = "0";
        }else {
        this.payamtrest = NumberUtil.decimalFormat("#.########", payamtrest);}
    }

    public void setFinayearrate(BigDecimal finayearrate) {
        if(finayearrate == null){
            this.finayearrate = "0";
        }else {
        this.finayearrate = NumberUtil.decimalFormat("#.########", finayearrate);}
    }

    public void setAmount3(BigDecimal amount3) {
        if(amount3 == null){
            this.amount3 = "0";
        }else {
        this.amount3 = NumberUtil.decimalFormat("#.########", amount3);}
    }

    public void setAmount4(BigDecimal amount4) {
        if(amount4 == null){
            this.amount4 = "0";
        }else {
        this.amount4 = NumberUtil.decimalFormat("#.########", amount4);}
    }
}
