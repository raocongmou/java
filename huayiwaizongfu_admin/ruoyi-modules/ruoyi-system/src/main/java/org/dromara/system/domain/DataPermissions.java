package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 数据权限关联对象 data_permissions
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("data_permissions")
public class DataPermissions extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "permissions_id", type = IdType.AUTO)
    private Long permissionsId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 角色ID
     */
    private Long dataroleId;
    /**
     * 数据对象名
     */
    private String dataobject;

    /**
     * 类型 0 角色  1 用户
     */
    private Long type;

    /**
     * 公司id
     */
    private Long companyId;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 部门id
     */
    private Long deptId;


}
