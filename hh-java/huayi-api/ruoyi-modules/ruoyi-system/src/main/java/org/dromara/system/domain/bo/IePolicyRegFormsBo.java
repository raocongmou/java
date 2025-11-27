package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IePolicyRegForms;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 保单登记业务对象 ie_policy_reg_forms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = IePolicyRegForms.class, reverseConvertGenerate = false)
public class IePolicyRegFormsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 单据号
     */
    private String docno;

    /**
     * 保险公司
     */
    @NotBlank(message = "保险公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 保险公司名称
     */
    @NotBlank(message = "保险公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custname;

    /**
     * 保单发票号码
     */
    private String poinvno;

    /**
     * 发票号码
     */
    @NotBlank(message = "发票号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * 保单号
     */
    private String pono;

    /**
     * 投保币种
     */
    private String currencycode;

    /**
     * 投保金额
     */
    private BigDecimal amount1;

    /**
     * 最终扣费
     */
    private BigDecimal amount2;

    /**
     * 单证员
     */
    @NotNull(message = "单证员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 扣费日期
     */
    @NotNull(message = "扣费日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date feedate;

    /**
     * 制单日期
     */
    @NotNull(message = "制单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date docdate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 投保金额范围区间
     */
    private BigDecimal beginamount1;
    private BigDecimal endamount1;

    /**
     * 最终扣费范围区间
     */
    private BigDecimal beginamount2;
    private BigDecimal endamount2;
}
