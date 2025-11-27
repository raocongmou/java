package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class DecDeptVo implements Serializable {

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
     * 总额(原币)
     */
    private BigDecimal bgmoney;

    /**
     * 总额(本币)
     */
    private BigDecimal yearmonthmoney;


}
