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
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsId;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsNo;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalAmount;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Postateflag;

    /**
     * invoiceno
     */
    @NotBlank(message = "invoiceno不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String confirmno;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long consignid;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtname;

    /**
     * pdtcodec
     */
    @NotBlank(message = "pdtcodec不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtcodec;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal notequantity;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String noteuom;

    /**
     * noteamount
     */
    @NotNull(message = "noteamount不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal noteamount;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal appquantity;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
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
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal jsamount;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal seamount;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dzflag;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long invmid;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long serverflag;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fpDm;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fpHm;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long detailno;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gno;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryid;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long poinvmPkid;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taxflag;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxcode;



}
