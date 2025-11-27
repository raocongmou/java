package org.dromara.system.domain.bo;

import org.dromara.system.domain.PubDatasharegrp;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 共享组业务对象 pub_datasharegrp
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@AutoMapper(target = PubDatasharegrp.class, reverseConvertGenerate = false)
public class PubDatasharegrpBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 共享组主键
     */
    @NotNull(message = "共享组主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sharegrpid;

    /**
     * 共享组名称
     */
    @NotBlank(message = "共享组名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sharegrpname;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 控制符
     */
    @NotBlank(message = "控制符不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control;

    /**
     * 部门标识
     */
    @NotBlank(message = "部门标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deptflag;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;



}
