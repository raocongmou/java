package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 境外客户信息对象 ie_customers
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_customers")
public class IeCustomers extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户编号
     */
    @TableField("custno")
    private String custno;

    /**
     * 英文名
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 客户简称
     */
    @TableField("abbreviation")
    private String abbreviation;

    /**
     * 英文地址
     */
    @TableField("coaddre")
    private String coaddre;

    /**
     * 国家英文
     */
    @TableField("countrye")
    private String countrye;

    /**
     * 国家中文
     */
    @TableField("countryc")
    private String countryc;

    /**
     * 电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 电子邮件
     */
    @TableField("email")
    private String email;

    /**
     * 移动电话
     */
    @TableField("BP")
    private String BP;




}
