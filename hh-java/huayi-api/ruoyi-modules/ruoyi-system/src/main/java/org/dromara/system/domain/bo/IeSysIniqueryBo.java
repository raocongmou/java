package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeSysIniquery;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * IE_sys_IniQuery查询拼接语句业务对象 IE_sys_IniQuery
 *
 * @author Xsx
 * @date 2025-01-15
 */
@Data
@AutoMapper(target = IeSysIniquery.class, reverseConvertGenerate = false)
public class IeSysIniqueryBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ObjectNo
     */
    @NotBlank(message = "ObjectNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ObjectNo;

    /**
     * WinType
     */
    @NotBlank(message = "WinType不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WinType;

    /**
     * Syntax1
     */
    @NotBlank(message = "Syntax1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Syntax1;

    /**
     * Syntax2
     */
    @NotBlank(message = "Syntax2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Syntax2;

    /**
     * UseFlag
     */
    @NotBlank(message = "UseFlag不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UseFlag;

    /**
     * Contral
     */
    @NotBlank(message = "Contral不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contral;



}
