package org.dromara.system.domain.bo;

import org.dromara.system.domain.IePurchasePay;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 国内采购合同-预计付款业务对象 IE_Purchase_pay
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@AutoMapper(target = IePurchasePay.class, reverseConvertGenerate = false)
public class IePurchasePayBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long MID;

    /**
     * 采购合同
     */
    @NotBlank(message = "采购合同不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pono;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date duepaydate;

    /**
     * 项目
     */
    @NotBlank(message = "项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rcvconame;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dueamount;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payybamount;

    /**
     * 美金金额
     */
    @NotNull(message = "美金金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payusdamount;

    /**
     * 人民币金额
     */
    @NotNull(message = "人民币金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payrmbamount;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String note;



}
