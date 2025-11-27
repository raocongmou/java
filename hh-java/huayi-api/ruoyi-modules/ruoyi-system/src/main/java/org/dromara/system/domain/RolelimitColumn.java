package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 角色数据字段权限对象 rolelimit_column
 *
 * @author Xsx
 * @date 2024-12-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("rolelimit_column")
public class RolelimitColumn extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @TableId(value = "rolecolumn_id")
    private Long rolecolumnId;

    /**
     * 主表主键
     */
    private Long roletableId;

    /**
     * 列名称
     */
    private String columnName;

    /**
     * 列描述
     */
    private String columnComment;

    /**
     * 列类型
     */
    private String columnType;

    /**
     * 排序
     */
    private Long sort;

    /**
     * 是否编辑字段（1是）
     */
    private String isEdit;

    /**
     * 是否查询字段（1是）
     */
    private String isQuery;


}
