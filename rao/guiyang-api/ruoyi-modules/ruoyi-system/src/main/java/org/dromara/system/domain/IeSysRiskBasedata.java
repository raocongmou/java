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
@DS("kingbase")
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
     *
     */
    @TableField("refcode")
    private String refcode;

    /**
     *
     */
    @TableField("namec")
    private String namec;

    /**
     *
     */
    @TableField("namee")
    private String namee;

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

    /**
     *
     */
    @TableField("refno4")
    private String refno4;

    /**
     *
     */
    @TableField("inputdate")
    private Date inputdate;

    /**
     *
     */
    @TableField("empid")
    private Long empid;

    /**
     *
     */
    @TableField("useflag")
    private Long useflag;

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
    @TableField("sysdate")
    private Date sysdate;




}
