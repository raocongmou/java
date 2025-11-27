package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeInsurratet;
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
 * 保险公司保险费率业务对象 IE_InsurRateT
 *
 * @author skype
 * @date 2025-03-10
 */
@Data
@AutoMapper(target = IeInsurratet.class, reverseConvertGenerate = false)
public class  IeInsurratetBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long InsurRateID;

    /**
     * 保险公司号
     */
    @NotBlank(message = "保险公司号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurCoNo;

    /**
     * 保险险种
     */
    @NotBlank(message = "保险险种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurType;

    /**
     * 保险地区
     */
    @NotBlank(message = "保险地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurRegion;

    /**
     * 被保货物
     */
    @NotBlank(message = "被保货物不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurGoods;

    /**
     * 保险费率
     */
    @NotNull(message = "保险费率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal InsurRate;

    /**
     * $column.columnComment
     */
//    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal CompensateRate;

    /**
     * 保险条款
     */
    @NotBlank(message = "保险条款不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurTerm;

    /**
     * 备忘录
     */
    @NotBlank(message = "备忘录不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;



}
