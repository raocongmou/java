package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.HhywEmpcontactinfo;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 联系信息业务对象 hhyw_empcontactinfo
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@AutoMapper(target = HhywEmpcontactinfo.class, reverseConvertGenerate = false)
public class HhywEmpcontactinfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    //@NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long pkId;

    /**
     * 公司名称
     */
    //@NotBlank(message = "公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String coName;

    /**
     * 地址
     */
   // @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String coAddr;

    /**
     * 国家
     */
   // @NotBlank(message = "国家不能为空", groups = { AddGroup.class, EditGroup.class })
    private String country;

    /**
     * 州/省
     */
   // @NotBlank(message = "州/省不能为空", groups = { AddGroup.class, EditGroup.class })
    private String state;

    /**
     * 城市
     */
  //  @NotBlank(message = "城市不能为空", groups = { AddGroup.class, EditGroup.class })
    private String city;

    /**
     * 联系人
     */
   /// @NotBlank(message = "联系人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contact;

    /**
     * 电话
     */
    //@NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 邮箱
     */
    //@NotBlank(message = "邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 邮编
     */
    //@NotBlank(message = "邮编不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zipCode;

    /**
     * 关联主表ID
     */
    //@NotNull(message = "关联主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empOrderSid;

    /**
     * 联系信息表ID
     */
    //@NotNull(message = "联系信息表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long continfoId;

    /**
     * 记录类型，B 公司 C 客户 A 委托方
     */
    //@NotBlank(message = "记录类型，B 公司 C 客户 A 委托方不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controla;

    /**
     * 租户id
     */
    private String tenantId;


}
