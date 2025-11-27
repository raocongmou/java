package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.util.Date;

/**
 * 跟进记录对象 crm_record_contact
 *
 * @author LionLi
 * @date 2025-08-04
 */
@Data
@DS("kingbase")
@TableName("crm_record_contact")
public class CrmRecordContact {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     *
     */
    @TableField("relation_id")
    private String relationId;

    /**
     * 记录类型
     */
    @TableField("record_type")
    private Long recordType;

    /**
     * 跟进内容
     */
    @TableField("follow_content")
    private String followContent;

    /**
     * 创建人
     */
    @TableField("creator")
    private String creator;

    /**
     * 本次跟进时间
     */
    @TableField("follow_time")
    private Date followTime;

    /**
     * 下次跟进时间
     */
    @TableField("next_follow_time")
    private Date nextFollowTime;

    /**
     * 跟进方式
     */
    @TableField("follow_type")
    private String followType;

    /**
     * 联系人姓名
     */
    @TableField("contact_name")
    private String contactName;

    /**
     * 手机号码
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 固定电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 邮箱地址
     */
    @TableField("email")
    private String email;

    /**
     * 微信号
     */
    @TableField("wechat")
    private String wechat;

    /**
     * 职务
     */
    @TableField("position")
    private String position;

    /**
     * 性别
     */
    @TableField("gender")
    private Long gender;

    /**
     * 是否决策人
     */
    @TableField("is_decision_maker")
    private Long isDecisionMaker;

    /**
     * 联系地址
     */
    @TableField("address")
    private String address;

    /**
     * 备注信息
     */
    @TableField("remark")
    private String remark;

    @TableField("file_url")
    private String fileUrl;

    @TableField("create_time")
    private Date createTime;

    @TableField("ossid")
    private String ossid;
}
