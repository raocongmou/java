package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywImpinvSetPayfee;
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
 * 结算单付款费用信息业务对象 hhyw_impinv_set_payfee
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@AutoMapper(target = HhywImpinvSetPayfee.class, reverseConvertGenerate = false)
public class HhywImpinvSetPayfeeBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 主表ID
     */
    @NotNull(message = "主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long settleid;

    /**
     * 主表结算单号
     */
    @NotBlank(message = "主表结算单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settleno;

    /**
     * 付款单号
     */
    @NotBlank(message = "付款单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payno;

    /**
     * 付款单明细ID
     */
    @NotNull(message = "付款单明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long paymentmid;

    /**
     * 原币金额
     */
    @NotNull(message = "原币金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount1;

    /**
     * CNY金额
     */
    @NotNull(message = "CNY金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount2;

    /**
     * 单据类型
     */
    @NotBlank(message = "单据类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 单据号
     */
    @NotBlank(message = "单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String docno;

    /**
     * 付款项目
     */
    @NotBlank(message = "付款项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payitem;

    /**
     * 付款日期
     */
    @NotNull(message = "付款日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date paydate;

    /**
     * 付款方式
     */
    @NotBlank(message = "付款方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String paymode;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 汇率
     */
    @NotNull(message = "汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 费用货款标识 0 费用 1 货款
     */
    @NotBlank(message = "费用货款标识 0 费用 1 货款不能为空", groups = { AddGroup.class, EditGroup.class })
    private String acctcode;

    /**
     * 收款单位编码
     */
    @NotBlank(message = "收款单位编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 收款单位名称
     */
    @NotBlank(message = "收款单位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custname;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 系统时间
     */
    @NotNull(message = "系统时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



}
