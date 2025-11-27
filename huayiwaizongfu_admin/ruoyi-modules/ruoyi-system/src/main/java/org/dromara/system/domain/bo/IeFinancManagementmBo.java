package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeFinancManagementm;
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
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;

/**
 * 还款明细业务对象 ie_financ_managementm
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@AutoMapper(target = IeFinancManagementm.class, reverseConvertGenerate = false)
public class IeFinancManagementmBo {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 融资管理id
     */
    @NotNull(message = "融资管理id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fpkid;

    /**
     * 融资编号
     */
    @NotBlank(message = "融资编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String docno;

    /**
     * 实际还款日
     */
    @NotNull(message = "实际还款日不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paydate;

    /**
     * 还款金额
     */
    @NotNull(message = "还款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payamount;

    /**
     * 还款利息
     */
    @NotNull(message = "还款利息不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payamtrest;

    /**
     * 资金成本
     */
    @NotNull(message = "资金成本不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal costamt;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 付款单id
     */
    @NotNull(message = "付款单id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long paysid;

    /**
     * 付款单号
     */
    @NotBlank(message = "付款单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payno;

    /**
     * $column.columnComment
     */
    private Long flag1;

    /**
     * $column.columnComment
     */
    private Long flag2;

    /**
     * $column.columnComment
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sysdate;


    /**
     * 实际融资收益
     */
    private BigDecimal incomeFinancing;



}
