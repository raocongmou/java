package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class StatSettleDeptVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 部门名称
     */
    private String deptname;

    /**
     * 货币代码
     */
    private String currencycode;

    /**
     * 收汇总额
     */
    private BigDecimal shmoney;

    /**
     * 收汇总额(按汇率计算后)
     */
    private BigDecimal yearmonthmoney;


}
