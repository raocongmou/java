package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.util.Date;

/**
 * 客户对象 fa_facrm_customer
 *
 * @author LionLi
 * @date 2025-08-01
 */
@Data
@DS("kingbase")
@TableName("fa_facrm_customer")
public class FaFacrmCustomer {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户名称
     */
    @TableField("name")
    private String name;

    /**
     * 手机
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 电话
     */
    @TableField("telephone")
    private String telephone;

    /**
     * 成交状态0未成交1成交
     */
    @TableField("deal_status")
    private Long dealStatus;

    /**
     * 成交时间
     */
    @TableField("deal_time")
    private Date dealTime;

    /**
     * 1锁定
     */
    @TableField("is_lock")
    private Long isLock;

    /**
     * 客户级别ID
     */
    @TableField("level")
    private Long level;

    /**
     * 客户行业ID
     */
    @TableField("industry")
    private Long industry;

    /**
     *  客户标签  1 贸易企业  2 服务企业
     */
    @TableField("tags")
    private String tags;

    /**
     * 客户来源ID
     */
    @TableField("source")
    private Long source;

    /**
     * 网址
     */
    @TableField("website")
    private String website;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 创建人ID
     */
    @TableField("create_user_id")
    private Long createUserId;

    /**
     * 负责人ID
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 前台用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 只读权限
     */
    @TableField("ro_user_id")
    private String roUserId;

    /**
     * 读写权限
     */
    @TableField("rw_user_id")
    private String rwUserId;

    /**
     * 省份id
     */
    @TableField("province")
    private Long province;

    /**
     * 城市ID
     */
    @TableField("city")
    private Long city;

    /**
     * 区域ID
     */
    @TableField("area")
    private Long area;

    /**
     * 详细地址
     */
    @TableField("detail_address")
    private String detailAddress;

    /**
     * 地理位置经度
     */
    @TableField("lng")
    private Long lng;

    /**
     * 地理位置维度
     */
    @TableField("lat")
    private Long lat;

    /**
     * 下次联系时间
     */
    @TableField("next_time")
    private Date nextTime;

    /**
     * 最后跟进时间
     */
    @TableField("follow_time")
    private Date followTime;

    /**
     * 删除时间
     */
    @TableField("delete_time")
    private Date deleteTime;

    /**
     * 领取时间
     */
    @TableField("collect_time")
    private Date collectTime;

    /**
     * 微信
     */
    @TableField("weixin")
    private String weixin;

    /**
     * QQ
     */
    @TableField("qq")
    private Long qq;

    /**
     * 是否转化
     */
    @TableField("is_zhuanhua")
    private Long isZhuanhua;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private Date updateTime;


}
