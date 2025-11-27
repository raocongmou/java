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
 * 合作方资料对象 HR_WorkExperience
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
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
     * $column.columnComment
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
     * $column.columnComment
     */
    @TableField("JobPostID")
    private String JobPostID;

    /**
     * $column.columnComment
     */
    @TableField("ChangeReason")
    private String ChangeReason;

    /**
     * $column.columnComment
     */
    @TableField("Income")
    private BigDecimal Income;

    /**
     * 是否交接
     */
    @TableField("Superior")
    private String Superior;

    /**
     * $column.columnComment
     */
    @TableField("SpecialAccomplish")
    private String SpecialAccomplish;

    /**
     * $column.columnComment
     */
    @TableField("Remarks")
    private String Remarks;




}
