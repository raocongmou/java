package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@ExcelIgnoreUnannotated
public class ConsignerInvDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;                   // 记录号ID
    private Integer empid;                  // 员工ID
    private Integer deptid;                 // 部门id
    private String deptname;                // 部门名称
    private Integer employeeid;             // 业务员id
    private String employeename;            // 业务员名称
    private Date wldate;           // 往来日期
    private String wlconame;                // 往来单位
    private String wlno;                    // 往来单据
    private String wlitem;                  // 往来项目
    private String srcurrencycode;          // 付款币种
    private BigDecimal sramount;            // 付款金额(原币)
    private BigDecimal srexchangerate;      // 付款汇率
    private BigDecimal sramountrmb;         // 付款本位币
    private String zccurrencycode;          // 增值税币种
    private BigDecimal zcamount;            // 增值税金额
    private BigDecimal zcexchangerate;      // 增值税汇率
    private BigDecimal zcamountrmb;         // 增值税本位币
    private BigDecimal yeamount;            // 余额
    private BigDecimal lryeamount;          // 余额1
    private String note;                    // 备注
    private String flag;                    // 标志
    private String invoiceno;               // 出口发票号
    private String wlcustno;                // 往来客户编码


}
