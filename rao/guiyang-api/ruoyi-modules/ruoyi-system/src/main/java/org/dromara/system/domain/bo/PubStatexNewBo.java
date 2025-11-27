package org.dromara.system.domain.bo;

import org.dromara.system.domain.PubStatexNew;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 国内省信息业务对象 Pub_StateX_New
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Data
@AutoMapper(target = PubStatexNew.class, reverseConvertGenerate = false)
public class PubStatexNewBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 省id
     */
    @NotNull(message = "省id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long StateID;

    /**
     * 省名称
     */
    @NotBlank(message = "省名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String StateName;



}
