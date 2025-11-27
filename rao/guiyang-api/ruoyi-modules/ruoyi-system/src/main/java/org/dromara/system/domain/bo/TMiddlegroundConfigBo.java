package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.TMiddlegroundConfig;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 控制台数据权限设置业务对象 t_middleground_config
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Data
@AutoMapper(target = TMiddlegroundConfig.class, reverseConvertGenerate = false)
public class TMiddlegroundConfigBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 数据编码
     */
    @NotBlank(message = "数据编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataobj;

    /**
     * 是否显示
     */
    @NotNull(message = "是否显示不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long visible;

    /**
     * 权限范围
     */
    @NotBlank(message = "权限范围不能为空", groups = { AddGroup.class, EditGroup.class })
    private String scope;


    private String employeeno;

    private String employeename;
}
