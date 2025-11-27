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
 * 数据共享对象 pub_datashares
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("pub_datashares")
public class PubDatashares extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableId(value = "datashareid", type = IdType.AUTO)
    private Long datashareid;

    /**
     * $column.columnComment
     */
    @TableField("sharingmanid")
    private Long sharingmanid;

    /**
     * $column.columnComment
     */
    @TableField("sharegrpid")
    private Long sharegrpid;

    /**
     * $column.columnComment
     */
    @TableField("objectno")
    private String objectno;

    /**
     * $column.columnComment
     */
    @TableField("objname")
    private String objname;

    /**
     * $column.columnComment
     */
    @TableField("shareview")
    private String shareview;

    /**
     * $column.columnComment
     */
    @TableField("shareedit")
    private String shareedit;

    /**
     * $column.columnComment
     */
    @TableField("sharetype")
    private String sharetype;

    /**
     * $column.columnComment
     */
    @TableField("sharedate")
    private Date sharedate;

    /**
     * $column.columnComment
     */
    @TableField("control")
    private String control;

    /**
     * $column.columnComment
     */
    @TableField("deptflag")
    private String deptflag;

    /**
     * $column.columnComment
     */
    @TableField("deptid")
    private Long deptid;




}
