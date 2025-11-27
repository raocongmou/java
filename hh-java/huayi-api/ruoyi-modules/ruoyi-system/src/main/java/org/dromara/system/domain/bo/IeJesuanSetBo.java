package org.dromara.system.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.IeJesuanSet;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 出口结算单收汇信息业务对象 ie_jesuan_set
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeJesuanSet.class, reverseConvertGenerate = false)
public class IeJesuanSetBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long MID;

    /**
     * 关联主表主键
     */
    @NotNull(message = "关联主表主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long SID;

    /**
     * 关联的收汇水单明细主键
     */
    @NotNull(message = "关联的收汇水单明细主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 关联的收汇水单主键
     */
    @NotNull(message = "关联的收汇水单主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fpkid;

    /**
     * 收汇单号
     */
    @NotBlank(message = "收汇单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settlementno;

    /**
     * 结汇日期
     */
    @NotNull(message = "结汇日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date settlementdate;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 折RMB汇率
     */
    @NotNull(message = "折RMB汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchangerate;

    /**
     * 入账金额(原币)
     */
    @NotNull(message = "入账金额(原币)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal settlementmoney;

    /**
     * 折USD汇率
     */
    @NotNull(message = "折USD汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal abroadcharge;

    /**
     * 结算金额(原币)
     */
    @NotNull(message = "结算金额(原币)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal setybamount;

    /**
     * 结算金额(USD)
     */
    @NotNull(message = "结算金额(USD)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal setusdamount;

    /**
     * 结算金额(人民币)
     */
    @NotNull(message = "结算金额(人民币)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal setrmbamount;

    /**
     * 摘要
     */
    @NotBlank(message = "摘要不能为空", groups = { AddGroup.class, EditGroup.class })
    private String note;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jzflag;


    /**
     * 付款公司
     */
    private String cmpid;
    /**
     * 国别
     */
    private String countryname;


}
