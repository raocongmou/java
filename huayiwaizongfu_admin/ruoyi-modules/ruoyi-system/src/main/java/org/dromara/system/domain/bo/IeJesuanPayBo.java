package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeJesuanPay;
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
 * 出口结算单付款信息业务对象 ie_jesuan_pay
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeJesuanPay.class, reverseConvertGenerate = false)
public class IeJesuanPayBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long MID;

    /**
     * 主表主键
     */
    @NotNull(message = "主表主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long SID;

    /**
     * 付款明细id
     */
    @NotNull(message = "付款明细id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long PaymentMID;

    /**
     * 付款单号
     */
    @NotBlank(message = "付款单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payno;

    /**
     * 付款日期
     */
    @NotNull(message = "付款日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date duepaydate;

    /**
     * 收款单位
     */
    @NotBlank(message = "收款单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rcvconame;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 折RMB汇率
     */
    @NotNull(message = "折RMB汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 1
     */
    @NotNull(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dueamount;

    /**
     * 1
     */
    @NotNull(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payybamount;

    /**
     * 1
     */
    @NotNull(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payrmbamount;

    /**
     * 1
     */
    @NotBlank(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String note;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jzflag;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;



    private String companyno;
}
