package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class SettleDeptEmpVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private String deptname;
    @ExcelProperty(value = "客户编号")
    private String employeename;
    @ExcelProperty(value = "客户")
    private String employeeno;
    private String empname;
    private String empdept;
    private String dzempname;
    private String dzdeptname;
    private String currencycode;
    private BigDecimal shmoney;
    private BigDecimal yearmonthmoney;

}
