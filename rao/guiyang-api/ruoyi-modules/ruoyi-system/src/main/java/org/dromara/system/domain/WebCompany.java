package org.dromara.system.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 企业信息对象 web_company
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("web_company")
public class WebCompany extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "companyId", type = IdType.AUTO)
    private Long companyId;

    /**
     * 公司名称
     */
    @TableField("companyName")
    private String companyName;

    /**
     * 公司Logo地址
     */
    @TableField("logoUrl")
    private String logoUrl;

    /**
     * 公司简介
     */
    @TableField("description")
    private String description;

    /**
     * 公司地址
     */
    @TableField("address")
    private String address;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 联系邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 公司官网
     */
    @TableField("website")
    private String website;

    /**
     * 产品主键
     */
    @TableField("productId")
    private Long productId;

    /**
     * 经度
     */
    @TableField("longitude")
    private String longitude;

    /**
     * 纬度
     */
    @TableField("latitude")
    private String latitude;


    @TableField("order_num")
    private Integer orderNum;

    @TableField("status")
    private Integer status;




}
