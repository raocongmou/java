package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @TableName HR_DepartmentX
 */
@TableName(value ="HR_DepartmentX")
@Data
@DS("kingbase")
public class HrDepartmentx implements Serializable {
    /**
     *
     */
    @TableId(value = "DeptID" , type = IdType.AUTO)
    private Integer deptid;

    /**
     *
     */
    @TableField(value = "Dept0ID")
    private Integer dept0id;

    /**
     *
     */
    @TableField(value = "DeptName")
    private String deptname;

    /**
     *
     */
    @TableField(value = "DeptName_e")
    private String deptnameE;

    /**
     *
     */
    @TableField(value = "Description")
    private String description;

    /**
     *
     */
    @TableField(value = "DeptNameAbbr")
    private String deptnameabbr;

    /**
     *
     */
    @TableField(value = "DeptNameAbbr_e")
    private String deptnameabbrE;

    /**
     *
     */
    @TableField(value = "DeptNo")
    private String deptno;

    /**
     *
     */
    @TableField(value = "DeptLevel")
    private Integer deptlevel;

    /**
     *
     */
    @TableField(value = "HeaderName")
    private String headername;

    /**
     *
     */
    @TableField(value = "HeaderID")
    private Integer headerid;

    /**
     *
     */
    @TableField(value = "Flag")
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
    @TableField(value = "flag1")
    private Integer flag1;

    /**
     *
     */
    @TableField(value = "flag2")
    private Integer flag2;

    /**
     *
     */
    @TableField(value = "flag3")
    private Integer flag3;

    /**
     *
     */
    @TableField(value = "refno1")
    private String refno1;

    /**
     *
     */
    @TableField(value = "refno2")
    private String refno2;

    /**
     *
     */
    @TableField(value = "refno3")
    private String refno3;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
