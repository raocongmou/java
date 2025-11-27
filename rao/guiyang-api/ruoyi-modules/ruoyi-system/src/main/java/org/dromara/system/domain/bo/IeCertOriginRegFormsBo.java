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
import org.dromara.system.domain.IeCertOriginRegForms;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 产地登记业务对象 ie_cert_origin_reg_forms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = IeCertOriginRegForms.class, reverseConvertGenerate = false)
public class IeCertOriginRegFormsBo extends MyBaseEntity{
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
     * 签发日期
     */
    @NotNull(message = "签发日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date signdate;

    /**
     * 原产地证号
     */
    private String certorino;

    /**
     * 证书号
     */
    private String certno;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 发票号码
     */
    @NotBlank(message = "发票号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * 应付（成本）
     */
    private BigDecimal amount1;

    /**
     * 应收（收入）
     */
    private BigDecimal amount2;

    private Long employeeid;

    /**
     * 业务员编码
     */
    @NotBlank(message = "业务员编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String employeeno;

    /**
     * 单证员
     */
    @NotNull(message = "单证员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid1;

    /**
     * 制单人
     */
    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 制证人
     */
    @NotNull(message = "制证人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long printman;

    /**
     * 备注
     */
    private String remark;

    /**
     * 应付（成本）范围区间
     */
    private BigDecimal beginamount1;
    private BigDecimal endamount1;

    /**
     * 应收（收入）范围区间
     */
    private BigDecimal beginamount2;
    private BigDecimal endamount2;
}
