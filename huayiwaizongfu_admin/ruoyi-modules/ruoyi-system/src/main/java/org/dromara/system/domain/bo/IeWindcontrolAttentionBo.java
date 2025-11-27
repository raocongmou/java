package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeWindcontrolAttention;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 持续关注业务对象 ie_windcontrol_attention
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@AutoMapper(target = IeWindcontrolAttention.class, reverseConvertGenerate = false)
public class IeWindcontrolAttentionBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 风控单ID
     */
    @NotNull(message = "风控单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fpkid;

    /**
     * 项目
     */
    @NotBlank(message = "项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attitem;

    /**
     * 勾选（0/1)，默认0
     */
    @NotNull(message = "勾选（0/1)，默认0不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 默认0
     */
    @NotNull(message = "默认0不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 新建时的系统日期
     */
    @NotNull(message = "新建时的系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



}
