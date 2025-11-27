package org.dromara.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 进口资金台账对象 hhyw_financesummary
 *
 * @author Xsx
 * @date 2025-11-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_financesummary")
public class HhywFinancesummary extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行号
     */
    @TableId(value = "rowNumber", type = IdType.AUTO)
    private Long rowNumber;

    /**
     * 日期
     */
    @TableField("recDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date recDate;

    /**
     * 往来单位
     */
    @TableField("coName")
    private String coName;

    /**
     * 编码
     */
    @TableField("rano")
    private String rano;

    /**
     * 进口单据号
     */
    @TableField("orderNo")
    private String orderNo;

    /**
     * 项目
     */
    @TableField("itemType")
    private String itemType;

    /**
     * 币种
     */
    @TableField("currencyCode")
    private String currencyCode;

    /**
     * 收入金额
     */
    @TableField("amntfeeSum")
    private BigDecimal amntfeeSum;

    /**
     * 收入汇率
     */
    @TableField("slexchRate")
    private BigDecimal slexchRate;

    /**
     * 收入金额（RMB）
     */
    @TableField("amntfeeaSum")
    private BigDecimal amntfeeaSum;

    /**
     * 支出金额
     */
    @TableField("dueAmount")
    private BigDecimal dueAmount;

    /**
     * 支出汇率
     */
    @TableField("zcexchRate")
    private BigDecimal zcexchRate;

    /**
     * 支出金额（RMB）
     */
    @TableField("dueAmountS")
    private BigDecimal dueAmountS;

    /**
     * 客户编码
     */
    @TableField("employeeId")
    private Long employeeId;

    /**
     * 系统时间（默认当前时间）
     */
    @TableField("sysDate")
    private Date sysDate;

    /**
     * 收支类型
     */
    @TableField("szType")
    private String szType;

    /**
     * 租户id
     */
    @TableField("tenant_id")
    private String tenantId;

    /**
     * 合作方名称
     */
    @TableField("employeeName")
    private String employeeName;

    /**
     * 业务员
     */
    @TableField("saleperSon")
    private Long saleperSon;

    /**
     * 部门
     */
    @TableField("deptId")
    private Long deptId;
    /**
     * 冻结
     */
    @TableField("JGCityID")
    private Long JGCityID;


    /**
     * 指定单证员
     */
    @TableField("Strength")
    private String Strength;

    /**
     * 指定结算员
     */
    @TableField("JobDutyID")
    private Long JobDutyID;

    /**
     * 委托方级别
     */
    @TableField("FirstName")
    private String FirstName;

}
