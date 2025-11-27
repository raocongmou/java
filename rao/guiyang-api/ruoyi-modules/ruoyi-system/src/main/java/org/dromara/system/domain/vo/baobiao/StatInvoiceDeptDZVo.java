package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class StatInvoiceDeptDZVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private Integer invcnt;
    private Integer credcnt;
    private Integer emplcnt;

    // Sum of total prices
    private Double totalprice;
    private String empname;

}
