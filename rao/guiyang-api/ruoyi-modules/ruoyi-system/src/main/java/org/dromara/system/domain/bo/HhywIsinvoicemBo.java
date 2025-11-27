package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywIsinvoicem;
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
 * 国内销售开票主表业务对象 hhyw_isinvoicem
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Data
@AutoMapper(target = HhywIsinvoicem.class, reverseConvertGenerate = false)
public class HhywIsinvoicemBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 明细表ID
     */
    @NotNull(message = "明细表ID不能为空", groups = { EditGroup.class })
    private Long ISMId;

    /**
     * 关联主表ID
     */
    @NotNull(message = "关联主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long docentry;

    /**
     * 关联主表开票编号
     */
    @NotBlank(message = "关联主表开票编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ISInvoiceNo;

    /**
     * 品名
     */
    @NotBlank(message = "品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PdtName;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Quantity;

    /**
     * 含税单价
     */
    @NotNull(message = "含税单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal UnitCost;

    /**
     * 无税单价
     */
    @NotNull(message = "无税单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal UnitCostNt;

    /**
     * 无税金额
     */
    @NotNull(message = "无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal SubSumValue;

    /**
     * 税额
     */
    @NotNull(message = "税额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TaxtAmount;

    /**
     * 税率
     */
    @NotNull(message = "税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal taxrate;

    /**
     * 价税合计
     */
    @NotNull(message = "价税合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalAmount;

    /**
     * 系统时间
     */
    @NotNull(message = "系统时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    private String orderno;

    private Long settleno;

    private Integer orderid;

}
