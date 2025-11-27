package org.dromara.system.domain.bo;

import org.dromara.system.domain.HrWorkexperience;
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
 * 合作方资料业务对象 HR_WorkExperience
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@AutoMapper(target = HrWorkexperience.class, reverseConvertGenerate = false)
public class HrWorkexperienceBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WorkExperienceID;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeID;

    /**
     * 录入日期
     */
    @NotNull(message = "录入日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date StartDate;

    /**
     * 交接日期
     */
    @NotNull(message = "交接日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date EndDate;

    /**
     * 项目
     */
    @NotBlank(message = "项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WorkUnitName;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WorkAddress;

    /**
     * 份数
     */
    @NotNull(message = "份数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long BusinessTypeID;

    /**
     * 有无
     */
    @NotBlank(message = "有无不能为空", groups = { AddGroup.class, EditGroup.class })
    private String JobTitleID;

    /**
     * 录入人
     */
    @NotBlank(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String JobDutyID;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String JobPostID;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ChangeReason;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Income;

    /**
     * 是否交接
     */
    @NotBlank(message = "是否交接不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Superior;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String SpecialAccomplish;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Remarks;



}
