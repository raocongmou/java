package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywCriditletter;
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
 * 信用证资料业务对象 hhyw_criditletter
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@AutoMapper(target = HhywCriditletter.class, reverseConvertGenerate = false)
public class HhywCriditletterBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信用证金额
     */
    @NotBlank(message = "信用证金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount;

    /**
     * 申请日期
     */
    @NotNull(message = "申请日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date issuedate;

    /**
     * 信用证有效日期
     */
    @NotNull(message = "信用证有效日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date expireddate;

    /**
     * 信用证天数
     */
    @NotBlank(message = "信用证天数不能为空", groups = { AddGroup.class, EditGroup.class })
    private String paydaysdesc;

    /**
     * 开证银行
     */
    @NotBlank(message = "开证银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String appbank;

    /**
     * 申请人账号
     */
    @NotBlank(message = "申请人账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String amountno;

    /**
     * 通知银行
     */
    @NotBlank(message = "通知银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String advisingbank;

    /**
     * 议付银行
     */
    @NotBlank(message = "议付银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String negobank;

    /**
     * 信用证号
     */
    @NotNull(message = "信用证号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String creditno;

    /**
     * 开证日期
     */
    @NotNull(message = "开证日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date criditdate;

    /**
     * 执行状态
     */
    @NotBlank(message = "执行状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 商品有关描述
     */
    @NotBlank(message = "商品有关描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String apptext;

    /**
     * 所需单据描述
     */
    @NotBlank(message = "所需单据描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String apptext1;

    /**
     * 信用证其他描述
     */
    @NotBlank(message = "信用证其他描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String criditdesc;

    /**
     * 主表记录ID
     */
    @NotNull(message = "主表记录ID不能为空", groups = { EditGroup.class })
    private Long impnoticsid;

    /**
     * 开证银行代码
     */
    @NotBlank(message = "开证银行代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankcode;

    private Long pkid;

}
