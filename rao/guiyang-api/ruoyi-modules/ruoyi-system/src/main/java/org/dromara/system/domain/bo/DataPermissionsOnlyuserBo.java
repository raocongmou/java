package org.dromara.system.domain.bo;

import org.dromara.system.domain.DataPermissionsOnlyuser;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 数据权限最终转换业务对象 data_permissions_onlyuser
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DataPermissionsOnlyuser.class, reverseConvertGenerate = false)
public class DataPermissionsOnlyuserBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long permissionsuId;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 公司id
     */
    @NotNull(message = "公司id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyId;

    /**
     * 项目id
     */
    @NotNull(message = "项目id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectId;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;


    /**
     * 数据对象名
     */
    @NotBlank(message = "数据对象名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataobject;


}
