package org.dromara.system.domain.bo;

import org.dromara.system.domain.IePaymentm;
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
 * 付款单子表业务对象 IE_PaymentM
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@AutoMapper(target = IePaymentm.class, reverseConvertGenerate = false)
public class IePaymentmBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long PaymentMID;

    /**
     * 付款单号
     */
    @NotBlank(message = "付款单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PayNo;

    /**
     * 付款项目（ie_table3x表的refobj = 'costfee')
     */
    @NotBlank(message = "付款项目（ie_table3x表的refobj = 'costfee')不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PayItem;

    /**
     * 付款单据名称
     */
    @NotBlank(message = "付款单据名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String KndDoc;

    /**
     * 付款单据号
     */
    @NotBlank(message = "付款单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String DocNo;

    /**
     * 应付款金额
     */
    @NotNull(message = "应付款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal DueSum;

    /**
     * 实付款金额
     */
    @NotNull(message = "实付款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AccSum;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contral;

    /**
     * 发票号
     */
    @NotBlank(message = "发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InvoicNo;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Deptid;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long GruopId;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Employeeid;

    /**
     * 货款标识（0：费用；1：货款）
     */
    @NotBlank(message = "货款标识（0：费用；1：货款）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AcctCode;

    /**
     * 付款类型（1：成本支出；0：利润支出）
     */
    @NotBlank(message = "付款类型（1：成本支出；0：利润支出）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String paytype;

    /**
     * 录入人
     */
    @NotNull(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date moddate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jzflag;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal jzamountrmb;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal jzamountyb;



}
