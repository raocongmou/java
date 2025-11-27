package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.FaFacrmCustomer;

import java.io.Serial;
import java.util.Date;
import java.util.List;

/**
 * 客户业务对象 fa_facrm_customer
 *
 * @author LionLi
 * @date 2025-08-01
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = FaFacrmCustomer.class, reverseConvertGenerate = false)
public class FaFacrmCustomerBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @NotNull(message = "ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 客户名称
     */
    @NotBlank(message = "客户名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 手机
     */
    //@NotBlank(message = "手机不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobile;

    /**
     * 电话
     */
    //@NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String telephone;

    /**
     * 成交状态0未成交1成交
     */
    //@NotNull(message = "成交状态0未成交1成交不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dealStatus;

    /**
     * 成交时间
     */
    //@NotNull(message = "成交时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date dealTime;

    /**
     * 1锁定
     */
    //@NotNull(message = "1锁定不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isLock;

    /**
     * 客户级别ID
     */
    @NotNull(message = "客户级别不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long level;

    /**
     * 客户行业ID
     */
    @NotNull(message = "客户行业不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long industry;

    /**
     *  客户标签  1 贸易企业  2 服务企业
     */
    //@NotBlank(message = " 客户标签不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tags;

    /**
     * 客户来源ID
     */
    @NotNull(message = "客户来源不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long source;

    /**
     * 网址
     */
    //@NotBlank(message = "网址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String website;

    /**
     * 备注
     */
    //@NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 创建人ID
     */
    //@NotNull(message = "创建人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long createUserId;

    /**
     * 负责人ID
     */
    //@NotNull(message = "负责人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ownerUserId;

    /**
     * 前台用户ID
     */
    //@NotNull(message = "前台用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 只读权限
     */
    //@NotBlank(message = "只读权限不能为空", groups = { AddGroup.class, EditGroup.class })
    private String roUserId;

    /**
     * 读写权限
     */
    //@NotBlank(message = "读写权限不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rwUserId;

    /**
     * 省份id
     */
    //@NotNull(message = "省份id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long province;

    /**
     * 城市ID
     */
    //@NotNull(message = "城市ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long city;

    /**
     * 区域ID
     */
   // @NotNull(message = "区域ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long area;

    /**
     * 详细地址
     */
    //@NotBlank(message = "详细地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String detailAddress;

    /**
     * 地理位置经度
     */
    //@NotNull(message = "地理位置经度不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long lng;

    /**
     * 地理位置维度
     */
    //@NotNull(message = "地理位置维度不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long lat;

    /**
     * 下次联系时间
     */
    //@NotNull(message = "下次联系时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date nextTime;

    /**
     * 最后跟进时间
     */
    //@NotNull(message = "最后跟进时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date followTime;

    /**
     * 删除时间
     */
    //@NotNull(message = "删除时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date deleteTime;

    /**
     * 领取时间
     */
    //@NotNull(message = "领取时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date collectTime;

    /**
     * 微信
     */
    //@NotBlank(message = "微信不能为空", groups = { AddGroup.class, EditGroup.class })
    private String weixin;

    /**
     * QQ
     */
    //@NotNull(message = "QQ不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long qq;

    /**
     * 是否转化
     */
    //@NotNull(message = "是否转化不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isZhuanhua;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    private Integer flag;

    private List<CrmRecordContactBo> boList;
}
