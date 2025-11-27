package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeFileprocess;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 审批流程业务对象 ie_fileprocess
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@AutoMapper(target = IeFileprocess.class, reverseConvertGenerate = false)
public class IeFileprocessBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long processid;

    /**
     * 单据id
     */
    @NotNull(message = "单据id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long objid;

    /**
     * 单据号
     */
    @NotBlank(message = "单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objno;

    /**
     * 单据编号
     */
    @NotBlank(message = "单据编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 单据名
     */
    @NotBlank(message = "单据名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objname;

    /**
     * objpriority
     */
    @NotNull(message = "objpriority不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long objpriority;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 提交时间
     */
    @NotNull(message = "提交时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date objdate;

    /**
     * 最后审批时间
     */
    @NotNull(message = "最后审批时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lastauditdate;

    /**
     * 审批内容
     */
    @NotBlank(message = "审批内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ProposerCmnt;

    /**
     * employeeid1
     */
    @NotNull(message = "employeeid1不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid1;

    /**
     * 审批组编号
     */
    @NotBlank(message = "审批组编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditgroupno;

    /**
     * objdate1
     */
    @NotNull(message = "objdate1不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date objdate1;

    /**
     * 审批状态
     */
    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String statusflag;

    /**
     * undoflag
     */
    @NotBlank(message = "undoflag不能为空", groups = { AddGroup.class, EditGroup.class })
    private String undoflag;

    /**
     * undodate
     */
    @NotNull(message = "undodate不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date undodate;

    /**
     * control1
     */
    @NotBlank(message = "control1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control1;

    /**
     * control2
     */
    @NotBlank(message = "control2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control2;

    /**
     * 审批层级
     */
    @NotNull(message = "审批层级不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long AuditClass;

    /**
     * contral
     */
    @NotBlank(message = "contral不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contral;

    /**
     * employeeid2
     */
    @NotNull(message = "employeeid2不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid2;

    /**
     * applytype
     */
    @NotNull(message = "applytype不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long applytype;

    /**
     * tableid
     */
    @NotNull(message = "tableid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tableid;

    /**
     * objdate2
     */
    @NotNull(message = "objdate2不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date objdate2;

    /**
     * undomemo
     */
    @NotBlank(message = "undomemo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String undomemo;

    private String type;

}
