package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 *
 * @TableName HR_EmployeeX
 */
@TableName(value ="HR_EmployeeX")
@DS("sqlserverdb")
@Data
public class HrEmployeex implements Serializable {
    /**
     *
     */
    @TableId(value = "EmployeeID")
    private Integer employeeid;

    /**
     *
     */
    @TableField(value = "EmployeeNo")
    private String employeeno;

    /**
     *
     */
    @TableField(value = "EmployeeName")
    private String employeename;

    /**
     *
     */
    @TableField(value = "FirstName")
    private String firstname;

    /**
     *
     */
    @TableField(value = "LastName")
    private String lastname;

    /**
     *
     */
    @TableField(value = "AliasName")
    private String aliasname;

    /**
     *
     */
    @TableField(value = "EnglishName")
    private String englishname;

    /**
     *
     */
    @TableField(value = "BirthDay")
    private Date birthday;

    /**
     *
     */
    @TableField(value = "SexID")
    private String sexid;

    /**
     *
     */
    @TableField(value = "JGStateID")
    private Integer jgstateid;

    /**
     *
     */
    @TableField(value = "JGCityID")
    private Integer jgcityid;

    /**
     *
     */
    @TableField(value = "JGDistrict")
    private String jgdistrict;

    /**
     *
     */
    @TableField(value = "JGStreete")
    private String jgstreete;

    /**
     *
     */
    @TableField(value = "JGPlace")
    private String jgplace;

    /**
     *
     */
    @TableField(value = "PersonID")
    private Integer personid;

    /**
     *
     */
    @TableField(value = "MaritalStatus")
    private Integer maritalstatus;

    /**
     *
     */
    @TableField(value = "HomeAddrID")
    private Integer homeaddrid;

    /**
     *
     */
    @TableField(value = "BirthInFamilyID")
    private Integer birthinfamilyid;

    /**
     *
     */
    @TableField(value = "SelfIdenID")
    private Integer selfidenid;

    /**
     *
     */
    @TableField(value = "EmployeeTypeID")
    private Integer employeetypeid;

    /**
     *
     */
    @TableField(value = "EmployeeStatusID")
    private Integer employeestatusid;

    /**
     *
     */
    @TableField(value = "Classification")
    private String classification;

    /**
     *
     */
    @TableField(value = "Shift")
    private String shift;

    /**
     *
     */
    @TableField(value = "StartingDate")
    private Date startingdate;

    /**
     *
     */
    @TableField(value = "HiredDate")
    private Date hireddate;

    /**
     *
     */
    @TableField(value = "DeptOrGroupID")
    private Integer deptorgroupid;

    /**
     *
     */
    @TableField(value = "SuperiorID")
    private Integer superiorid;

    /**
     *
     */
    @TableField(value = "WorkAddrID")
    private Integer workaddrid;

    /**
     *
     */
    @TableField(value = "JobDutyID")
    private Integer jobdutyid;

    /**
     *
     */
    @TableField(value = "JobTitleID")
    private Integer jobtitleid;

    /**
     *
     */
    @TableField(value = "JobPostID")
    private Integer jobpostid;

    /**
     *
     */
    @TableField(value = "ReligionID")
    private Integer religionid;

    /**
     *
     */
    @TableField(value = "NationalityID")
    private Integer nationalityid;

    /**
     *
     */
    @TableField(value = "HealthID")
    private Integer healthid;

    /**
     *
     */
    @TableField(value = "VocationDayAllowed")
    private Integer vocationdayallowed;

    /**
     *
     */
    @TableField(value = "SickDayAllowed")
    private Integer sickdayallowed;

    /**
     *
     */
    @TableField(value = "FraternityDayAllowed")
    private Integer fraternitydayallowed;

    /**
     *
     */
    @TableField(value = "Interests")
    private String interests;

    /**
     *
     */
    @TableField(value = "Hobby")
    private String hobby;

    /**
     *
     */
    @TableField(value = "Strength")
    private String strength;

    /**
     *
     */
    @TableField(value = "Weakness")
    private String weakness;

    /**
     *
     */
    @TableField(value = "VocationDayAcc")
    private Integer vocationdayacc;

    /**
     *
     */
    @TableField(value = "SickDayAcc")
    private Integer sickdayacc;

    /**
     *
     */
    @TableField(value = "FraternityDayAcc")
    private Integer fraternitydayacc;

    /**
     *
     */
    @TableField(value = "PersonalDayAcc")
    private Integer personaldayacc;

    /**
     *
     */
    @TableField(value = "LateDayAcc")
    private Integer latedayacc;

    /**
     *
     */
    @TableField(value = "AbsenceDayAcc")
    private Integer absencedayacc;

    /**
     *
     */
    @TableField(value = "deptid")
    private Integer deptid;

    /**
     *
     */
    @TableField(value = "GROUPID")
    private Integer groupid;

    /**
     *
     */
    @TableField(value = "flag")
    private Integer flag;

    /**
     *
     */
    @TableField(value = "Kaohjc")
    private String kaohjc;

    /**
     *
     */
    @TableField(value = "Caiwkhf")
    private String caiwkhf;

    /**
     *
     */
    @TableField(value = "infodate")
    private Date infodate;

    /**
     *
     */
    @TableField(value = "state")
    private String state;

    /**
     *
     */
    @TableField(value = "city")
    private String city;

    /**
     *
     */
    @TableField(value = "taxno")
    private String taxno;

    /**
     *
     */
    @TableField(value = "conamee")
    private String conamee;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
