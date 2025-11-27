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
 * 商品准入主表对象 ie_vendorspending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_vendorspending")
public class IeVendorspending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "vendorno", type = IdType.INPUT)
    private String vendorno;

    /**
     *
     */
    @TableField("conamee")
    private String conamee;

    /**
     *
     */
    @TableField("conamec")
    private String conamec;

    /**
     *
     */
    @TableField("abbreviation")
    private String abbreviation;

    /**
     *
     */
    @TableField("countrye")
    private String countrye;

    /**
     *
     */
    @TableField("statee")
    private String statee;

    /**
     *
     */
    @TableField("citye")
    private String citye;

    /**
     *
     */
    @TableField("coaddre")
    private String coaddre;

    /**
     *
     */
    @TableField("zipcode")
    private String zipcode;

    /**
     *
     */
    @TableField("phone")
    private String phone;

    /**
     *
     */
    @TableField("fax")
    private String fax;

    /**
     *
     */
    @TableField("email")
    private String email;

    /**
     *
     */
    @TableField("grade")
    private String grade;

    /**
     *
     */
    @TableField("monthsofcontact")
    private Long monthsofcontact;

    /**
     *
     */
    @TableField("status")
    private String status;

    /**
     *
     */
    @TableField("minorderquan")
    private String minorderquan;

    /**
     *
     */
    @TableField("firactdate")
    private Date firactdate;

    /**
     *
     */
    @TableField("lastactdate")
    private Date lastactdate;

    /**
     *
     */
    @TableField("accountmg")
    private Long accountmg;

    /**
     *
     */
    @TableField("qastatus")
    private String qastatus;

    /**
     *
     */
    @TableField("lastauditdate")
    private Date lastauditdate;

    /**
     *
     */
    @TableField("cotype")
    private String cotype;

    /**
     *
     */
    @TableField("salevolume")
    private Long salevolume;

    /**
     *
     */
    @TableField("description")
    private String description;

    /**
     *
     */
    @TableField("facility")
    private String facility;

    /**
     *
     */
    @TableField("authority")
    private String authority;

    /**
     *
     */
    @TableField("competionsituation")
    private String competionsituation;

    /**
     *
     */
    @TableField("specialremarks")
    private String specialremarks;

    /**
     *
     */
    @TableField("vendorid")
    private String vendorid;

    /**
     *
     */
    @TableField("accno")
    private String accno;

    /**
     *
     */
    @TableField("taxno")
    private String taxno;

    /**
     *
     */
    @TableField("accountno")
    private String accountno;

    /**
     *
     */
    @TableField("bankname")
    private String bankname;

    /**
     *
     */
    @TableField("creditquota")
    private Long creditquota;

    /**
     *
     */
    @TableField("legalman")
    private String legalman;

    /**
     *
     */
    @TableField("vendorc1")
    private String vendorc1;

    /**
     *
     */
    @TableField("vendorc2")
    private String vendorc2;

    /**
     *
     */
    @TableField("vendorc3")
    private String vendorc3;

    /**
     *
     */
    @TableField("fenlmc")
    private String fenlmc;

    /**
     *
     */
    @TableField("spplyno")
    private String spplyno;

    /**
     *
     */
    @TableField("vndcst")
    private String vndcst;

    /**
     *
     */
    @TableField("sharesign")
    private String sharesign;

    /**
     *
     */
    @TableField("IPName")
    private String IPName;

    /**
     *
     */
    @TableField("contrlb")
    private String contrlb;

    /**
     *
     */
    @TableField("contact")
    private String contact;

    /**
     *
     */
    @TableField("title")
    private String title;

    /**
     *
     */
    @TableField("shipdesc")
    private String shipdesc;

    /**
     *
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     *
     */
    @TableField("GroupID")
    private Long GroupID;

    /**
     *
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     *
     */
    @TableField("ContactDate")
    private Date ContactDate;

    /**
     *
     */
    @TableField("appraisement")
    private String appraisement;

    /**
     *
     */
    @TableField("empid")
    private Long empid;

    /**
     *
     */
    @TableField("Mngid")
    private Long Mngid;

    /**
     *
     */
    @TableField("MngDate")
    private Date MngDate;

    /**
     *
     */
    @TableField("MngFlag")
    private String MngFlag;

    /**
     *
     */
    @TableField("SalesLicence")
    private String SalesLicence;

    /**
     *
     */
    @TableField("RegisteredCap")
    private Long RegisteredCap;

    /**
     *
     */
    @TableField("WorkingArea")
    private String WorkingArea;

    /**
     *
     */
    @TableField("banknum")
    private String banknum;

    /**
     *
     */
    @TableField("ownbank")
    private String ownbank;

    /**
     *
     */
    @TableField("qualitygrade")
    private String qualitygrade;

    /**
     * 纳税人资质 1 增值税一般纳税人 2 小规模纳税人
     */
    @TableField("qsrzz")
    private Long qsrzz;

    /**
     * 外部用户在mysql中fa_admin的主键id
     */
    @TableField("admin_id")
    private Long adminId;

    /**
     * 外部用户名称
     */
    @TableField("admin_name")
    private String adminName;

    /**
     * 外部用户昵称
     */
    @TableField("admin_nickname")
    private String adminNickname;

    /**
     * 流水号
     */
    @TableField("liushuihao")
    private String liushuihao;

    /**
     * 受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理
     */
    @TableField("shouliStatus")
    private String shouliStatus;

    /**
     * 受理日期
     */
    @TableField("shouliDate")
    private Date shouliDate;

    /**
     * 提交状态 N 未提交 Y 已提交
     */
    @TableField("tijiaoStatus")
    private String tijiaoStatus;

    /**
     * 提交日期
     */
    @TableField("tijiaoDate")
    private Date tijiaoDate;

    /**
     * 退回不予受理原因
     */
    @TableField("denymsg1")
    private String denymsg1;




}
