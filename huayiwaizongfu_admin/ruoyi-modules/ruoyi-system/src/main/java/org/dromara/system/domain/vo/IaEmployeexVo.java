package org.dromara.system.domain.vo;

import java.util.Date;

import org.dromara.system.domain.IaEmployeex;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 人员信息视图对象 IA_EmployeeX
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IaEmployeex.class)
public class IaEmployeexVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户主键id
     */
    @ExcelProperty(value = "用户主键id")
    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     * 编号
     */
    @ExcelProperty(value = "编号")
    @JsonProperty("EmployeeNo")
    private String EmployeeNo;


    /**
     * 用户名
     */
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
     * $column.columnComment
     */

    @JsonProperty("LastName")
    private String LastName;

    /**
     * 传真
     */

    @JsonProperty("AliasName")
    private String AliasName;

    /**
     * $column.columnComment
     */

    @JsonProperty("EnglishName")
    private String EnglishName;

    /**
     * 出生日期
     */
    @ExcelProperty(value = "出生日期")
    @JsonProperty("BirthDay")
    private Date BirthDay;

    /**
     * 性别  M 男 F 女
     */
    @ExcelProperty(value = "性别  M 男 F 女")
    @JsonProperty("SexID")
    private String SexID;

    /**
     * 认领发票类型
     */

    @JsonProperty("JGStateID")
    private String JGStateID;

    /**
     * 冻结
     */
    @ExcelProperty(value = "冻结")
    @JsonProperty("JGCityID")
    private String JGCityID;

    /**
     * 住宅电话
     */
    @ExcelProperty(value = "住宅电话")
    @JsonProperty("JGDistrict")
    private String JGDistrict;

    /**
     * $column.columnComment
     */

    @JsonProperty("JGStreete")
    private String JGStreete;

    /**
     * 法人身份证号码
     */
    @ExcelProperty(value = "法人身份证号码")
    @JsonProperty("JGPlace")
    private String JGPlace;

    /**
     * $column.columnComment
     */

    @JsonProperty("PersonID")
    private String PersonID;

    /**
     * 婚姻状态
     */

    @JsonProperty("MaritalStatus")
    private String MaritalStatus;

    /**
     * 岗位
     */
    @ExcelProperty(value = "岗位")
    @JsonProperty("HomeAddrID")
    private String HomeAddrID;

    /**
     * $column.columnComment
     */

    @JsonProperty("BirthInFamilyID")
    private Long BirthInFamilyID;

    /**
     * $column.columnComment
     */

    @JsonProperty("SelfIdenID")
    private Long SelfIdenID;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型")
    @JsonProperty("EmployeeTypeID")
    private String EmployeeTypeID;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    @JsonProperty("EmployeeStatusID")
    private String EmployeeStatusID;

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
    private Date StartingDate;

    /**
     * $column.columnComment
     */

    @JsonProperty("HiredDate")
    private Date HiredDate;

    /**
     * $column.columnComment
     */

    @JsonProperty("DeptOrGroupID")
    private Long DeptOrGroupID;

    /**
     * $column.columnComment
     */

    @JsonProperty("SuperiorID")
    private Long SuperiorID;

    /**
     * $column.columnComment
     */

    @JsonProperty("WorkAddrID")
    private Long WorkAddrID;

    /**
     * 指定结算员
     */
    @ExcelProperty(value = "指定结算员")
    @JsonProperty("JobDutyID")
    private Long JobDutyID;

    /**
     * $column.columnComment
     */

    @JsonProperty("JobTitleID")
    private String JobTitleID;

    /**
     * 学历
     */
    @ExcelProperty(value = "学历")
    @JsonProperty("JobPostID")
    private String JobPostID;

    /**
     * $column.columnComment
     */

    @JsonProperty("ReligionID")
    private Long ReligionID;

    /**
     * $column.columnComment
     */

    @JsonProperty("NationalityID")
    private String NationalityID;

    /**
     * 委托方类型
     */
    @ExcelProperty(value = "委托方类型")
    @JsonProperty("HealthID")
    private String HealthID;


    /**
     * $column.columnComment
     */

    @JsonProperty("VocationDayAllowed")
    private Long VocationDayAllowed;

    /**
     * $column.columnComment
     */

    @JsonProperty("SickDayAllowed")
    private Long SickDayAllowed;

    /**
     * $column.columnComment
     */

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
     * $column.columnComment
     */

    @JsonProperty("photo")
    private String photo;

    /**
     * $column.columnComment
     */

    @JsonProperty("VocationDayAcc")
    private Long VocationDayAcc;

    /**
     * $column.columnComment
     */

    @JsonProperty("SickDayAcc")
    private Long SickDayAcc;

    /**
     * $column.columnComment
     */

    @JsonProperty("FraternityDayAcc")
    private Long FraternityDayAcc;

    /**
     * $column.columnComment
     */

    @JsonProperty("PersonalDayAcc")
    private String PersonalDayAcc;

    /**
     * $column.columnComment
     */

    @JsonProperty("LateDayAcc")
    private String LateDayAcc;

    /**
     * 资料齐全
     */
    @ExcelProperty(value = "资料齐全")
    @JsonProperty("AbsenceDayAcc")
    private String AbsenceDayAcc;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * $column.columnComment
     */

    @JsonProperty("GROUPID")
    private Long GROUPID;

    /**
     * $column.columnComment
     */

    @JsonProperty("flag")
    private Long flag;

    /**
     * $column.columnComment
     */

    @JsonProperty("Kaohjc")
    private String Kaohjc;

    /**
     * $column.columnComment
     */

    @JsonProperty("Caiwkhf")
    private String Caiwkhf;

    /**
     * $column.columnComment
     */

    @JsonProperty("infodate")
    private Date infodate;

    /**
     * $column.columnComment
     */

    @JsonProperty("poinvertype")
    private Long poinvertype;

    /**
     * $column.columnComment
     */

    @JsonProperty("state")
    private String state;

    /**
     * $column.columnComment
     */

    @JsonProperty("city")
    private String city;

    /**
     * $column.columnComment
     */

    @JsonProperty("taxno")
    private String taxno;

    /**
     * $column.columnComment
     */

    @JsonProperty("conamee")
    private String conamee;

    /**
     * 部门名称
     */
    @JsonProperty("deptname")
    private String deptname;

    /**
     * 所属团队
     */
    @JsonProperty("deptteam")
    private String deptteam;


    /**
     * 关联单证员
     */
    @JsonProperty("invempname")
    private String invempname;


    /**
     * 关联结算员
     */
    @JsonProperty("settleempname")
    private String settleempname;



}
