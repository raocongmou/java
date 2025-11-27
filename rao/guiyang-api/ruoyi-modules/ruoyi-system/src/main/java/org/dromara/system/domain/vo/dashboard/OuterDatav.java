package org.dromara.system.domain.vo.dashboard;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 外部用户驾驶舱数据列表
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@ExcelIgnoreUnannotated
public class OuterDatav implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;                   // 行ID
    private Integer employeeid;          // 业务员ID
    private String employeeno;          // 业务员编码
    private String employeename;        // 业务员名称
    private String invoiceno;           // 出口发票号
    private String currencycode;        // 币种
    private BigDecimal amountBg;        // 报关金额
    private Date sbdate;       // 申报日期
    private Date exportdate;   // 出口日期
    private String bgstatus;            // 报关状态编码
    private String bgstatusname;        // 报关状态名称
    private String wlstatus;            // 物流状态
    private Date poinvdate;    // 采购发票日期
    private Date podate;       // 通知日期
    private String messinfo;            // 提示信息
    private Integer flag;

}
