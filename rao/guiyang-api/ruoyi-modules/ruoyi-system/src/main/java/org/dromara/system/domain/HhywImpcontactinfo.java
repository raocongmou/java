package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 联系信息明细对象 hhyw_impcontactinfo
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impcontactinfo")
public class HhywImpcontactinfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 公司名称
     */
    @TableField("coname")
    private String coname;

    /**
     * 地址
     */
    @TableField("coaddr")
    private String coaddr;

    /**
     * 国家
     */
    @TableField("country")
    private String country;

    /**
     * 州/省
     */
    @TableField("state")
    private String state;

    /**
     * 城市
     */
    @TableField("city")
    private String city;

    /**
     * 联系人
     */
    @TableField("contact")
    private String contact;

    /**
     * 电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 邮编
     */
    @TableField("zipcode")
    private String zipcode;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 关联主表ID
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 联系信息表ID
     */
    @TableField("continfoid")
    private Long continfoid;

    /**
     * 记录类型，B 公司 C 客户 A 委托方
     */
    @TableField("controla")
    private String controla;
}
