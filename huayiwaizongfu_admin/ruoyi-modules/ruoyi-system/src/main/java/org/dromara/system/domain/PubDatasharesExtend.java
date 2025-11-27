package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 数据共享权限对象 pub_datashares_extend
 *
 * @author Xsx
 * @date 2025-06-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("pub_datashares_extend")
public class PubDatasharesExtend extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * $column.columnComment
     */
    @TableField("extendid")
    private Long extendid;

    /**
     * $column.columnComment
     */
    @TableField("objectno")
    private String objectno;

    /**
     * $column.columnComment
     */
    @TableField("sharingmanid")
    private Long sharingmanid;

    /**
     * $column.columnComment
     */
    @TableField("deptflag")
    private String deptflag;

    /**
     * $column.columnComment
     */
    @TableField("empid")
    private Long empid;

    /**
     * $column.columnComment
     */
    @TableField("shareedit")
    private String shareedit;

    /**
     * $column.columnComment
     */
    @TableField("shareview")
    private String shareview;




}
