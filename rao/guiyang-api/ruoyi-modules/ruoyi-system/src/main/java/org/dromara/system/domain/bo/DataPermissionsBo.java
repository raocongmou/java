package org.dromara.system.domain.bo;

import org.dromara.system.domain.DataPermissions;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Range;

/**
 * 数据权限关联业务对象 data_permissions
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DataPermissions.class, reverseConvertGenerate = false)
public class DataPermissionsBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long permissionsId;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 角色ID
     */
    @NotNull(message = "角色ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dataroleId;
    /**
     * 数据对象名
     */
    @NotBlank(message = "数据对象名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataobject;

    /**
     * 类型 0 角色  1 用户
     */
    @NotNull(message = "类型 0 角色  1 用户不能为空", groups = { AddGroup.class, EditGroup.class })
    @Range(min = 0, max = 1,message = "类型取值错误")
    private Long type;

    /**
     * 公司id
     */
//    @NotNull(message = "公司id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyId;

    /**
     * 项目id
     */
//    @NotNull(message = "项目id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectId;

    /**
     * 部门id
     */
//    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;


}
