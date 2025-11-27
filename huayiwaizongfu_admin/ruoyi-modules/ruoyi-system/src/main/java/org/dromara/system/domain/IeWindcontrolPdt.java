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
 * 风控商品大类对象 ie_windcontrol_pdt
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_windcontrol_pdt")
public class IeWindcontrolPdt extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 风控单ID
     */
    @TableField("fpkid")
    private Long fpkid;

    /**
     * $column.columnComment
     */
    @TableField("pdtcodeno")
    private String pdtcodeno;

    /**
     * 商品大类编码
     */
    @TableField("pdtclass")
    private String pdtclass;

    /**
     * 商品大类名称（中文）
     */
    @TableField("pdtnamec")
    private String pdtnamec;

    /**
     * 商品大类名称（英文）
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 新建时的系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
