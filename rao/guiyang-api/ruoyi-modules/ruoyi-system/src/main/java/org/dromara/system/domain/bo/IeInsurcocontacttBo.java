package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeInsurcocontactt;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 保险公司联系人业务对象 IE_InsurCoContactT
 *
 * @author skype
 * @date 2025-03-11
 */
@Data
@AutoMapper(target = IeInsurcocontactt.class, reverseConvertGenerate = false)
public class IeInsurcocontacttBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long PreferOrder;

    /**
     * 保险公司号
     */
    @NotBlank(message = "保险公司号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurCoNo;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Name;

    /**
     * 职务
     */
    @NotBlank(message = "职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Title;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Addr;

    /**
     * 电话
     */
    @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Phone;

    /**
     * 传真
     */
    @NotBlank(message = "传真不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Fax;

    /**
     * 邮箱
     */
    @NotBlank(message = "邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Email;

    /**
     * 移动电话
     */
    @NotBlank(message = "移动电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String MobilPhone;

    /**
     * BP机
     */
    @NotBlank(message = "BP机不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BP;



}
