package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 数据权限最终转换对象 data_permissions_onlyuser
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Data
//@EqualsAndHashCode(callSuper = true)
@TableName("data_permissions_onlyuser")
public class DataPermissionsOnlyuser{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "permissionsu_id", type = IdType.AUTO)
    private Long permissionsuId;

    /**
     * 用户ID
     */
    private Long userId;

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

    /**
     * 数据对象名
     */
    private String dataobject;

    /**
     * 租户编号
     */
    private String tenantId;


}
