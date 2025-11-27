package org.dromara.system.domain.bo;

import org.dromara.system.domain.PubDatasharegrpm;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 共享组明细业务对象 pub_datasharegrpm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@AutoMapper(target = PubDatasharegrpm.class, reverseConvertGenerate = false)
public class PubDatasharegrpmBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sharegrpid;

    /**
     * 分享人id
     */
    @NotNull(message = "分享人id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sharedmanid;

    /**
     * 控制标识
     */
    @NotBlank(message = "控制标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control;



}
