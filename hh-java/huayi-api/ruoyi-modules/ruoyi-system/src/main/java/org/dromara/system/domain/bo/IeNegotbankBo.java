package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeNegotbank;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 【请填写功能名称】业务对象 IE_NegotBank
 *
 * @author Xsx
 * @date 2025-01-27
 */
@Data
@AutoMapper(target = IeNegotbank.class, reverseConvertGenerate = false)
public class IeNegotbankBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 银行简称
     */
    @NotBlank(message = "银行简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String NegoBankAbb;

    /**
     * 银行中文全称
     */
    @NotBlank(message = "银行中文全称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Kembm;

    /**
     * 银行英文全称
     */
    @NotBlank(message = "银行英文全称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String NegoBankNameC;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String NegoBankNameE;

    /**
     * 使用标志
     */
    @NotBlank(message = "使用标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UsageFlag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contral;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode;

    /**
     * 授信额度
     */
    @NotNull(message = "授信额度不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal CriditSum;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long CSDate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Deposit;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DPDate;

    /**
     * 信用贷款可证
     */
    @NotBlank(message = "信用贷款可证不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CSflag;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal DPinterest;

    /**
     * 银行账号
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accountNo;

    /**
     * 所属银行
     */
    @NotBlank(message = "所属银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownbank;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 多字段模糊查询
     */
    private String keywords;


}
