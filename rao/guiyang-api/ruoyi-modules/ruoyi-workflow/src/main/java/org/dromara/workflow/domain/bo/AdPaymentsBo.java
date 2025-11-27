package org.dromara.workflow.domain.bo;

import org.dromara.workflow.domain.AdPayments;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 付款单流程审批业务对象 ad_payments
 *
 * @author Xsx
 * @date 2024-11-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AdPayments.class, reverseConvertGenerate = false)
public class AdPaymentsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 状态
     */
//    @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long docentry;

    /**
     * 付款单号
     */
    @NotBlank(message = "付款单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payno;

    /**
     * 应付金额
     */
    @NotNull(message = "应付金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dueamount;


}
