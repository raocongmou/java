package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywFinancesummary;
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
 * 进口资金台账业务对象 hhyw_financesummary
 *
 * @author Xsx
 * @date 2025-11-10
 */
@Data
@AutoMapper(target = HhywFinancesummary.class, reverseConvertGenerate = false)
public class HhywFinancesummaryBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行号（非自增）
     */
    @NotNull(message = "行号（非自增）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rowNumber;

    /**
     * 日期
     */
    @NotNull(message = "日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date recDate;

    /**
     * 往来单位
     */
    @NotBlank(message = "往来单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String coName;

    /**
     * 编码
     */
    @NotBlank(message = "编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rano;

    /**
     * 进口单据号
     */
    @NotBlank(message = "进口单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderNo;

    /**
     * 项目
     */
    @NotBlank(message = "项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemType;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyCode;

    /**
     * 收入金额
     */
    @NotNull(message = "收入金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntfeeSum;

    /**
     * 收入汇率
     */
    @NotNull(message = "收入汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal slexchRate;

    /**
     * 收入金额（RMB）
     */
    @NotNull(message = "收入金额（RMB）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntfeeaSum;

    /**
     * 支出金额
     */
    @NotNull(message = "支出金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dueAmount;

    /**
     * 支出汇率
     */
    @NotNull(message = "支出汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal zcexchRate;

    /**
     * 支出金额（RMB）
     */
    @NotNull(message = "支出金额（RMB）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dueAmountS;


    /**
     * 客户编码
     */
    @NotBlank(message = "客户编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeId;

    /**
     * 系统时间（默认当前时间）
     */
//    @NotNull(message = "系统时间（默认当前时间）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysDate;

    @NotNull(message = "收支类型", groups = { AddGroup.class, EditGroup.class })
    private String szType;

    @NotNull(message = "租户id", groups = { AddGroup.class, EditGroup.class })
    private String tenantId;

    /**
     * 合作方名称
     */
    private String employeeName;

    private Long deptId;

    private Long saleperSon;


    /**
     * 冻结
     */
    private Long JGCityID;


    /**
     * 指定单证员
     */
    private String Strength;

    /**
     * 指定结算员
     */
    private Long JobDutyID;

    /**
     * 委托方级别
     */

    private String FirstName;


    private String objectno;

}
