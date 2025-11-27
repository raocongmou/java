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
import org.dromara.system.domain.IeProtocolloc;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 出口协议业务对象 IE_protocolLoc
 *
 * @author renke
 * @date 2025-01-25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = IeProtocolloc.class, reverseConvertGenerate = false)
public class IeProtocollocBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long protocolID;

    /**
     * 录入时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date Inputdate;

    /**
     * 协议号
     */
    private String protocolNo;

    /**
     * $column.columnComment
     */
    private String CustName;

    /**
     * $column.columnComment
     */
    private String HostName;

    /**
     * $column.columnComment
     */
    private String PackPath;

    /**
     * $column.columnComment
     */
    private String PackName;

    /**
     * $column.columnComment
     */
    private String TilteName;

    /**
     * $column.columnComment
     */
    private Long DeptID;

    /**
     * $column.columnComment
     */
    private Long GroupID;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeID;

    /**
     * 录入者
     */
    @NotNull(message = "录入者不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmpID;

    /**
     * 协议主要内容
     */
    private String ProtocolText;

    /**
     * $column.columnComment
     */
    private String CommentP;

    /**
     * $column.columnComment
     */
    private String Protocaltype;

    /**
     * $column.columnComment
     */
    private String Controla;

    /**
     * $column.columnComment
     */
    private String ObjectNo;

    /**
     * $column.columnComment
     */
    private String CustNo;

    /**
     * 相关单据号
     */
    private String RefNo;

    /**
     * $column.columnComment
     */
    private BigDecimal ExchRate;

    /**
     * 结算方式
     */
    @NotBlank(message = "结算方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jstype;

    /**
     * 手续费率
     */
    private BigDecimal sxfrate;

    /**
     * 期初余额
     */
    private BigDecimal yeamount;

    /**
     * 委托开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "委托开始日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date begindate;

    /**
     * 委托结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "委托结束日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date enddate;

    /**
     * 公司抬头简称
     */
    @NotBlank(message = "公司抬头简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 基准汇率
     */
    private BigDecimal jzrate;

    /**
     * 最低服务费
     */
    private BigDecimal minagentfee;

    /**
     * 佣金率
     */
    private BigDecimal commrate;

    /**
     * 实收费率
     */
    private BigDecimal feerate;

    /**
     * 期初余额区间
     */
    private BigDecimal beginTotalyeamount;
    private BigDecimal endTotalyeamount;

    /**
     * 手续费率区间
     */
    private BigDecimal beginTotalsxfrate;
    private BigDecimal endTotalsxfrate;

    /**
     * 基准汇率区间
     */
    private BigDecimal beginTotaljzrate;
    private BigDecimal endTotaljzrate;

    /**
     * 最低服务费区间
     */
    private BigDecimal beginTotalminagentfee;
    private BigDecimal endTotalminagentfee;

    /**
     * 佣金率区间
     */
    private BigDecimal beginTotalcommrate;
    private BigDecimal endTotalcommrate;

    /**
     * 实收费率区间
     */
    private BigDecimal beginTotalfeerate;
    private BigDecimal endTotalfeerate ;

    /**
     * 结算员
     */
    private Long jobDutyId;

    private IeProtocolrateBo ieProtocolrateBo;

}
