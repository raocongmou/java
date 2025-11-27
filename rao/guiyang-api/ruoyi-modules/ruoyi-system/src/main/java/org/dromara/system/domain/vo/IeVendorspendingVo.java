package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorspending;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 商品准入主表视图对象 ie_vendorspending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorspending.class)
public class IeVendorspendingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vendorno")
    private String vendorno;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("conamee")
    private String conamee;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("conamec")
    private String conamec;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("abbreviation")
    private String abbreviation;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("countrye")
    private String countrye;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("statee")
    private String statee;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("citye")
    private String citye;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("coaddre")
    private String coaddre;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("zipcode")
    private String zipcode;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("phone")
    private String phone;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("fax")
    private String fax;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("email")
    private String email;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("grade")
    private String grade;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("monthsofcontact")
    private Long monthsofcontact;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("status")
    private String status;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("minorderquan")
    private String minorderquan;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("firactdate")
    private Date firactdate;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("lastactdate")
    private Date lastactdate;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("accountmg")
    private Long accountmg;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("qastatus")
    private String qastatus;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("lastauditdate")
    private Date lastauditdate;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("cotype")
    private String cotype;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("salevolume")
    private Long salevolume;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("description")
    private String description;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("facility")
    private String facility;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("authority")
    private String authority;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("competionsituation")
    private String competionsituation;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("specialremarks")
    private String specialremarks;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vendorid")
    private String vendorid;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("accno")
    private String accno;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("taxno")
    private String taxno;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("accountno")
    private String accountno;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("bankname")
    private String bankname;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("creditquota")
    private Long creditquota;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("legalman")
    private String legalman;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vendorc1")
    private String vendorc1;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vendorc2")
    private String vendorc2;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vendorc3")
    private String vendorc3;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("fenlmc")
    private String fenlmc;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("spplyno")
    private String spplyno;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vndcst")
    private String vndcst;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("sharesign")
    private String sharesign;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("IPName")
    private String IPName;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("contrlb")
    private String contrlb;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("contact")
    private String contact;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("title")
    private String title;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("shipdesc")
    private String shipdesc;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("GroupID")
    private Long GroupID;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("ContactDate")
    private Date ContactDate;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("appraisement")
    private String appraisement;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("empid")
    private Long empid;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("Mngid")
    private Long Mngid;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("MngDate")
    private Date MngDate;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("MngFlag")
    private String MngFlag;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("SalesLicence")
    private String SalesLicence;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("RegisteredCap")
    private Long RegisteredCap;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("WorkingArea")
    private String WorkingArea;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("banknum")
    private String banknum;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("ownbank")
    private String ownbank;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("qualitygrade")
    private String qualitygrade;

    /**
     * 纳税人资质 1 增值税一般纳税人 2 小规模纳税人
     */
    @ExcelProperty(value = "纳税人资质 1 增值税一般纳税人 2 小规模纳税人")
    @JsonProperty("qsrzz")
    private Long qsrzz;

    /**
     * 外部用户在mysql中fa_admin的主键id
     */
    @ExcelProperty(value = "外部用户在mysql中fa_admin的主键id")
    @JsonProperty("admin_id")
    private Long adminId;

    /**
     * 外部用户名称
     */
    @ExcelProperty(value = "外部用户名称")
    @JsonProperty("admin_name")
    private String adminName;

    /**
     * 外部用户昵称
     */
    @ExcelProperty(value = "外部用户昵称")
    @JsonProperty("admin_nickname")
    private String adminNickname;

    /**
     * 流水号
     */
    @ExcelProperty(value = "流水号")
    @JsonProperty("liushuihao")
    private String liushuihao;

    /**
     * 受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理
     */
    @ExcelProperty(value = "受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理")
    @JsonProperty("shouliStatus")
    private String shouliStatus;

    /**
     * 受理日期
     */
    @ExcelProperty(value = "受理日期")
    @JsonProperty("shouliDate")
    private Date shouliDate;

    /**
     * 提交状态 N 未提交 Y 已提交
     */
    @ExcelProperty(value = "提交状态 N 未提交 Y 已提交")
    @JsonProperty("tijiaoStatus")
    private String tijiaoStatus;

    /**
     * 提交日期
     */
    @ExcelProperty(value = "提交日期")
    @JsonProperty("tijiaoDate")
    private Date tijiaoDate;

    /**
     * 退回不予受理原因
     */
    @ExcelProperty(value = "退回不予受理原因")
    @JsonProperty("denymsg1")
    private String denymsg1;

    @JsonProperty("gradeName")
    private String gradeName;
    @JsonProperty("statusName")
    private String statusName;
    @JsonProperty("competionsituationName")
    private String competionsituationName;
    @JsonProperty("cotypeName")
    private String cotypeName;
    @JsonProperty("employeeNo")
    private String employeeNo;

    @JsonProperty("employeeName")
    private String employeeName;
    @JsonProperty("deptname")
    private String deptname;
    @JsonProperty("empNo")
    private String empNo;
    @JsonProperty("empName")
    private String empName;


    List<IeVendcontpersonpendingVo> ieVendcontpersonVos;


    List<IeVendemployeependingVo> ieVendemployeeVos;


    List<IeBankspendingVo> accountNoList;



}
