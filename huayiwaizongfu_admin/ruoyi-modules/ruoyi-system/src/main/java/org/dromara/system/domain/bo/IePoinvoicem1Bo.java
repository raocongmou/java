package org.dromara.system.domain.bo;

import org.dromara.system.domain.IePoinvoicem1;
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
 * 采购发票商品表业务对象 IE_PoinvoiceM1
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Data
@AutoMapper(target = IePoinvoicem1.class, reverseConvertGenerate = false)
public class IePoinvoicem1Bo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * POMId
     */
    @NotNull(message = "POMId不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long POMId;

    /**
     * POInvoiceNo
     */
    @NotBlank(message = "POInvoiceNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String POInvoiceNo;

    /**
     * PONo
     */
    @NotBlank(message = "PONo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PONo;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsId;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsNo;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalAmount;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Postateflag;

    /**
     * invoiceno
     */
    @NotBlank(message = "invoiceno不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String confirmno;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long consignid;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtname;

    /**
     * pdtcodec
     */
    @NotBlank(message = "pdtcodec不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtcodec;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal notequantity;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String noteuom;

    /**
     * noteamount
     */
    @NotNull(message = "noteamount不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal noteamount;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal appquantity;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String appuom;

    /**
     * dtra
     */
    @NotNull(message = "dtra不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtra;

    /**
     * atr
     */
    @NotNull(message = "atr不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal jsamount;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal seamount;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dzflag;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long invmid;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long serverflag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fpDm;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fpHm;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long detailno;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gno;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryid;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long poinvmPkid;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taxflag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxcode;



}
