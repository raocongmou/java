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
 * 合作方基本信息对象 hr_entrustinfo
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hr_entrustinfo")
public class HrEntrustinfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "sid", type = IdType.AUTO)
    private Long sid;

    /**
     * 用户id
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 法人代表
     */
    @TableField("legalman")
    private String legalman;

    /**
     * 注册资本(万元)
     */
    @TableField("registeredcap")
    private BigDecimal registeredcap;

    /**
     * 成立日期
     */
    @TableField("startdate")
    private Date startdate;

    /**
     * 联系人1
     */
    @TableField("contactc1")
    private String contactc1;

    /**
     * 联系人2
     */
    @TableField("contactc2")
    private String contactc2;

    /**
     * 联系人3
     */
    @TableField("contactc3")
    private String contactc3;

    /**
     * 电话1
     */
    @TableField("phone1")
    private String phone1;

    /**
     * 电话2
     */
    @TableField("phone2")
    private String phone2;

    /**
     * 电话3
     */
    @TableField("phone3")
    private String phone3;

    /**
     * 手机1
     */
    @TableField("bp1")
    private String bp1;

    /**
     * 手机2
     */
    @TableField("bp2")
    private String bp2;

    /**
     * 手机3
     */
    @TableField("bp3")
    private String bp3;

    @TableField("tenant_id")
    private String tenantId;




}
