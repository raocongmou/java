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
@DS("kingbase")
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
     *
     */
    @TableField("LastName")
    private String LastName;

    /**
     *
     */
    @TableField("AliasName")
    private String AliasName;

    /**
     *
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
     *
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
     *
     */
    @TableField("JGStreete")
    private String JGStreete;

    /**
     * 法人身份证号码
     */
    @TableField("JGPlace")
    private String JGPlace;

    /**
     *
     */
    @TableField("PersonID")
    private Long PersonID;

    /**
     *
     */
    @TableField("MaritalStatus")
    private Long MaritalStatus;

    /**
     * 岗位
     */
    @TableField("HomeAddrID")
    private Long HomeAddrID;

    /**
     *
     */
    @TableField("BirthInFamilyID")
    private Long BirthInFamilyID;

    /**
     *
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
     *
     */
    @TableField("HiredDate")
    private Date HiredDate;

    /**
     *
     */
    @TableField("DeptOrGroupID")
    private Long DeptOrGroupID;

    /**
     *
     */
    @TableField("SuperiorID")
    private Long SuperiorID;

    /**
     *
     */
    @TableField("WorkAddrID")
    private Long WorkAddrID;

    /**
     * 指定结算员
     */
    @TableField("JobDutyID")
    private Long JobDutyID;

    /**
     *
     */
    @TableField("JobTitleID")
    private Long JobTitleID;

    /**
     * 学历
     */
    @TableField("JobPostID")
    private Long JobPostID;

    /**
     *
     */
    @TableField("ReligionID")
    private Long ReligionID;

    /**
     *
     */
    @TableField("NationalityID")
    private Long NationalityID;

    /**
     * 委托方类型
     */
    @TableField("HealthID")
    private Long HealthID;

    /**
     *
     */
    @TableField("VocationDayAllowed")
    private Long VocationDayAllowed;

    /**
     *
     */
    @TableField("SickDayAllowed")
    private Long SickDayAllowed;

    /**
     *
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
     *
     */
    @TableField("photo")
    private String photo;

    /**
     *
     */
    @TableField("VocationDayAcc")
    private Long VocationDayAcc;

    /**
     *
     */
    @TableField("SickDayAcc")
    private Long SickDayAcc;

    /**
     *
     */
    @TableField("FraternityDayAcc")
    private Long FraternityDayAcc;

    /**
     *
     */
    @TableField("PersonalDayAcc")
    private Long PersonalDayAcc;

    /**
     *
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
     *
     */
    @TableField("GROUPID")
    private Long GROUPID;

    /**
     *
     */
    @TableField("flag")
    private Long flag;

    /**
     *
     */
    @TableField("Kaohjc")
    private String Kaohjc;

    /**
     *
     */
    @TableField("Caiwkhf")
    private String Caiwkhf;

    /**
     *
     */
    @TableField("infodate")
    private Date infodate;

    /**
     *
     */
    @TableField("poinvertype")
    private Long poinvertype;

    /**
     *
     */
    @TableField("state")
    private String state;

    /**
     *
     */
    @TableField("city")
    private String city;

    /**
     *
     */
    @TableField("taxno")
    private String taxno;
    @TableField("yewuyuanid")
    private Integer yewuyuanid;

    /**
     *
     */
    @TableField("conamee")
    private String conamee;


    @TableField(exist = false)
    private String teamId;

    @TableField(exist = false)
    private String teamName;
    @TableField("tenant_id")
    private String tenantId;

}
