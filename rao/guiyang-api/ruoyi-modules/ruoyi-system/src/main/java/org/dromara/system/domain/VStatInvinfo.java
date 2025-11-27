package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 开票信息对象 v_stat_invinfo
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("v_stat_invinfo")
public class VStatInvinfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableField("invoiceNo")
    private String invoiceNo;

    @TableField("deptId")
    private String deptId;

    @TableField("teamId")
    private String teamId;

    @TableField("invEmployeeId")
    private String invEmployeeId;

    @TableField("invEmpId")
    private String invEmpId;

    @TableField("employeeId")
    private String employeeId;

    @TableField("employeeNo")
    private String employeeNo;

    @TableField("exportDate")
    private Date exportDate;

    @TableField("totalPrice")
    private BigDecimal totalPrice;

    @TableField("totalPriceA")
    private BigDecimal totalPriceA;

    @TableField("sbDate")
    private Date sbDate;

    @TableField("nokpDays")
    private Integer nokpDays;

    @TableField("nokp")
    private String nokp;

    @TableField("confirmNo")
    private String confirmNo;

    @TableField("empId")
    private String empId;

    @TableField("jsempid")
    private String jsempid;

    @TableField("jsemployeeid")
    private String jsemployeeid;

    @TableField("inputDeptId")
    private String inputDeptId;

    @TableField("coNameE")
    private String coNameE;

    @TableField("status")
    private String status;

    @TableField("auditStatus")
    private String auditStatus;

    @TableField("agentType")
    private String agentType;

    @TableField("recFlagName")
    private String recFlagName;

    @TableField("recFlag")
    private Integer recFlag;

    @TableField("recConfirmEmpid")
    private String recConfirmEmpid;

    @TableField("recConfirmDate")
    private Date recConfirmDate;

    @TableField("currencyCode")
    private String currencyCode;

    @TableField("ishx")
    private String ishx;

    @TableField("isjs")
    private String isjs;

    @TableField("ists")
    private String ists;

    @TableField("invoiceDate")
    private Date invoiceDate;

    @TableField("auditStatu")
    private String auditStatu;

    @TableField("hxbs")
    private String hxbs;

    @TableField("refranceno")
    private String refranceno;

    @TableField("invTakeoverDate")
    private Date invTakeoverDate;

    @TableField("finTakeoverDate")
    private Date finTakeoverDate;

    @TableField("country")
    private String country;



}
