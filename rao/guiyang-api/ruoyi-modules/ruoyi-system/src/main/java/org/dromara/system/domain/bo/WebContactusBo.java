package org.dromara.system.domain.bo;

import org.dromara.system.domain.WebContactus;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 官网联系我们的提交单业务对象 web_contactus
 *
 * @author Xsx
 * @date 2025-10-23
 */
@Data
@AutoMapper(target = WebContactus.class, reverseConvertGenerate = false)
public class WebContactusBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 邮箱
     */
    @Email(message = "邮箱格式不正确",groups = { AddGroup.class, EditGroup.class })
    private String mailbox;

    /**
     * 公司
     */
    @NotBlank(message = "公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String company;

    /**
     * 项目
     */
    private String project;

    /**
     * 电话
     */
    @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    @Pattern(
        regexp = "^(1[3-9]\\d{9})|(0\\d{2,3}-?\\d{7,8})|((0\\d{2,3})?\\d{7,8})|(0\\d{2,3}\\s?\\d{7,8})|(\\(0\\d{2,3}\\)\\s?\\d{7,8})(-|\\s?ext\\.)?\\d{1,5}?$",
        message = "电话号码格式不正确（支持手机号、固定电话及分机号）",
        groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 咨询内容
     */
    @NotBlank(message = "咨询内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String consultationContent;

    /**
     * 主机地址
     */
    private String conIp;



}
