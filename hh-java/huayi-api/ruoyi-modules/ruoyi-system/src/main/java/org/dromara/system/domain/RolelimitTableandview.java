package org.dromara.system.domain;

import jakarta.validation.Valid;
import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * 数据角色的列权限  信息对象 rolelimit_tableandview
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("rolelimit_tableandview")
public class RolelimitTableandview extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "roletable_id")
    private Long roletableId;

    /**
     * 数据源名称
     */
    private String dataName;

    /**
     * 表名称
     */
    private String tableName;

    /**
     * 表描述
     */
    private String tableComment;

    /**
     * 角色主键
     */
    private Long dataroleId;

    @Valid
    @TableField(exist = false)
    private List<RolelimitColumn> columns;

}
