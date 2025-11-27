package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class BaobiaoCountryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 部门名称/国家名称
     */
    private String countrynamec;

    /**
     * 员工姓名
     */
    private String employeename;

    /**
     * 员工编号
     */
    private String employeeno;

    /**
     * 客户简称
     */
    private String conamejc;

    /**
     * 员工姓名(别名)
     */
    private String empname;

    /**
     * 员工部门
     */
    private String empdept;

    /**
     * 代账员工姓名
     */
    private String dzempname;

    /**
     * 代账部门名称
     */
    private String dzdeptname;

    /**
     * 货币代码
     */
    private String currencycode;

    /**
     * 总额(原币)
     */
    private BigDecimal bgmoney;

    /**
     * 总额(本币)
     */
    private BigDecimal yearmonthmoney;


}
