package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 人员信息对象 IA_EmployeeX
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IA_EmployeeX")
public class IaEmployeex extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户主键id
     */
    @TableId(value = "EmployeeID", type = IdType.AUTO)
    private Long EmployeeID;

    /**
     * 编号
     */
    @TableField("EmployeeNo")
    private String EmployeeNo;

    /**
     * 用户名
     */
    @TableField("EmployeeName")
    private String EmployeeName;

    /**
     * 委托方级别
     */
    @TableField("FirstName")
    private String FirstName;

    /**
     * $column.columnComment
     */
    @TableField("LastName")
    private String LastName;

    /**
     * $column.columnComment
     */
    @TableField("AliasName")
    private String AliasName;

    /**
     * $column.columnComment
     */
    @TableField("EnglishName")
    private String EnglishName;

    /**
     * 出生日期
     */
    @TableField("BirthDay")
    private Date BirthDay;

    /**
     * 性别  M 男 F 女
     */
    @TableField("SexID")
    private String SexID;

    /**
     * $column.columnComment
     */
    @TableField("JGStateID")
    private Long JGStateID;

    /**
     * 冻结
     */
    @TableField("JGCityID")
    private Long JGCityID;

    /**
     * 住宅电话
     */
    @TableField("JGDistrict")
    private String JGDistrict;

    /**
     * $column.columnComment
     */
    @TableField("JGStreete")
    private String JGStreete;

    /**
     * 法人身份证号码
     */
    @TableField("JGPlace")
    private String JGPlace;

    /**
     * $column.columnComment
     */
    @TableField("PersonID")
    private Long PersonID;

    /**
     * $column.columnComment
     */
    @TableField("MaritalStatus")
    private Long MaritalStatus;

    /**
     * 岗位
     */
    @TableField("HomeAddrID")
    private Long HomeAddrID;

    /**
     * $column.columnComment
     */
    @TableField("BirthInFamilyID")
    private Long BirthInFamilyID;

    /**
     * $column.columnComment
     */
    @TableField("SelfIdenID")
    private Long SelfIdenID;

    /**
     * 类型
     */
    @TableField("EmployeeTypeID")
    private Long EmployeeTypeID;

    /**
     * 状态
     */
    @TableField("EmployeeStatusID")
    private Long EmployeeStatusID;

    /**
     * Email
     */
    @TableField("Classification")
    private String Classification;

    /**
     * 移动电话
     */
    @TableField("Shift")
    private String Shift;

    /**
     * 入职日期
     */
    @TableField("StartingDate")
    private Date StartingDate;

    /**
     * $column.columnComment
     */
    @TableField("HiredDate")
    private Date HiredDate;

    /**
     * $column.columnComment
     */
    @TableField("DeptOrGroupID")
    private Long DeptOrGroupID;

    /**
     * $column.columnComment
     */
    @TableField("SuperiorID")
    private Long SuperiorID;

    /**
     * $column.columnComment
     */
    @TableField("WorkAddrID")
    private Long WorkAddrID;

    /**
     * 指定结算员
     */
    @TableField("JobDutyID")
    private Long JobDutyID;

    /**
     * $column.columnComment
     */
    @TableField("JobTitleID")
    private Long JobTitleID;

    /**
     * 学历
     */
    @TableField("JobPostID")
    private Long JobPostID;

    /**
     * $column.columnComment
     */
    @TableField("ReligionID")
    private Long ReligionID;

    /**
     * $column.columnComment
     */
    @TableField("NationalityID")
    private Long NationalityID;

    /**
     * 委托方类型
     */
    @TableField("HealthID")
    private Long HealthID;

    /**
     * $column.columnComment
     */
    @TableField("VocationDayAllowed")
    private Long VocationDayAllowed;

    /**
     * $column.columnComment
     */
    @TableField("SickDayAllowed")
    private Long SickDayAllowed;

    /**
     * $column.columnComment
     */
    @TableField("FraternityDayAllowed")
    private Long FraternityDayAllowed;

    /**
     * QQ号码1
     */
    @TableField("Interests")
    private String Interests;

    /**
     * 联系地址
     */
    @TableField("Hobby")
    private String Hobby;

    /**
     * 指定单证员
     */
    @TableField("Strength")
    private String Strength;

    /**
     * 单位名称
     */
    @TableField("Weakness")
    private String Weakness;

    /**
     * $column.columnComment
     */
    @TableField("photo")
    private String photo;

    /**
     * $column.columnComment
     */
    @TableField("VocationDayAcc")
    private Long VocationDayAcc;

    /**
     * $column.columnComment
     */
    @TableField("SickDayAcc")
    private Long SickDayAcc;

    /**
     * $column.columnComment
     */
    @TableField("FraternityDayAcc")
    private Long FraternityDayAcc;

    /**
     * $column.columnComment
     */
    @TableField("PersonalDayAcc")
    private Long PersonalDayAcc;

    /**
     * $column.columnComment
     */
    @TableField("LateDayAcc")
    private Long LateDayAcc;

    /**
     * 资料齐全
     */
    @TableField("AbsenceDayAcc")
    private Long AbsenceDayAcc;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * $column.columnComment
     */
    @TableField("GROUPID")
    private Long GROUPID;

    /**
     * $column.columnComment
     */
    @TableField("flag")
    private Long flag;

    /**
     * $column.columnComment
     */
    @TableField("Kaohjc")
    private String Kaohjc;

    /**
     * $column.columnComment
     */
    @TableField("Caiwkhf")
    private String Caiwkhf;

    /**
     * $column.columnComment
     */
    @TableField("infodate")
    private Date infodate;

    /**
     * $column.columnComment
     */
    @TableField("poinvertype")
    private Long poinvertype;

    /**
     * $column.columnComment
     */
    @TableField("state")
    private String state;

    /**
     * $column.columnComment
     */
    @TableField("city")
    private String city;

    /**
     * $column.columnComment
     */
    @TableField("taxno")
    private String taxno;

    /**
     * $column.columnComment
     */
    @TableField("conamee")
    private String conamee;


    @TableField(exist = false)
    private String teamId;
    
    @TableField(exist = false)
    private String teamName;


}
