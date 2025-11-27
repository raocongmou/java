package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 【请填写功能名称】对象 HR_JobPostX
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("HR_JobPostX")
public class HrJobpostx extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableField("JobPostID")
    private String JobPostID;

    /**
     *
     */
    @TableField("JobPostNo")
    private String JobPostNo;

    /**
     *
     */
    @TableField("JobPostName")
    private String JobPostName;

    /**
     *
     */
    @TableField("JobPostName_e")
    private String jobpostnameE;

    /**
     *
     */
    @TableField("JobDescription")
    private String JobDescription;

    /**
     *
     */
    @TableField("JobLevel")
    private Long JobLevel;

    /**
     *
     */
    @TableField("refdocument")
    private String refdocument;

    /**
     *
     */
    @TableField("Education")
    private String Education;

    /**
     *
     */
    @TableField("WorkExperience")
    private String WorkExperience;

    /**
     *
     */
    @TableField("JobDuty")
    private String JobDuty;

    /**
     *
     */
    @TableField("JobTitle")
    private String JobTitle;

    /**
     *
     */
    @TableField("Specialty")
    private String Specialty;

    /**
     *
     */
    @TableField("language")
    private String language;

    /**
     *
     */
    @TableField("WorkLength")
    private String WorkLength;

    /**
     *
     */
    @TableField("TestNo")
    private String TestNo;

    /**
     *
     */
    @TableField("Remark")
    private String Remark;

    /**
     *
     */
    @TableField("SalaryMax")
    private Long SalaryMax;

    /**
     *
     */
    @TableField("salaryMin")
    private Long salaryMin;

    /**
     *
     */
    @TableField("Flag")
    private Long Flag;

    /**
     *
     */
    @TableField("StartSalary")
    private Long StartSalary;




}
