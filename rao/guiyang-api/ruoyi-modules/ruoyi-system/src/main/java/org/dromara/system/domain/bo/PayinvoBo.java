package org.dromara.system.domain.bo;

import lombok.Data;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.util.Date;

@Data
public class PayinvoBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 发票号
     */
    private String InvoiceNo;


    /**
     * 审批状态
     */
    private String AUDITSTATU;


    /**
     * 制作日期
     */
    private Date InvoiceDate;


    private String EmployeeName;


    /**
     * 客户
     */
    private Long EmployeeId;


    /**
     * 执行状态
     */
    private String STATUS;
}
