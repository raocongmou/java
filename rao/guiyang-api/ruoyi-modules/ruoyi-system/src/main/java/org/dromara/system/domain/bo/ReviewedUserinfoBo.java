package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.ReviewedUserinfo;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.util.Date;

/**
 * 首页注册的待审核用户信息业务对象 reviewed_userinfo
 *
 * @author Xsx
 * @date 2025-07-14
 */
@Data
@AutoMapper(target = ReviewedUserinfo.class, reverseConvertGenerate = false)
public class ReviewedUserinfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 注册类型  u 注册客户 c 注册服务商
     */
    @NotBlank(message = "注册类型  u 注册客户 c 注册服务商 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String formtype;

    /**
     * 公司/个人名称
     */
    @NotBlank(message = "公司/个人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 公司地址
     */
    @NotBlank(message = "公司地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String addr;

    /**
     * 类型 0  外综服企业  1  物流服务商  2 生产企业 3 贸易公司  4 个人
     */
    @NotBlank(message = "类型 0  外综服企业  1  物流服务商  2 生产企业 3 贸易公司  4 个人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 注册用户名
     */
    @NotBlank(message = "注册用户名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String username;

    /**
     * 注册密码
     */
    @NotBlank(message = "注册密码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String password;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobile;


    private Date createtime;


    /**
     * 是否已创建登录信息
     */
    private Integer isCreate;
    /**
     * 0 未审核 1 已审核 2 审核不通过
     */
    private Integer status;

    /**
     * 查看时间
     */
    @JsonProperty("accepted_time")
    private Date acceptedTime;

    /**
     *是否已查看条款 0 否 1 是
     */
    @JsonProperty("accepted_terms")
    private String acceptedTerms;
    /**
     * 查看IP
     */
    @JsonProperty("accepted_ip")
    private String acceptedIp;

    /**
     * 综服业务服务企业名称
     */
    @JsonProperty("company_title")
    private String companyTitle;

    @JsonProperty("tenant_id")
    private String tenantId;

}
