package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@ExcelIgnoreUnannotated
public class StatInvoiceDeptJSVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    // Number of distinct invoices (excluding empty invoice numbers)
    private Integer invcnt;

    // Number of distinct credit notes (excluding empty credit numbers)
    private Integer credcnt;

    // Count of distinct employees with employeetypeid = 20
    private Integer emplcnt;

    // Sum of total prices
    private Double totalprice;

    // Job duty ID (grouping field)
    @JsonProperty("JobDutyID")
    private String JobDutyID;

    private String empname;

}
