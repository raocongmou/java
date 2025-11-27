package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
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
@DS("kingbase")
@TableName("IA_DepartmentX")
public class IaDepartmentx extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "DeptID", type = IdType.AUTO)
    private Long DeptID;

    /**
     *
     */
    @TableField("Dept0ID")
    private Long Dept0ID;

    /**
     *
     */
    @TableField("DeptName")
    private String DeptName;

    /**
     *
     */
    @TableField("DeptName_e")
    private String deptnameE;

    /**
     *
     */
    @TableField("Description")
    private String Description;

    /**
     *
     */
    @TableField("DeptNameAbbr")
    private String DeptNameAbbr;

    /**
     *
     */
    @TableField("DeptNameAbbr_e")
    private String deptnameabbrE;

    /**
     *
     */
    @TableField("Deptno")
    private String Deptno;

    /**
     *
     */
    @TableField("DeptLevel")
    private Long DeptLevel;

    /**
     *
     */
    @TableField("HeaderName")
    private String HeaderName;

    /**
     *
     */
    @TableField("HeaderID")
    private Long HeaderID;

    /**
     *
     */
    @TableField("Flag")
    private Long Flag;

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
    @TableField("flag1")
    private Long flag1;

    /**
     *
     */
    @TableField("flag2")
    private Long flag2;

    /**
     *
     */
    @TableField("flag3")
    private Long flag3;

    /**
     *
     */
    @TableField("refno1")
    private String refno1;

    /**
     *
     */
    @TableField("refno2")
    private String refno2;

    /**
     *
     */
    @TableField("refno3")
    private String refno3;

    @TableField("create_time")
    private Date createTime;

}
