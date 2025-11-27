package org.dromara.system.domain.bo;

import org.dromara.system.domain.ReviewedInfo;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 用户待审批记录业务对象 reviewed_info
 *
 * @author Xsx
 * @date 2025-07-15
 */
@Data
@AutoMapper(target = ReviewedInfo.class, reverseConvertGenerate = false)
public class ReviewedInfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 审批人id
     */
    @NotNull(message = "审批人id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 待审批记录id
     */
    @NotNull(message = "待审批记录id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ruid;


    private LocalDateTime createtime;

    /**
     * 记录请求体内容
     */
    private String paraminfo;



}
