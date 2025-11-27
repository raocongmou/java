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
 * 更名信息对象 ie_vendors_change
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_change")
public class IeVendorsChange extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 关联字段
     */
    @TableField("vendorno")
    private String vendorno;

    /**
     * 更名钱名称
     */
    @TableField("conamec")
    private String conamec;

    /**
     * 更名后名称
     */
    @TableField("newname")
    private String newname;

    /**
     * 更名后简称
     */
    @TableField("newabb")
    private String newabb;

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
    @TableField("comment")
    private String comment;

    /**
     * $column.columnComment
     */
    @TableField("flag")
    private Long flag;

    /**
     * 更名人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 更名人
     */
    @TableField("sysdate")
    private Date sysdate;




}
