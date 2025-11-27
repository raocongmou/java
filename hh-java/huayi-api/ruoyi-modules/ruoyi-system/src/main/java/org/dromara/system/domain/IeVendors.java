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
 * 国内公司对象 ie_vendors
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors")
public class IeVendors extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 供应商编号/国内公司号
     */
    @TableId(value = "vendorno", type = IdType.INPUT )
    private String vendorno;

    /**
     * 英文名
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 中文名
     */
    @TableField("conamec")
    private String conamec;

    /**
     * 简称
     */
    @TableField("abbreviation")
    private String abbreviation;

    /**
     * 国家/地区
     */
    @TableField("countrye")
    private String countrye;

    /**
     * 州/省
     */
    @TableField("statee")
    private String statee;

    /**
     * 城市
     */
    @TableField("citye")
    private String citye;

    /**
     * 地址
     */
    @TableField("coaddre")
    private String coaddre;

    /**
     * 邮编
     */
    @TableField("zipcode")
    private String zipcode;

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
     * 电子邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 信誉度
     */
    @TableField("grade")
    private String grade;

    /**
     * $column.columnComment
     */
    @TableField("monthsofcontact")
    private Long monthsofcontact;

    /**
     * 公司状态
     */
    @TableField("status")
    private String status;

    /**
     * $column.columnComment
     */
    @TableField("minorderquan")
    private String minorderquan;

    /**
     * $column.columnComment
     */
    @TableField("firactdate")
    private Date firactdate;

    /**
     * $column.columnComment
     */
    @TableField("lastactdate")
    private Date lastactdate;

    /**
     * $column.columnComment
     */
    @TableField("accountmg")
    private Long accountmg;

    /**
     * $column.columnComment
     */
    @TableField("qastatus")
    private String qastatus;

    /**
     * $column.columnComment
     */
    @TableField("lastauditdate")
    private Date lastauditdate;

    /**
     * 公司类型
     */
    @TableField("cotype")
    private String cotype;

    /**
     * 年销售额
     */
    @TableField("salevolume")
    private Long salevolume;

    /**
     * $column.columnComment
     */
    @TableField("description")
    private String description;

    /**
     * 概况描述
     */
    @TableField("facility")
    private String facility;

    /**
     * $column.columnComment
     */
    @TableField("authority")
    private String authority;

    /**
     * 竞争能力
     */
    @TableField("competionsituation")
    private String competionsituation;

    /**
     * 所属公司
     */
    @TableField("specialremarks")
    private String specialremarks;

    /**
     * $column.columnComment
     */
    @TableField("vendorid")
    private String vendorid;

    /**
     * $column.columnComment
     */
    @TableField("accno")
    private String accno;

    /**
     * 税号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 银行账户
     */
    @TableField("accountno")
    private String accountno;

    /**
     * 开户行
     */
    @TableField("bankname")
    private String bankname;

    /**
     * $column.columnComment
     */
    @TableField("creditquota")
    private Long creditquota;

    /**
     * 法人代表
     */
    @TableField("legalman")
    private String legalman;

    /**
     * $column.columnComment
     */
    @TableField("vendorc1")
    private String vendorc1;

    /**
     * $column.columnComment
     */
    @TableField("vendorc2")
    private String vendorc2;

    /**
     * $column.columnComment
     */
    @TableField("vendorc3")
    private String vendorc3;

    /**
     * $column.columnComment
     */
    @TableField("fenlmc")
    private String fenlmc;

    /**
     * 国内客户给公司的号
     */
    @TableField("spplyno")
    private String spplyno;

    /**
     * 公司性质 V 供货商 C 客户 B 供货商客户 A 报关公司
     */
    @TableField("vndcst")
    private String vndcst;

    /**
     * 共享标识 N 不共享 D 部门共享 Y 公司共享
     */
    @TableField("sharesign")
    private String sharesign;

    /**
     * 网址
     */
    @TableField("IPName")
    private String ipName;

    /**
     * $column.columnComment
     */
    @TableField("contrlb")
    private String contrlb;

    /**
     * 联系人
     */
    @TableField("contact")
    private String contact;

    /**
     * 职务
     */
    @TableField("title")
    private String title;

    /**
     * 检验要求
     */
    @TableField("shipdesc")
    private String shipdesc;

    /**
     * 用户id
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     * $column.columnComment
     */
    @TableField("GroupID")
    private Long GroupID;

    /**
     * 部门
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     * 建立日期
     */
    @TableField("ContactDate")
    private Date ContactDate;

    /**
     * 评价
     */
    @TableField("appraisement")
    private String appraisement;

    /**
     * 录入人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 管理员
     */
    @TableField("Mngid")
    private Long Mngid;

    /**
     * 注册时间
     */
    @TableField("MngDate")
    private Date MngDate;

    /**
     * 录入人修改 Y 是 N 否
     */
    @TableField("MngFlag")
    private String MngFlag;

    /**
     * 营业执照号
     */
    @TableField("SalesLicence")
    private String SalesLicence;

    /**
     * 注册资本
     */
    @TableField("RegisteredCap")
    private Double RegisteredCap;

    /**
     * 主营业务/经营范围
     */
    @TableField("WorkingArea")
    private String WorkingArea;

    /**
     * 联行号
     */
    @TableField("banknum")
    private String banknum;

    /**
     * 所属银行
     */
    @TableField("ownbank")
    private String ownbank;

    /**
     * 启信宝 1 是 0 否
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 启信宝类型 2 固定 1 变动 0 无
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * $column.columnComment
     */
    @TableField("flag3")
    private Long flag3;

    /**
     * $column.columnComment
     */
    @TableField("eid")
    private String eid;

    /**
     * $column.columnComment
     */
    @TableField("serialnum")
    private String serialnum;

    /**
     * $column.columnComment
     */
    @TableField("rename")
    private String rename;

    /**
     * $column.columnComment
     */
    @TableField("renamedate")
    private Date renamedate;




}
