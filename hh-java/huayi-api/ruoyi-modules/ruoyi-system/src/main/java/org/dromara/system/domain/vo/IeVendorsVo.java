package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendors;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 国内公司视图对象 ie_vendors
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendors.class)
public class IeVendorsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 供应商编号/国内公司号
     */
    @ExcelProperty(value = "供应商编号/国内公司号")
    @JsonProperty("vendorno")
    private String vendorno;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 中文名
     */
    @ExcelProperty(value = "中文名")
    @JsonProperty("conamec")
    private String conamec;

    /**
     * 简称
     */
    @ExcelProperty(value = "简称")
    @JsonProperty("abbreviation")
    private String abbreviation;

    /**
     * 国家/地区
     */
    @ExcelProperty(value = "国家/地区")
    @JsonProperty("countrye")
    private String countrye;

    /**
     * 州/省
     */
    @ExcelProperty(value = "州/省")
    @JsonProperty("statee")
    private String statee;

    /**
     * 城市
     */
    @ExcelProperty(value = "城市")
    @JsonProperty("citye")
    private String citye;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("coaddre")
    private String coaddre;

    /**
     * 邮编
     */
    @ExcelProperty(value = "邮编")
    @JsonProperty("zipcode")
    private String zipcode;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String fax;

    /**
     * 电子邮箱
     */
    @ExcelProperty(value = "电子邮箱")
    @JsonProperty("email")
    private String email;

    /**
     * 信誉度
     */
    @ExcelProperty(value = "信誉度")
    @JsonProperty("grade")
    private String grade;

    private String gradeName;

    /**
     * 公司状态
     */
    @ExcelProperty(value = "公司状态")
    @JsonProperty("status")
    private String status;

    private String statusName;

    /**
     * 公司类型
     */
    @ExcelProperty(value = "公司类型")
    @JsonProperty("cotype")
    private String cotype;


    private String cotypeName;

    /**
     * 年销售额
     */
    @ExcelProperty(value = "年销售额")
    @JsonProperty("salevolume")
    private Long salevolume;

    /**
     * 概况描述
     */
    @ExcelProperty(value = "概况描述")
    @JsonProperty("facility")
    private String facility;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("authority")
    private String authority;

    /**
     * 竞争能力
     */
    @ExcelProperty(value = "竞争能力")
    @JsonProperty("competionsituation")
    private String competionsituation;

    private String competionsituationName;

    /**
     * 所属公司
     */
    @ExcelProperty(value = "所属公司")
    @JsonProperty("specialremarks")
    private String specialremarks;

    /**
     * 税号
     */
    @ExcelProperty(value = "税号")
    @JsonProperty("taxno")
    private String taxno;

    /**
     * 银行账户
     */
    @ExcelProperty(value = "银行账户")
    @JsonProperty("accountno")
    private String accountno;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
    @JsonProperty("bankname")
    private String bankname;

    /**
     * 法人代表
     */
    @ExcelProperty(value = "法人代表")
    @JsonProperty("legalman")
    private String legalman;

    /**
     * 国内客户给公司的号
     */
    @ExcelProperty(value = "国内客户给公司的号")
    @JsonProperty("spplyno")
    private String spplyno;

    /**
     * 公司性质 V 供货商 C 客户 B 供货商客户 A 报关公司
     */
    @ExcelProperty(value = "公司性质 V 供货商 C 客户 B 供货商客户 A 报关公司")
    @JsonProperty("vndcst")
    private String vndcst;

    /**
     * 共享标识 N 不共享 D 部门共享 Y 公司共享
     */
    @ExcelProperty(value = "共享标识 N 不共享 D 部门共享 Y 公司共享")
    @JsonProperty("sharesign")
    private String sharesign;

    /**
     * 网址
     */
    @ExcelProperty(value = "网址")
    @JsonProperty("ipName")
    private String ipName;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @JsonProperty("contact")
    private String contact;

    /**
     * 职务
     */
    @ExcelProperty(value = "职务")
    @JsonProperty("title")
    private String title;

    /**
     * 检验要求
     */
    @ExcelProperty(value = "检验要求")
    @JsonProperty("shipdesc")
    private String shipdesc;


    private String eid;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @JsonProperty("employeeId")
    private Long EmployeeId;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptId")
    private Long DeptId;


    private String deptName;

    /**
     * 建立日期
     */
    @ExcelProperty(value = "建立日期")
    @JsonProperty("contactDate")
    private Date ContactDate;

    /**
     * 评价
     */
    @ExcelProperty(value = "评价")
    @JsonProperty("appraisement")
    private String appraisement;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 管理员
     */
    @ExcelProperty(value = "管理员")
    @JsonProperty("mngid")
    private Long mngid;

    /**
     * 注册时间
     */
    @ExcelProperty(value = "注册时间")
    @JsonProperty("mngDate")
    private Date mngDate;

    /**
     * 录入人修改 Y 是 N 否
     */
    @ExcelProperty(value = "录入人修改 Y 是 N 否")
    @JsonProperty("mngFlag")
    private String mngFlag;

    /**
     * 营业执照号
     */
    @ExcelProperty(value = "营业执照号")
    @JsonProperty("salesLicence")
    private String salesLicence;

    /**
     * 注册资本
     */
    @ExcelProperty(value = "注册资本")
    @JsonProperty("registeredCap")
    private Double registeredCap;

    /**
     * 主营业务/经营范围
     */
    @ExcelProperty(value = "主营业务/经营范围")
    @JsonProperty("workingArea")
    private String workingArea;

    /**
     * 联行号
     */
    @ExcelProperty(value = "联行号")
    @JsonProperty("banknum")
    private String banknum;

    /**
     * 所属银行
     */
    @ExcelProperty(value = "所属银行")
    @JsonProperty("ownbank")
    private String ownbank;

    /**
     * 启信宝 1 是 0 否
     */
    @ExcelProperty(value = "启信宝 1 是 0 否")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 启信宝类型 2 固定 1 变动 0 无
     */
    @ExcelProperty(value = "启信宝类型 2 固定 1 变动 0 无")
    @JsonProperty("flag2")
    private Long flag2;

    @ExcelProperty(value = "更名时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd Hh:mm:ss")
    private Date changeNameDate;


    private String contrlb;


    List<IeVendcontpersonVo>  ieVendcontpersonVos;


    List<IeVendemployeeVo> ieVendemployeeVos;


    List<IeBanksVo> accountNoList;

    @JsonProperty("employeeNo")
    private String employeeNo;

    @JsonProperty("employeeName")
    private String employeeName;

    private String empidName;

    /**
     * 更名前名称
     */
    private String changeName;


}
