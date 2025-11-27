package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 启信宝主对象 ie_vendors_gszm
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_gszm")
public class IeVendorsGszm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 企业EID
     */
    @TableId(value = "eid", type = IdType.INPUT)
    private String eid;

    /**
     * 注册号
     */
    @TableField("reg_no")
    private String regNo;

    /**
     * 社会信用代码
     */
    @TableField("credit_no")
    private String creditNo;

    /**
     * $column.columnComment
     */
    @TableField("org_no")
    private String orgNo;

    /**
     * 公司名称
     */
    @TableField("name")
    private String name;

    /**
     * 企业类型
     */
    @TableField("econ_kind")
    private String econKind;

    /**
     * $column.columnComment
     */
    @TableField("regist_capi")
    private String registCapi;

    /**
     * $column.columnComment
     */
    @TableField("actual_capi")
    private String actualCapi;

    /**
     * 经营范围
     */
    @TableField("scope")
    private String scope;

    /**
     * 经营期限起始日期
     */
    @TableField("term_start")
    private Date termStart;

    /**
     * 经营期限结束日期
     */
    @TableField("term_end")
    private Date termEnd;

    /**
     * $column.columnComment
     */
    @TableField("check_date")
    private Date checkDate;

    /**
     * $column.columnComment
     */
    @TableField("belong_org")
    private String belongOrg;

    /**
     * 法定代表人
     */
    @TableField("oper_name")
    private String operName;

    /**
     * 成立日期
     */
    @TableField("start_date")
    private Date startDate;

    /**
     * $column.columnComment
     */
    @TableField("status")
    private String status;

    /**
     * 注册资本(新)
     */
    @TableField("regist_capi_new")
    private String registCapiNew;

    /**
     * 货币单位
     */
    @TableField("currency_unit")
    private String currencyUnit;

    /**
     * 企业状态码
     */
    @TableField("new_status_code")
    private String newStatusCode;

    /**
     * 地址
     */
    @TableField("address")
    private String address;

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
     * 网址
     */
    @TableField("web_url")
    private String webUrl;

    /**
     * 域名
     */
    @TableField("domain")
    private String domain;

    /**
     * 分支机构
     */
    @TableField("subsidiary_name")
    private String subsidiaryName;




}
