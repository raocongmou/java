package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 出口协议对象 IE_protocolLoc
 *
 * @author renke
 * @date 2025-01-25
 */
@Data
@DS("sqlserverdb")
@TableName("IE_protocolLoc")
public class IeProtocolloc {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "protocolID",type = IdType.AUTO)
    private Long protocolID;

    /**
     * 录入时间
     */
    @TableField("Inputdate")
    private Date Inputdate;

    /**
     * 协议号
     */
    @TableField("protocolNo")
    private String protocolNo;

    /**
     * 业务员
     */
    @TableField("EmployeeID")
    private Long EmployeeID;

    /**
     * 录入者
     */
    @TableField("EmpID")
    private Long EmpID;

    /**
     * 协议主要内容
     */
    @TableField("ProtocolText")
    private String ProtocolText;

    /**
     * 相关单据号
     */
    @TableField("RefNo")
    private String RefNo;

    /**
     * 结算方式
     */
    @TableField("jstype")
    private String jstype;

    /**
     * 手续费率
     */
    @TableField("sxfrate")
    private BigDecimal sxfrate;

    /**
     * 期初余额
     */
    @TableField("yeamount")
    private BigDecimal yeamount;

    /**
     * 委托开始日期
     */
    @TableField("begindate")
    private Date begindate;

    /**
     * 委托结束日期
     */
    @TableField("enddate")
    private Date enddate;

    /**
     * 公司抬头简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 基准汇率
     */
    @TableField("jzrate")
    private BigDecimal jzrate;

    /**
     * 最低服务费
     */
    @TableField("minagentfee")
    private BigDecimal minagentfee;

    /**
     * 佣金率
     */
    @TableField("commrate")
    private BigDecimal commrate;

    /**
     * 实收费率
     */
    @TableField("feerate")
    private BigDecimal feerate;

    /**
     * 部门id
     */
    @TableField("DeptID")
    private Long DeptID;

    private String Protocaltype;


    public BigDecimal getSxfrate() {
        if(sxfrate!=null){
            return sxfrate.stripTrailingZeros();
        }
        return sxfrate;
    }
}
