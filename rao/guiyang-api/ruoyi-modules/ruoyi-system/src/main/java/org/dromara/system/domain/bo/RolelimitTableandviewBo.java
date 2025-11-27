package org.dromara.system.domain.bo;

import org.dromara.system.domain.RolelimitColumn;
import org.dromara.system.domain.RolelimitTableandview;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.util.List;

/**
 * 数据角色的列权限  信息业务对象 rolelimit_tableandview
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = RolelimitTableandview.class, reverseConvertGenerate = false)
public class RolelimitTableandviewBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long roletableId;

    /**
     * 数据源名称
     */
//    @NotBlank(message = "数据源名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataName;

    /**
     * 表名称
     */
    @NotBlank(message = "表名称不能为空", groups = { AddGroup.class })
    private String tableName;

    /**
     * 表描述
     */
    @NotBlank(message = "表描述不能为空", groups = { AddGroup.class })
    private String tableComment;

    /**
     * 角色主键
     */
    @NotNull(message = "角色主键不能为空", groups = { AddGroup.class })
    private Long dataroleId;

    private List<RolelimitColumn> columns;


}
