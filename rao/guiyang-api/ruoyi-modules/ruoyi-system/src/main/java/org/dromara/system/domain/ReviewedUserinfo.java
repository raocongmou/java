package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 首页注册的待审核用户信息对象 reviewed_userinfo
 *
 * @author Xsx
 * @date 2025-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("reviewed_userinfo")
public class ReviewedUserinfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 注册类型  u 注册客户 c 注册服务商
     */
    @TableField("formtype")
    private String formtype;

    /**
     * 公司/个人名称
     */
    @TableField("title")
    private String title;

    /**
     * 公司地址
     */
    @TableField("addr")
    private String addr;

    /**
     * 类型 0  外综服企业  1  物流服务商  2 生产企业 3 贸易公司  4 个人
     */
    @TableField("type")
    private String type;

    /**
     * 注册用户名
     */
    @TableField("username")
    private String username;

    /**
     * 注册密码
     */
    @TableField("password")
    private String password;

    /**
     * 联系电话
     */
    @TableField("mobile")
    private String mobile;

    @TableField("createtime")
    private Date createtime;


    /**
     * 是否已创建登录信息
     */
    @TableField("is_create")
    private Integer isCreate;
    /**
     * 0 未审核 1 已审核 2 审核不通过
     */
    @TableField("status")
    private Integer status;

    /**
     * 查看时间
     */
    @TableField("accepted_time")
    private Date acceptedTime;

    /**
     *是否已查看条款 0 否 1 是
     */
    @TableField("accepted_terms")
    private String acceptedTerms;
    /**
     * 查看IP
     */
    @TableField("accepted_ip")
    private String acceptedIp;

    @TableField("company_title")
    private String companyTitle;
    @TableField("tenant_id")
    private String tenantId;
}
