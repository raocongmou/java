package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@ExcelIgnoreUnannotated
public class StatInvoiceDeptKehuVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // Number of distinct invoices (excluding empty invoice numbers)
    private Integer invcnt;

    // Sum of total prices
    private Double totalprice;

    // Average price per invoice (rounded to 2 decimals)
    private Double avgprice;

    // Employee ID
    private String employeeId;

    // Department name
    private String deptname;

    // Employee number
    private String employeeno;

    // Employee name (from strength field)
    private String empname;

    // Job duty name
    private String employeenameJs;

    // Department ID (from grouping, not selected but useful)
    private String deptId;

    // Strength field (from grouping, not selected but useful)
    private String strength;

    // Job duty ID (from grouping, not selected but useful)
    private String jobdutyid;

    private String employeename;



}
