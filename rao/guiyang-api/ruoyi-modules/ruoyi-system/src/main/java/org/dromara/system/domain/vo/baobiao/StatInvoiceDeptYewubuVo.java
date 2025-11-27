package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@ExcelIgnoreUnannotated
public class StatInvoiceDeptYewubuVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * Count of distinct non-empty invoice numbers
     */
    private Integer invcnt;

    /**
     * Total sum of invoice amounts
     */
    private Double totalprice;

    /**
     * Department name retrieved from f_get_deptinfo function
     */
    private String deptname;

    /**
     * Count of distinct employees who created invoices in the department
     */
    private Integer empcnt;

    /**
     * Department ID (from GROUP BY clause)
     */
    private String deptId;

}
