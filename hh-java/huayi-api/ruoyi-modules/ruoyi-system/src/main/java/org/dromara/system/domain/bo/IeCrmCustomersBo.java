package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeCrmCustomers;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 客户资料业务对象 ie_crm_customers
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Data
@AutoMapper(target = IeCrmCustomers.class, reverseConvertGenerate = false)
public class IeCrmCustomersBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 客户号
     */
    @NotBlank(message = "客户号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 简称
     */
    @NotBlank(message = "简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String abbr;

    /**
     * 公司名称
     */
    @NotBlank(message = "公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamec;

    /**
     * 英文名
     */
    @NotBlank(message = "英文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long protect;

    /**
     * 关联业务员
     */
    @NotNull(message = "关联业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 来源
     */
    @NotBlank(message = "来源不能为空", groups = { AddGroup.class, EditGroup.class })
    private String source;

    /**
     * 注册时间
     */
    @NotNull(message = "注册时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date registerdate;

    /**
     * 制单人
     */
    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 状态
     */
    @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 贸易类型
     */
    @NotBlank(message = "贸易类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradetype;

    /**
     * 地区
     */
    @NotBlank(message = "地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String region;

    /**
     * 国家
     */
    @NotBlank(message = "国家不能为空", groups = { AddGroup.class, EditGroup.class })
    private String country;

    /**
     * 城市
     */
    @NotBlank(message = "城市不能为空", groups = { AddGroup.class, EditGroup.class })
    private String city;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String addr;

    /**
     * 邮编
     */
    @NotBlank(message = "邮编不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zipcode;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 传真
     */
    @NotBlank(message = "传真不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fax;

    /**
     * 公司网站
     */
    @NotBlank(message = "公司网站不能为空", groups = { AddGroup.class, EditGroup.class })
    private String website;

    /**
     * 电子邮箱
     */
    @NotBlank(message = "电子邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 主营业务
     */
    @NotBlank(message = "主营业务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String businessscope;

    /**
     * 市场覆盖
     */
    @NotBlank(message = "市场覆盖不能为空", groups = { AddGroup.class, EditGroup.class })
    private String marketcoverage;

    /**
     * 注册资金
     */
    @NotNull(message = "注册资金不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal registercapital;

    /**
     * 营业执照
     */
    @NotBlank(message = "营业执照不能为空", groups = { AddGroup.class, EditGroup.class })
    private String businesslicense;

    /**
     * 税号
     */
    @NotBlank(message = "税号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxregistration;

    /**
     * 年销售额
     */
    @NotNull(message = "年销售额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal annualsales;

    /**
     * 年采购额
     */
    @NotNull(message = "年采购额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal annualpurchase;

    /**
     * 市场渠道
     */
    @NotBlank(message = "市场渠道不能为空", groups = { AddGroup.class, EditGroup.class })
    private String marketchannel;

    /**
     * 市场定位
     */
    @NotBlank(message = "市场定位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String marketposition;

    /**
     * 产品质量
     */
    @NotBlank(message = "产品质量不能为空", groups = { AddGroup.class, EditGroup.class })
    private String qualityrequirement;

    /**
     * 竞争情况
     */
    @NotBlank(message = "竞争情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private String competitor;

    /**
     * 主要客户
     */
    @NotBlank(message = "主要客户不能为空", groups = { AddGroup.class, EditGroup.class })
    private String majorcustomers;

    /**
     * 主要供应商
     */
    @NotBlank(message = "主要供应商不能为空", groups = { AddGroup.class, EditGroup.class })
    private String majorvendor;

    /**
     * 其他
     */
    @NotBlank(message = "其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private String otherequire;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String memo;

    /**
     * 联系人
     */
    @NotBlank(message = "联系人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contacts;

    /**
     * 职位
     */
    @NotBlank(message = "职位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String duty;

    /**
     * 验证时间
     */
    @NotNull(message = "验证时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date validdate;

    /**
     * 所属公司
     */
    @NotBlank(message = "所属公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 制单人编号
     */
    @NotBlank(message = "制单人编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String empno;

    /**
     * 1
     */
    @NotBlank(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String prepay;

    /**
     * 1
     */
    @NotBlank(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String prereport;

    /**
     * 1
     */
    @NotBlank(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String offenline;



}
