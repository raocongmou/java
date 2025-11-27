package org.dromara.system.domain.vo;

import cn.hutool.core.util.NumberUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.Digits;
import lombok.Data;
import org.dromara.system.domain.IeForwardsets;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 远期结汇视图对象 ie_forwardsets
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeForwardsets.class)
public class IeForwardsetsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 远结编号
     */
    @ExcelProperty(value = "远结编号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 交割状态
     */
    @ExcelProperty(value = "交割状态")
    @JsonProperty("setstatus")
    private String setstatus;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 锁汇日期
     */
    @ExcelProperty(value = "锁汇日期")
    @JsonProperty("lockdate")
    @JsonFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    private Date lockdate;

    /**
     * 锁汇币种
     */
    @ExcelProperty(value = "锁汇币种")
    @JsonProperty("lockcurrencycode")
    private String lockcurrencycode;

    /**
     * 锁汇金额
     */
    @ExcelProperty(value = "锁汇金额")
    @JsonProperty("lockamount")
    private BigDecimal lockamount;

    /**
     * 锁汇汇率
     */
    @ExcelProperty(value = "锁汇汇率")
    @JsonProperty("lockexchrate")
    @Digits(integer = 13, fraction = 6)
    private BigDecimal lockexchrate;

    /**
     * 保证金比例
     */
    @ExcelProperty(value = "保证金比例")
    @JsonProperty("marginrate")
    private String marginrate;


    public void setMarginrate(BigDecimal marginrate) {
        if(marginrate == null){
            this.marginrate = "0";
        }else {
            this.marginrate = NumberUtil.decimalFormat("#.########", marginrate);
        }
    }


    /**
     * 保证金金额
     */
    @ExcelProperty(value = "保证金金额")
    @JsonProperty("marginamount")
    private BigDecimal marginamount;

    /**
     * 到期类型
     */
    @ExcelProperty(value = "到期类型")
    @JsonProperty("settype")
    private String settype;

    /**
     * 到期起始日
     */
    @ExcelProperty(value = "到期起始日")
    @JsonProperty("sdate")
    @JsonFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    private Date sdate;

    /**
     * 到期终止日
     */
    @ExcelProperty(value = "到期终止日")
    @JsonProperty("edate")
    @JsonFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    private Date edate;

    /**
     * 远结类型
     */
    @ExcelProperty(value = "远结类型")
    @JsonProperty("fartype")
    private String fartype;

    /**
     * 已交割金额
     */
    @ExcelProperty(value = "已交割金额")
    @JsonProperty("payamount")
    private BigDecimal payamount;

    /**
     * 已释放保证金金额
     */
    @ExcelProperty(value = "已释放保证金金额")
    @JsonProperty("marginrelamt")
    private BigDecimal marginrelamt;

    /**
     * 团队
     */
    @ExcelProperty(value = "团队")
    @JsonProperty("teamid")
    private Long teamid;

    /**
     * 团队名称
     */
    @ExcelProperty(value = "团队名称")
    @JsonProperty("deptTeam")
    private String deptTeam;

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
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 制单人名称
     */
    @ExcelProperty(value = "制单人名称")
    @JsonProperty("empname")
    private String empname;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeno")
    private String employeeno;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("docdate")
    private Date docdate;


    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;



    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("refno1")
    private String refno1;


}
