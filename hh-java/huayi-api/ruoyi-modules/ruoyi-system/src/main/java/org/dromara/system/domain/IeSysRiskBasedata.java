package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 风险表对象 ie_sys_risk_basedata
 *
 * @author Xsx
 * @date 2025-03-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_sys_risk_basedata")
public class IeSysRiskBasedata extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * 类型
     */
    @TableField("reftype")
    private String reftype;

    /**
     * $column.columnComment
     */
    @TableField("refcode")
    private String refcode;

    /**
     * $column.columnComment
     */
    @TableField("namec")
    private String namec;

    /**
     * $column.columnComment
     */
    @TableField("namee")
    private String namee;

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

    /**
     * $column.columnComment
     */
    @TableField("refno4")
    private String refno4;

    /**
     * $column.columnComment
     */
    @TableField("inputdate")
    private Date inputdate;

    /**
     * $column.columnComment
     */
    @TableField("empid")
    private Long empid;

    /**
     * $column.columnComment
     */
    @TableField("useflag")
    private Long useflag;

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
    @TableField("sysdate")
    private Date sysdate;




}
