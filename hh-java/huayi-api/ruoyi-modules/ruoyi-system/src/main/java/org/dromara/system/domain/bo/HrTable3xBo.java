package org.dromara.system.domain.bo;

import org.dromara.system.domain.HrTable3x;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 用户属性业务对象 HR_Table3X
 *
 * @author Xsx
 * @date 2025-02-26
 */
@Data
@AutoMapper(target = HrTable3x.class, reverseConvertGenerate = false)
public class HrTable3xBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long RefID;

    /**
     * 分类
     */
    @NotBlank(message = "分类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefObj;

    /**
     * 编码值
     */
    @NotBlank(message = "编码值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefValueCode;

    /**
     * 英文
     */
    @NotBlank(message = "英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refvalueE;

    /**
     * 中文
     */
    @NotBlank(message = "中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefValue;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AcceleKey;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long OccurTimes;

    /**
     * 是否使用
     */
    @NotNull(message = "是否使用不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long used;



}
