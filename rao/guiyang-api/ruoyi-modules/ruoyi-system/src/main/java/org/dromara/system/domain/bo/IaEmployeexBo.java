package org.dromara.system.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;

/**
 * 人员信息业务对象 IA_EmployeeX
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IaEmployeex.class, reverseConvertGenerate = false)
public class IaEmployeexBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;


    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     * 编号
     */
    @NotBlank(message = "编号不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty(value = "编号")
    @JsonProperty("EmployeeNo")
    private String EmployeeNo;

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty(value = "用户名")
    @JsonProperty("EmployeeName")
    private String EmployeeName;

    /**
     * 委托方级别
     */
    @ExcelProperty(value = "委托方级别")
    @JsonProperty("FirstName")
    private String FirstName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("LastName")
    private String LastName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("AliasName")
    private String AliasName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("EnglishName")
    private String EnglishName;

    /**
     * 出生日期
     */
    @ExcelProperty(value = "出生日期")
    @JsonProperty("BirthDay")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date BirthDay;

    /**
     * 性别  M 男 F 女
     */
    @NotBlank(message = "性别  M 男 F 女不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty(value = "性别  M 男 F 女")
    @JsonProperty("SexID")
    private String SexID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("JGStateID")
    private Long JGStateID;

    /**
     * 冻结
     */
    @ExcelProperty(value = "冻结")
    @JsonProperty("JGCityID")
    private Long JGCityID;

    /**
     * 住宅电话
     */
    @ExcelProperty(value = "住宅电话")
    @JsonProperty("JGDistrict")
    private String JGDistrict;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("JGStreete")
    private String JGStreete;

    /**
     * 法人身份证号码
     */
    @ExcelProperty(value = "法人身份证号码")
    @JsonProperty("JGPlace")
    private String JGPlace;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PersonID")
    private Long PersonID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("MaritalStatus")
    private Long MaritalStatus;

    /**
     * 岗位
     */
    @ExcelProperty(value = "岗位")
    @JsonProperty("HomeAddrID")
    private Long HomeAddrID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("BirthInFamilyID")
    private Long BirthInFamilyID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("SelfIdenID")
    private Long SelfIdenID;

    /**
     * 类型
     */
    @NotNull(message = "类型不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty(value = "类型")
    @JsonProperty("EmployeeTypeID")
    private Long EmployeeTypeID;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    @JsonProperty("EmployeeStatusID")
    private Long EmployeeStatusID;

    /**
     * Email
     */
    @ExcelProperty(value = "Email")
    @JsonProperty("Classification")
    private String Classification;

    /**
     * 移动电话
     */
    @ExcelProperty(value = "移动电话")
    @JsonProperty("Shift")
    private String Shift;

    /**
     * 入职日期
     */
    @ExcelProperty(value = "入职日期")
    @JsonProperty("StartingDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date StartingDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("HiredDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date HiredDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("DeptOrGroupID")
    private Long DeptOrGroupID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("SuperiorID")
    private Long SuperiorID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WorkAddrID")
    private Long WorkAddrID;

    /**
     * 指定结算员
     */
    @ExcelProperty(value = "指定结算员")
    @JsonProperty("JobDutyID")
    private Long JobDutyID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("JobTitleID")
    private Long JobTitleID;

    /**
     * 学历
     */
    @ExcelProperty(value = "学历")
    @JsonProperty("JobPostID")
    private Long JobPostID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ReligionID")
    private Long ReligionID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("NationalityID")
    private Long NationalityID;

    /**
     * 委托方类型
     */
    @ExcelProperty(value = "委托方类型")
    @JsonProperty("HealthID")
    private Long HealthID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("VocationDayAllowed")
    private Long VocationDayAllowed;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("SickDayAllowed")
    private Long SickDayAllowed;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("FraternityDayAllowed")
    private Long FraternityDayAllowed;

    /**
     * QQ号码1
     */
    @ExcelProperty(value = "QQ号码1")
    @JsonProperty("Interests")
    private String Interests;

    /**
     * 联系地址
     */
    @ExcelProperty(value = "联系地址")
    @JsonProperty("Hobby")
    private String Hobby;

    /**
     * 指定单证员
     */
    @ExcelProperty(value = "指定单证员")
    @JsonProperty("Strength")
    private String Strength;

    /**
     * 单位名称
     */
    @ExcelProperty(value = "单位名称")
    @JsonProperty("Weakness")
    private String Weakness;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("photo")
    private String photo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("VocationDayAcc")
    private Long VocationDayAcc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("SickDayAcc")
    private Long SickDayAcc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("FraternityDayAcc")
    private Long FraternityDayAcc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PersonalDayAcc")
    private Long PersonalDayAcc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("LateDayAcc")
    private Long LateDayAcc;

    /**
     * 资料齐全
     */
    @ExcelProperty(value = "资料齐全")
    @JsonProperty("AbsenceDayAcc")
    private Long AbsenceDayAcc;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("GROUPID")
    private Long GROUPID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("flag")
    private Long flag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Kaohjc")
    private String Kaohjc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Caiwkhf")
    private String Caiwkhf;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("infodate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date infodate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("poinvertype")
    private Long poinvertype;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("state")
    private String state;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("city")
    private String city;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("taxno")
    private String taxno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("conamee")
    private String conamee;



    private String deptname;


    private Integer yewuyuanid;
    @JsonProperty("tenant_id")
    private String tenantId;

}
