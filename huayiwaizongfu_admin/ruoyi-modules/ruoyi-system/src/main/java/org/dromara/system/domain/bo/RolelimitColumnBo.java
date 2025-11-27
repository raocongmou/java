package org.dromara.system.domain.bo;

import org.dromara.system.domain.RolelimitColumn;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 角色数据字段权限业务对象 rolelimit_column
 *
 * @author Xsx
 * @date 2024-12-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = RolelimitColumn.class, reverseConvertGenerate = false)
public class RolelimitColumnBo extends BaseEntity {

    /**
     * 编号
     */
    @NotNull(message = "编号不能为空", groups = { EditGroup.class })
    private Long rolecolumnId;

    /**
     * 主表主键
     */
    @NotNull(message = "主表主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long roletableId;

    /**
     * 列名称
     */
    @NotBlank(message = "列名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String columnName;

    /**
     * 列描述
     */
    @NotBlank(message = "列描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String columnComment;

    /**
     * 列类型
     */
    @NotBlank(message = "列类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String columnType;

    /**
     * 排序
     */
    @NotNull(message = "排序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sort;

    /**
     * 是否编辑字段（1是）
     */
    @NotBlank(message = "是否编辑字段（1是）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isEdit;

    /**
     * 是否查询字段（1是）
     */
    @NotBlank(message = "是否查询字段（1是）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isQuery;

}
