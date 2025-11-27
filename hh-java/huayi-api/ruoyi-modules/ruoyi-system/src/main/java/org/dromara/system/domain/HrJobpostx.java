package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @TableName HR_JobPostX
 */
@TableName(value ="HR_JobPostX")
@Data
public class HrJobpostx implements Serializable {
    /**
     *
     */
    @TableId(value = "JobPostID", type = IdType.AUTO)
    private String jobpostid;

    /**
     *
     */
    @TableField(value = "JobPostNo")
    private String jobpostno;

    /**
     *
     */
    @TableField(value = "JobPostName")
    private String jobpostname;

    /**
     *
     */
    @TableField(value = "JobPostName_e")
    private String jobpostnameE;

    /**
     *
     */
    @TableField(value = "JobDescription")
    private String jobdescription;

    /**
     *
     */
    @TableField(value = "JobLevel")
    private Integer joblevel;

    /**
     *
     */
    @TableField(value = "refdocument")
    private Object refdocument;

    /**
     *
     */
    @TableField(value = "Education")
    private String education;

    /**
     *
     */
    @TableField(value = "WorkExperience")
    private String workexperience;

    /**
     *
     */
    @TableField(value = "JobDuty")
    private String jobduty;

    /**
     *
     */
    @TableField(value = "JobTitle")
    private String jobtitle;

    /**
     *
     */
    @TableField(value = "Specialty")
    private String specialty;

    /**
     *
     */
    @TableField(value = "language")
    private String language;

    /**
     *
     */
    @TableField(value = "WorkLength")
    private String worklength;

    /**
     *
     */
    @TableField(value = "TestNo")
    private String testno;

    /**
     *
     */
    @TableField(value = "Remark")
    private String remark;

    /**
     *
     */
    @TableField(value = "SalaryMax")
    private Object salarymax;

    /**
     *
     */
    @TableField(value = "salaryMin")
    private Object salarymin;

    /**
     *
     */
    @TableField(value = "Flag")
    private Integer flag;

    /**
     *
     */
    @TableField(value = "StartSalary")
    private Object startsalary;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
