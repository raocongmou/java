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
 * 客户资料对象 ie_crm_customers
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_crm_customers")
public class IeCrmCustomers extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * 客户号
     */
    @TableField("custno")
    private String custno;

    /**
     * 简称
     */
    @TableField("abbr")
    private String abbr;

    /**
     * 公司名称
     */
    @TableField("conamec")
    private String conamec;

    /**
     * 英文名
     */
    @TableField("conamee")
    private String conamee;

    /**
     * $column.columnComment
     */
    @TableField("protect")
    private Long protect;

    /**
     * 关联业务员
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 来源
     */
    @TableField("source")
    private String source;

    /**
     * 注册时间
     */
    @TableField("registerdate")
    private Date registerdate;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 状态
     */
    @TableField("status")
    private String status;

    /**
     * 贸易类型
     */
    @TableField("tradetype")
    private String tradetype;

    /**
     * 地区
     */
    @TableField("region")
    private String region;

    /**
     * 国家
     */
    @TableField("country")
    private String country;

    /**
     * 城市
     */
    @TableField("city")
    private String city;

    /**
     * 地址
     */
    @TableField("addr")
    private String addr;

    /**
     * 邮编
     */
    @TableField("zipcode")
    private String zipcode;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 公司网站
     */
    @TableField("website")
    private String website;

    /**
     * 电子邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 主营业务
     */
    @TableField("businessscope")
    private String businessscope;

    /**
     * 市场覆盖
     */
    @TableField("marketcoverage")
    private String marketcoverage;

    /**
     * 注册资金
     */
    @TableField("registercapital")
    private BigDecimal registercapital;

    /**
     * 营业执照
     */
    @TableField("businesslicense")
    private String businesslicense;

    /**
     * 税号
     */
    @TableField("taxregistration")
    private String taxregistration;

    /**
     * 年销售额
     */
    @TableField("annualsales")
    private BigDecimal annualsales;

    /**
     * 年采购额
     */
    @TableField("annualpurchase")
    private BigDecimal annualpurchase;

    /**
     * 市场渠道
     */
    @TableField("marketchannel")
    private String marketchannel;

    /**
     * 市场定位
     */
    @TableField("marketposition")
    private String marketposition;

    /**
     * 产品质量
     */
    @TableField("qualityrequirement")
    private String qualityrequirement;

    /**
     * 竞争情况
     */
    @TableField("competitor")
    private String competitor;

    /**
     * 主要客户
     */
    @TableField("majorcustomers")
    private String majorcustomers;

    /**
     * 主要供应商
     */
    @TableField("majorvendor")
    private String majorvendor;

    /**
     * 其他
     */
    @TableField("otherequire")
    private String otherequire;

    /**
     * 备注
     */
    @TableField("memo")
    private String memo;

    /**
     * 联系人
     */
    @TableField("contacts")
    private String contacts;

    /**
     * 职位
     */
    @TableField("duty")
    private String duty;

    /**
     * 验证时间
     */
    @TableField("validdate")
    private Date validdate;

    /**
     * 所属公司
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 合作方编号
     */
    @TableField("empno")
    private String empno;

    /**
     * 1
     */
    @TableField("prepay")
    private String prepay;

    /**
     * 1
     */
    @TableField("prereport")
    private String prereport;

    /**
     * 1
     */
    @TableField("offenline")
    private String offenline;




}
