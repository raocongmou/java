package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class BaobiaoInvvipVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String deptname;         // 部门名称
    private String employeename;     // 员工姓名
    private String employeeno;       // 员工编号
    private String empname;          // 员工姓名(可能是直接上级)
    private String dzempname;        // 代账员工姓名
    private String dzdeptname;       // 代账部门名称
    private BigDecimal yearmonthmoney; // 年月总额


}
