package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeCmpytinfot;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 付款明细选择单据对象
 *  @author Xsx
 *  @date 2025-09-11
 */
@Data
@ExcelIgnoreUnannotated
public class PayInvo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 单据号
     */
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;

    @JsonProperty("DeptId")
    private Long DeptId;

    @JsonProperty("empid1name")
    private String empid1name;



    @JsonProperty("GroupID")
    private String GroupID;

    @JsonProperty("deptName")
    private String deptName;

    @JsonProperty("teamid")
    private String teamid;

    @JsonProperty("teamtitle")
    private String teamtitle;

    @JsonProperty("empid1")
    private Integer empid1;


    @JsonProperty("EmployeeId")
    private String EmployeeId;

    @JsonProperty("EmployeeName")
    private String EmployeeName;

    @JsonProperty("employeeno")
    private String employeeno;

    @JsonProperty("CoNameE")
    private String CoNameE;

    @JsonProperty("CoNo")
    private String CoNo;

    @JsonProperty("InvoiceDate")
    private Date InvoiceDate;


    @JsonProperty("conamejc")
    private String conamejc;

    @JsonProperty("EMPName")
    private String EMPName;


    @JsonProperty("AUDITSTATU")
    private String AUDITSTATU;


    @JsonProperty("STATUS")
    private String STATUS;
    /**
     * 发票金额
     */
    @JsonProperty("TotalPrice")
    private String TotalPrice;


    @JsonProperty("CurrencyCode")
    private String CurrencyCode;
}
