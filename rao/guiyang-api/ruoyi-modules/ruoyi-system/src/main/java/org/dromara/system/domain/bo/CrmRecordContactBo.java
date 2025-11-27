package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.system.domain.CrmRecordContact;

import java.io.Serial;
import java.util.Date;

/**
 * 跟进记录业务对象 crm_record_contact
 *
 * @author LionLi
 * @date 2025-08-04
 */
@Data
@AutoMapper(target = CrmRecordContact.class, reverseConvertGenerate = false)
public class CrmRecordContactBo {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     *
     */
    //@NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String relationId;

    /**
     * 记录类型
     */
    //@NotNull(message = "记录类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long recordType;

    /**
     * 跟进内容
     */
    //@NotBlank(message = "跟进内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String followContent;

    /**
     * 创建人
     */
    ////@NotBlank(message = "创建人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String creator;

    /**
     * 下次跟进时间
     */
    //@NotNull(message = "下次跟进时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date nextFollowTime;

    /**
     * 跟进方式
     */
    ////@NotBlank(message = "跟进方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String followType;

    /**
     * 联系人姓名
     */
    ////@NotBlank(message = "联系人姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactName;

    /**
     * 手机号码
     */
    //@NotBlank(message = "手机号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobile;

    /**
     * 固定电话
     */
    //@NotBlank(message = "固定电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 邮箱地址
     */
    //@NotBlank(message = "邮箱地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 微信号
     */
    //@NotBlank(message = "微信号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wechat;

    /**
     * 职务
     */
    //@NotBlank(message = "职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String position;

    /**
     * 性别
     */
    //@NotNull(message = "性别不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gender;

    /**
     * 是否决策人
     */
    //@NotNull(message = "是否决策人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isDecisionMaker;

    /**
     * 联系地址
     */
    //@NotBlank(message = "联系地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 备注信息
     */
    //@NotBlank(message = "备注信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    private Date followTime;

    private String fileUrl;
    private Date createTime;

    private String ossid;
}
