package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @TableName v_emp
 */
@TableName(value ="v_emp")
@DS("kingbase")
@Data
public class VEmp {
    /**
     *
     */
    @TableId(value = "employeeid", type = IdType.INPUT)
    private Integer employeeid;

    /**
     *
     */
    @TableField(value = "employeetypeid")
    private Integer employeetypeid;

    /**
     *
     */
    @TableField(value = "deptid")
    private Integer deptid;


    @TableField(value = "groupid")
    private Integer groupid;


    /**
     *
     */
    @TableField(value = "deptno")
    private String deptno;

    /**
     *
     */
    @TableField(value = "deptname")
    private String deptname;

    /**
     *
     */
    @TableField(value = "deptnameabbr")
    private String deptnameabbr;

    /**
     *
     */
    @TableField(value = "dept_flag")
    private Integer deptFlag;

    /**
     *
     */
    @TableField(value = "dept_teamid")
    private Integer deptTeamid;

    /**
     *
     */
    @TableField(value = "dept_team")
    private String deptTeam;

    /**
     *
     */
    @TableField(value = "employeeno")
    private String employeeno;

    /**
     *
     */
    @TableField(value = "employeename")
    private String employeename;

    /**
     *
     */
    @TableField(value = "emp_level")
    private String empLevel;

    /**
     *
     */
    @TableField(value = "emp_flag")
    private Integer empFlag;

    /**
     *
     */
    @TableField(value = "emp_healthid")
    private Integer empHealthid;

    /**
     *
     */
    @TableField(value = "emp_inv")
    private String empInv;

    /**
     *
     */
    @TableField(value = "emp_settle")
    private Integer empSettle;

    /**
     *
     */
    @TableField(value = "emp_personid")
    private String empPersonid;


    /**
     * 业务员id
     */
    @TableField(value = "yewuyuanid")
    private Integer yewuyuanid;

    /**
     * 业务员名字
     */
    @TableField(exist = false)
    private String yewuyuanname;


    /**
     * 查询关键字
     */
    @TableField(exist = false)
    private String keyword;

    /**
     * 单证员名字
     */
    @TableField(exist = false)
    private String invEmployeename;

    /**
     * 结算员名字
     */
    @TableField(exist = false)
    private String settleEmployeename;



    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();
}
