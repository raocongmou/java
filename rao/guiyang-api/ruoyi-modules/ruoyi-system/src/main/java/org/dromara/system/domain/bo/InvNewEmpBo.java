package org.dromara.system.domain.bo;

import org.dromara.system.domain.InvNewEmp;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 新增客户业务对象 Inv_new_emp
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@AutoMapper(target = InvNewEmp.class, reverseConvertGenerate = false)
public class InvNewEmpBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 客户端id
     */
    @NotBlank(message = "客户端id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String clientId;

    /**
     * 客户端key
     */
    @NotBlank(message = "客户端key不能为空", groups = { AddGroup.class, EditGroup.class })
    private String clientKey;

    /**
     * 客户端秘钥
     */
    @NotBlank(message = "客户端秘钥不能为空", groups = { AddGroup.class, EditGroup.class })
    private String clientSecret;

    /**
     * 授权类型
     */
    @NotBlank(message = "授权类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String grantType;

    /**
     * 设备类型
     */
    @NotBlank(message = "设备类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deviceType;

    /**
     * token活跃超时时间
     */
    @NotNull(message = "token活跃超时时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long activeTimeout;

    /**
     * token固定超时
     */
    @NotNull(message = "token固定超时不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long timeout;

    /**
     * 状态（0正常 1停用）
     */
    @NotBlank(message = "状态（0正常 1停用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;


    private String empdate;


}
