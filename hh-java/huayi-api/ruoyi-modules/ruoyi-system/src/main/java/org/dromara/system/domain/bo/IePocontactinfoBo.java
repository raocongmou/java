package org.dromara.system.domain.bo;

import org.dromara.system.domain.IePocontactinfo;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 国内采购合同-联系信息业务对象 IE_POContactInfo
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@AutoMapper(target = IePocontactinfo.class, reverseConvertGenerate = false)
public class IePocontactinfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long POContactInfoID;

    /**
     * 采购合同号
     */
    @NotBlank(message = "采购合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PONO;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ContInfoId;

    /**
     * 买方
     */
    @NotBlank(message = "买方不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoName;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Country;

    /**
     * 省
     */
    @NotBlank(message = "省不能为空", groups = { AddGroup.class, EditGroup.class })
    private String State;

    /**
     * 市
     */
    @NotBlank(message = "市不能为空", groups = { AddGroup.class, EditGroup.class })
    private String City;

    /**
     * 部门
     */
    @NotBlank(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private String DeptName;

    /**
     * 联系人
     */
    @NotBlank(message = "联系人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contact;

    /**
     * 职务
     */
    @NotBlank(message = "职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Title;

    /**
     * 邮政编码
     */
    @NotBlank(message = "邮政编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ZipCode;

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
     * E-mail
     */
    @NotBlank(message = "E-mail不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Email;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BP;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Addr;

    /**
     * 用户类型(B买方V卖方)
     */
    @NotBlank(message = "用户类型(B买方V卖方)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Controla;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Controlb;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 税务登记号
     */
    @NotBlank(message = "税务登记号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxcode;

    /**
     * 开户银行
     */
    @NotBlank(message = "开户银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankname;

    /**
     * 银行账号
     */
    @NotBlank(message = "银行账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxno;

    /**
     * 海关编码
     */
    @NotBlank(message = "海关编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cocode;

    /**
     * 开票备注
     */
    @NotBlank(message = "开票备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;



}
