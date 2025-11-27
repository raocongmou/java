package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IaDepartmentx;

import java.io.Serial;

/**
 * 【请填写功能名称】业务对象 IA_DepartmentX
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Data
@AutoMapper(target = IaDepartmentx.class, reverseConvertGenerate = false)
public class IaDepartmentxBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @NotNull(message = "部门id不能为空", groups = { EditGroup.class })
    private Long DeptID;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Dept0ID;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "部门名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String DeptName;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deptnameE;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Description;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String DeptNameAbbr;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deptnameabbrE;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "部门编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Deptno;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptLevel;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String HeaderName;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long HeaderID;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Flag;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Kaohjc;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Caiwkhf;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno2;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno3;



}
