package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class BaobiaoAgenttaxVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String coid;
    private String custno;
    private String dateField;  // 根据type不同，可能是iedate或taxdate
    private BigDecimal tsamoun;
    private String jsname;
    private String dzname;
    private String deptname;


}
