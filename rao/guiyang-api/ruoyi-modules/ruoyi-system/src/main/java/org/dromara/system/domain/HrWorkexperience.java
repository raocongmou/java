package org.dromara.system.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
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
 * 合作方资料对象 HR_WorkExperience
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("HR_WorkExperience")
public class HrWorkexperience extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "WorkExperienceID", type = IdType.AUTO)
    private Long WorkExperienceID;

    /**
     * 用户id
     */
    @TableField("EmployeeID")
    private Long EmployeeID;

    /**
     * 录入日期
     */
    @TableField("StartDate")
    private Date StartDate;

    /**
     * 交接日期
     */
    @TableField("EndDate")
    private Date EndDate;

    /**
     * 项目
     */
    @TableField("WorkUnitName")
    private String WorkUnitName;

    /**
     *
     */
    @TableField("WorkAddress")
    private String WorkAddress;

    /**
     * 份数
     */
    @TableField("BusinessTypeID")
    private Long BusinessTypeID;

    /**
     * 有无
     */
    @TableField("JobTitleID")
    private String JobTitleID;

    /**
     * 录入人
     */
    @TableField("JobDutyID")
    private String JobDutyID;

    /**
     *
     */
    @TableField("JobPostID")
    private String JobPostID;

    /**
     *
     */
    @TableField("ChangeReason")
    private String ChangeReason;

    /**
     *
     */
    @TableField("Income")
    private BigDecimal Income;

    /**
     * 是否交接
     */
    @TableField("Superior")
    private String Superior;

    /**
     *
     */
    @TableField("SpecialAccomplish")
    private String SpecialAccomplish;

    /**
     *
     */
    @TableField("Remarks")
    private String Remarks;


    @TableField("tenant_id")
    private String tenantId;

}
