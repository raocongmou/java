package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeAuditgroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 审批组业务对象 IE_AuditGroup
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@AutoMapper(target = IeAuditgroup.class, reverseConvertGenerate = false)
public class IeAuditgroupBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long AuditGroupID;

    /**
     * 审批组编号
     */
    @NotBlank(message = "审批组编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AuditGroupNo;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptID;

    /**
     * 单据编号
     */
    @NotBlank(message = "单据编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ObjectNo;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeID1;

    /**
     * AuditClass
     */
    @NotNull(message = "AuditClass不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long AuditClass;

    /**
     * Contral
     */
    @NotBlank(message = "Contral不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contral;

    /**
     * 审批类型
     */
    @NotNull(message = "审批类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long audittype;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal auditfee;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditcomm;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlgrade;

    /**
     * ConditionFlag
     */
    @NotNull(message = "ConditionFlag不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ConditionFlag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditdesc;



}
