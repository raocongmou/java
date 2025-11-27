package org.dromara.workflow.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 付款单流程审批对象 ad_payments
 *
 * @author Xsx
 * @date 2024-11-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ad_payments")
public class AdPayments extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 状态
     */
    private String status;

    /**
     * 主键
     */
    private Long docentry;

    /**
     * 付款单号
     */
    private String payno;

    /**
     * 应付金额
     */
    private Long dueamount;


}
