package org.dromara.system.domain.bo;

import org.dromara.system.domain.PubOperatorx;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 账号登录信息业务对象 Pub_OperatorX
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Data
@AutoMapper(target = PubOperatorx.class, reverseConvertGenerate = false)
public class PubOperatorxBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long OperatorID;

    /**
     * 登录名
     */
    @NotBlank(message = "登录名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String LogName;

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OperatorNo;

    /**
     * 关联用户id
     */
    @NotNull(message = "关联用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeID;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Description;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PassWord;

    /**
     * 昵称
     */
    @NotBlank(message = "昵称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UserName;



}
