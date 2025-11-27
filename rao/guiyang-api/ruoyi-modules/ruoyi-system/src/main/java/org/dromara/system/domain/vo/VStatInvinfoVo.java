package org.dromara.system.domain.vo;

import org.dromara.system.domain.VStatInvinfo;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 开票信息视图对象 v_stat_invinfo
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = VStatInvinfo.class)
public class VStatInvinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String invoiceNo;
    private String deptId;          // From d2.deptname
    private String deptname;
    private String teamId;
    private String invEmployeeId;  // Original EmployeeID from IE_INVOICES
    private String invEmpId;        // Original EmployeeID from IE_INVOICES (duplicate?)
    private String employeeId;      // From e2.Employeename
    private String employeeNo;      // From e2.employeeno
    private Date exportDate;        // Cast as date
    private BigDecimal totalPrice;
    private BigDecimal totalPriceA;
    private Date sbDate;
    private Integer nokpDays;       // DATEDIFF result
    private String nokp;            // Categorized days (0-30天, 31-60天, etc.)
    private String confirmNo;
    private String empId;           // From e1.employeename
    private String jsempid;         // From e3.employeename
    private String jsemployeeid;    // From e3.employeeid
    private String inputDeptId;     // From d1.deptname
    private String coNameE;
    private String status;
    private String auditStatus;     // From auditstatu
    private String agentType;       // Translated to 是/否
    private String recFlagName;     // Translated to 是/否
    private Integer recFlag;
    private String recConfirmEmpid;
    private Date recConfirmDate;
    private String currencyCode;
    private String ishx;            // 是/否 for foreign imports
    private String isjs;            // 是/否 for settlement
    private String ists;            // 是/否 for drawback
    private Date invoiceDate;
    private String auditStatu;      // Translated status descriptions
    private String hxbs;            // 是/否 for confirmation
    private String refranceno;
    private Date invTakeoverDate;
    private Date finTakeoverDate;
    private String country;


}
