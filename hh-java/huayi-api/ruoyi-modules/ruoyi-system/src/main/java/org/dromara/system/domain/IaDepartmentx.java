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
 * 【请填写功能名称】对象 IA_DepartmentX
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IA_DepartmentX")
public class IaDepartmentx extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableId(value = "DeptID", type = IdType.AUTO)
    private Long DeptID;

    /**
     * $column.columnComment
     */
    @TableField("Dept0ID")
    private Long Dept0ID;

    /**
     * $column.columnComment
     */
    @TableField("DeptName")
    private String DeptName;

    /**
     * $column.columnComment
     */
    @TableField("DeptName_e")
    private String deptnameE;

    /**
     * $column.columnComment
     */
    @TableField("Description")
    private String Description;

    /**
     * $column.columnComment
     */
    @TableField("DeptNameAbbr")
    private String DeptNameAbbr;

    /**
     * $column.columnComment
     */
    @TableField("DeptNameAbbr_e")
    private String deptnameabbrE;

    /**
     * $column.columnComment
     */
    @TableField("Deptno")
    private String Deptno;

    /**
     * $column.columnComment
     */
    @TableField("DeptLevel")
    private Long DeptLevel;

    /**
     * $column.columnComment
     */
    @TableField("HeaderName")
    private String HeaderName;

    /**
     * $column.columnComment
     */
    @TableField("HeaderID")
    private Long HeaderID;

    /**
     * $column.columnComment
     */
    @TableField("Flag")
    private Long Flag;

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
    @TableField("flag1")
    private Long flag1;

    /**
     * $column.columnComment
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * $column.columnComment
     */
    @TableField("flag3")
    private Long flag3;

    /**
     * $column.columnComment
     */
    @TableField("refno1")
    private String refno1;

    /**
     * $column.columnComment
     */
    @TableField("refno2")
    private String refno2;

    /**
     * $column.columnComment
     */
    @TableField("refno3")
    private String refno3;



}
