package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 官网联系我们的提交单对象 web_contactus
 *
 * @author Xsx
 * @date 2025-10-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("web_contactus")
public class WebContactus extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;

    /**
     * 邮箱
     */
    @TableField("mailbox")
    private String mailbox;

    /**
     * 公司
     */
    @TableField("company")
    private String company;

    /**
     * 项目
     */
    @TableField("project")
    private String project;

    /**
     * 电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 咨询内容
     */
    @TableField("consultation_content")
    private String consultationContent;

    /**
     * 主机地址
     */
    @TableField("con_ip")
    private String conIp;




}
