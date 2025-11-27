package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class IeProtocollocExcelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelIgnore
    @JsonProperty("protocolID")
    private Long protocolID;

    @ExcelProperty(value = "录入时间")
    private String inputDateStr;

    /**
     * 协议号
     */
    @ExcelProperty(value = "协议号")
    @JsonProperty("protocolNo")
    private String protocolNo;

    /**
     * 结算方式
     */
    @ExcelProperty(value = "结算方式")
    @JsonProperty("jstype")
    private String jstype;

    /**
     * 手续费率
     */
    @ExcelProperty(value = "手续费率")
    @JsonProperty("sxfrate")
    private BigDecimal sxfrate;

    /**
     * 基准汇率
     */
    @ExcelProperty(value = "基准汇率")
    @JsonProperty("jzrate")
    private BigDecimal jzrate;

    /**
     * 业务员姓名
     */
    @ExcelProperty(value = "合作方")
    @JsonProperty("EmployeeName")
    private String EmployeeName;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeNo")
    private String employeeNo;

    /**
     * 部门名称
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("DeptName")
    private String DeptName;

    /**
     * 委托开始日期
     */
    @ExcelIgnore
    @JsonProperty("begindate")
    private Date begindate;

    /**
     * 委托结束日期
     */
    @ExcelIgnore
    @JsonProperty("enddate")
    private Date enddate;


    @ExcelProperty(value = "委托开始日期")
    private String begindateStr;

    @ExcelProperty(value = "委托结束日期")
    private String enddateStr;

    /**
     * 最低服务费
     */
    @ExcelProperty(value = "最低服务费")
    @JsonProperty("minagentfee")
    private BigDecimal minagentfee;

    /**
     * 期初余额
     */
    @ExcelProperty(value = "期初余额")
    @JsonProperty("yeamount")
    private BigDecimal yeamount;

    /**
     * 公司抬头简称
     */
    @ExcelProperty(value = "公司抬头简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 录入者姓名
     */
    @ExcelProperty(value = "录入者")
    @JsonProperty("EmpName")
    private String EmpName;

    @ExcelProperty(value = "退税率")
    private BigDecimal DTRA;

    @ExcelProperty(value = "汇比")
    private BigDecimal OtherRate;

    @ExcelProperty(value = "征税率")
    private BigDecimal atr;

    @ExcelProperty(value = "单证员")
    private String docName;

    @ExcelProperty(value = "结算员")
    private String payName;

    /**
     * 佣金率
     */
    @ExcelProperty(value = "佣金率")
    @JsonProperty("commrate")
    private BigDecimal commrate;

    /**
     * 实收费率
     */
    @ExcelProperty(value = "实收费率")
    @JsonProperty("feerate")
    private BigDecimal feerate;

    /**
     * 录入时间
     */
    @ExcelIgnore
    @JsonProperty("Inputdate")
    private Date Inputdate;

    /**
     * 业务员
     */
    @ExcelIgnore
    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     * 录入者
     */
    @ExcelIgnore
    @JsonProperty("EmpID")
    private Long EmpID;
}
