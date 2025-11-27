package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.CrmRecordContact;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 跟进记录视图对象 crm_record_contact
 *
 * @author LionLi
 * @date 2025-08-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CrmRecordContact.class)
public class CrmRecordContactVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    //@JsonProperty("id")
    private Long id;

    /**
     *
     */
    @ExcelProperty(value = "")
    //@JsonProperty("relation_id")
    private String relationId;

    /**
     * 记录类型
     */
    @ExcelProperty(value = "记录类型")
    //@JsonProperty("record_type")
    private Long recordType;

    /**
     * 跟进内容
     */
    @ExcelProperty(value = "跟进内容")
    //@JsonProperty("follow_content")
    private String followContent;

    /**
     * 创建人
     */
    //@JsonProperty("creator")
    private String creator;

    @ExcelProperty(value = "创建人")
    private String creatorName;

    /**
     * 下次跟进时间
     */
    @ExcelProperty(value = "下次跟进时间")
    //@JsonProperty("next_follow_time")
    private Date nextFollowTime;

    /**
     * 跟进方式
     */
    //@JsonProperty("follow_type")
    private String followType;

    @ExcelProperty(value = "跟进方式")
    private String followTypeName;

    /**
     * 联系人姓名
     */
    @ExcelProperty(value = "联系人姓名")
    //@JsonProperty("contact_name")
    private String contactName;

    /**
     * 手机号码
     */
    @ExcelProperty(value = "手机号码")
    //@JsonProperty("mobile")
    private String mobile;

    /**
     * 固定电话
     */
    @ExcelProperty(value = "固定电话")
    //@JsonProperty("phone")
    private String phone;

    /**
     * 邮箱地址
     */
    @ExcelProperty(value = "邮箱地址")
    //@JsonProperty("email")
    private String email;

    /**
     * 微信号
     */
    @ExcelProperty(value = "微信号")
    //@JsonProperty("wechat")
    private String wechat;

    /**
     * 职务
     */
    @ExcelProperty(value = "职务")
    //@JsonProperty("position")
    private String position;

    /**
     * 性别
     */
    //@JsonProperty("gender")
    private Long gender;

    @ExcelProperty(value = "性别")
    private String genderName;

    /**
     * 是否决策人
     */
    //@JsonProperty("is_decision_maker")
    private Long isDecisionMaker;

    @ExcelProperty(value = "是否决策人")
    private String isDecisionMakerName;

    /**
     * 联系地址
     */
    @ExcelProperty(value = "联系地址")
    //@JsonProperty("address")
    private String address;

    /**
     * 备注信息
     */
    @ExcelProperty(value = "备注信息")
    //@JsonProperty("remark")
    private String remark;

    private Date followTime;

    private String fileUrl;

    private Date createTime;

    private String ossid;
}
