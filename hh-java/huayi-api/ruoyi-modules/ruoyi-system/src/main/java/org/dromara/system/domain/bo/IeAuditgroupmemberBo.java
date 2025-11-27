package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeAuditgroupmember;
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
 * 审批组详情业务对象 ie_auditgroupmember
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@AutoMapper(target = IeAuditgroupmember.class, reverseConvertGenerate = false)
public class IeAuditgroupmemberBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 审批组编号
     */
    @NotBlank(message = "审批组编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditgroupno;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 单据编号
     */
    @NotBlank(message = "单据编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * auditclass
     */
    @NotNull(message = "auditclass不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditclass;

    /**
     * audittype
     */
    @NotNull(message = "audittype不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long audittype;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlgrade;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal auditfee;

    /**
     * auditcomm
     */
    @NotBlank(message = "auditcomm不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditcomm;

    /**
     * deptid1
     */
    @NotNull(message = "deptid1不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid1;

    /**
     * contral
     */
    @NotBlank(message = "contral不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contral;



}
