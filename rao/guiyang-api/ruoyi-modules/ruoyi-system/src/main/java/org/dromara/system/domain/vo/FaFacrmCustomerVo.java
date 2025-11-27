package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.FaFacrmCustomer;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 客户视图对象 fa_facrm_customer
 *
 * @author LionLi
 * @date 2025-08-01
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = FaFacrmCustomer.class)
public class FaFacrmCustomerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    //@JsonProperty("id")
    private Long id;

    /**
     * 客户名称
     */
    @ExcelProperty(value = "客户名称")
    //@JsonProperty("name")
    private String name;

    /**
     * 手机
     */
    @ExcelProperty(value = "手机")
    //@JsonProperty("mobile")
    private String mobile;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    //@JsonProperty("telephone")
    private String telephone;

    /**
     * 成交状态0未成交1成交
     */
    @ExcelProperty(value = "成交状态0未成交1成交")
    //@JsonProperty("deal_status")
    private Long dealStatus;

    /**
     * 成交时间
     */
    @ExcelProperty(value = "成交时间")
    //@JsonProperty("deal_time")
    private Date dealTime;

    /**
     * 1锁定
     */
    @ExcelProperty(value = "1锁定")
    //@JsonProperty("is_lock")
    private Long isLock;

    /**
     * 客户级别ID
     */
    //@JsonProperty("level")
    private Long level;

    @ExcelProperty(value = "客户级别")
    private String levelName;

    /**
     * 客户行业ID
     */
    //@JsonProperty("industry")
    private Long industry;

    @ExcelProperty(value = "客户行业")
    private String industryName;

    /**
     *  客户标签  1 贸易企业  2 服务企业
     */
    //@JsonProperty("tags")
    private String tags;


    @ExcelProperty(value = "客户标签")
    private String tagsName;

    /**
     * 客户来源ID
     */
    //@JsonProperty("source")
    private Long source;

    @ExcelProperty(value = "客户来源")
    private String sourceName;

    /**
     * 网址
     */
    @ExcelProperty(value = "网址")
    //@JsonProperty("website")
    private String website;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    //@JsonProperty("remark")
    private String remark;

    /**
     * 创建人ID
     */
    //@JsonProperty("create_user_id")
    private Long createUserId;

    @ExcelProperty(value = "创建人")
    private String createUserName;

    /**
     * 负责人ID
     */
    //@JsonProperty("owner_user_id")
    private Long ownerUserId;

    @ExcelProperty(value = "负责人")
    private String ownerUserName;

    /**
     * 前台用户ID
     */
    @ExcelProperty(value = "前台用户ID")
    //@JsonProperty("user_id")
    private Long userId;

    /**
     * 只读权限
     */
    @ExcelProperty(value = "只读权限")
    //@JsonProperty("ro_user_id")
    private String roUserId;

    /**
     * 读写权限
     */
    @ExcelProperty(value = "读写权限")
    //@JsonProperty("rw_user_id")
    private String rwUserId;

    /**
     * 省份id
     */
    @ExcelProperty(value = "省份id")
    //@JsonProperty("province")
    private Long province;

    /**
     * 城市ID
     */
    @ExcelProperty(value = "城市ID")
    //@JsonProperty("city")
    private Long city;

    /**
     * 区域ID
     */
    @ExcelProperty(value = "区域ID")
    //@JsonProperty("area")
    private Long area;

    /**
     * 详细地址
     */
    @ExcelProperty(value = "详细地址")
    //@JsonProperty("detail_address")
    private String detailAddress;

    /**
     * 地理位置经度
     */
    @ExcelProperty(value = "地理位置经度")
    //@JsonProperty("lng")
    private Long lng;

    /**
     * 地理位置维度
     */
    @ExcelProperty(value = "地理位置维度")
    //@JsonProperty("lat")
    private Long lat;

    /**
     * 下次联系时间
     */
    @ExcelProperty(value = "下次联系时间")
    //@JsonProperty("next_time")
    private Date nextTime;

    /**
     * 最后跟进时间
     */
    @ExcelProperty(value = "最后跟进时间")
    //@JsonProperty("follow_time")
    private Date followTime;

    /**
     * 删除时间
     */
    @ExcelProperty(value = "删除时间")
    //@JsonProperty("delete_time")
    private Date deleteTime;

    /**
     * 领取时间
     */
    @ExcelProperty(value = "领取时间")
    //@JsonProperty("collect_time")
    private Date collectTime;

    /**
     * 微信
     */
    @ExcelProperty(value = "微信")
    //@JsonProperty("weixin")
    private String weixin;

    /**
     * QQ
     */
    @ExcelProperty(value = "QQ")
    //@JsonProperty("qq")
    private Long qq;

    /**
     * 是否转化
     */
    //@JsonProperty("is_zhuanhua")
    private Long isZhuanhua;

    @ExcelProperty(value = "是否转化")
    private String isZhuanhuaName;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;

    private List<CrmRecordContactVo> followUpList;
    private List<CrmRecordContactVo> linkmanList;
}
