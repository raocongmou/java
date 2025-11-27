package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeCmpytinfot;

import java.io.Serial;
import java.util.Date;

/**
 *
 * @TableName HR_EmployeeX
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = IeCmpytinfot.class, reverseConvertGenerate = false)
public class HrEmployeexBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     *
     */
    private Integer employeeid;

    /**
     *
     */
    private String employeeno;

    /**
     *
     */
    private String employeename;

    /**
     *
     */
    private String firstname;

    /**
     *
     */
    private String lastname;

    /**
     *
     */
    private String aliasname;

    /**
     *
     */
    private String englishname;

    /**
     *
     */
    private Date birthday;

    /**
     *
     */
    private String sexid;

    /**
     *
     */
    private Integer jgstateid;

    /**
     *
     */
    private Integer jgcityid;

    /**
     *
     */
    private String jgdistrict;

    /**
     *
     */
    private String jgstreete;

    /**
     *
     */
    private String jgplace;

    /**
     *
     */
    private Integer personid;

    /**
     *
     */
    private Integer maritalstatus;

    /**
     *
     */
    private Integer homeaddrid;

    /**
     *
     */
    private Integer birthinfamilyid;

    /**
     *
     */
    private Integer selfidenid;

    /**
     *
     */
    private Integer employeetypeid;

    /**
     *
     */
    private Integer employeestatusid;

    /**
     *
     */
    private String classification;

    /**
     *
     */
    private String shift;

    /**
     *
     */
    private Date startingdate;

    /**
     *
     */
    private Date hireddate;

    /**
     *
     */
    private Integer deptorgroupid;

    /**
     *
     */
    private Integer superiorid;

    /**
     *
     */
    private Integer workaddrid;

    /**
     *
     */
    private Integer jobdutyid;

    /**
     *
     */
    private Integer jobtitleid;

    /**
     *
     */
    private Integer jobpostid;

    /**
     *
     */
    private Integer religionid;

    /**
     *
     */
    private Integer nationalityid;

    /**
     *
     */
    private Integer healthid;

    /**
     *
     */
    private Integer vocationdayallowed;

    /**
     *
     */
    private Integer sickdayallowed;

    /**
     *
     */
    private Integer fraternitydayallowed;

    /**
     *
     */
    private String interests;

    /**
     *
     */
    private String hobby;

    /**
     *
     */
    private String strength;

    /**
     *
     */
    private String weakness;

    /**
     *
     */
    private Integer vocationdayacc;

    /**
     *
     */
    private Integer sickdayacc;

    /**
     *
     */
    private Integer fraternitydayacc;

    /**
     *
     */
    private Integer personaldayacc;

    /**
     *
     */
    private Integer latedayacc;

    /**
     *
     */
    private Integer absencedayacc;

    /**
     *
     */
    private Integer deptid;

    /**
     *
     */
    private Integer groupid;

    /**
     *
     */
    private Integer flag;

    /**
     *
     */
    private String kaohjc;

    /**
     *
     */
    private String caiwkhf;

    /**
     *
     */
    private Date infodate;

    /**
     *
     */
    private String state;

    /**
     *
     */
    private String city;

    /**
     *
     */
    private String taxno;

    /**
     *
     */
    private String conamee;

}
