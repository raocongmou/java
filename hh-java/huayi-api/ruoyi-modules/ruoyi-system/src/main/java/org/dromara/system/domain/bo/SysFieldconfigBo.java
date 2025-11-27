package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysFieldconfig;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 自定义列字段配置业务对象 sys_fieldconfig
 *
 * @author Xsx
 * @date 2024-12-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysFieldconfig.class, reverseConvertGenerate = false)
public class SysFieldconfigBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 缓存名称
     */
    @NotBlank(message = "缓存名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String storekey;

    /**
     * 字段配置
     */
    @NotBlank(message = "字段配置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String storedata;


}
