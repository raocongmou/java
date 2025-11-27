package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 函调及代理证管理对象 handiao
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("handiao")
public class Handiao extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "hdid", type = IdType.AUTO)
    private Long hdid;

    /**
     *
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     *
     */
    @TableField("exportdate")
    private Date exportdate;

    /**
     *
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     *
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     *
     */
    @TableField("dlvterm")
    private String dlvterm;

    /**
     *
     */
    @TableField("dlvport")
    private String dlvport;

    /**
     *
     */
    @TableField("bgdh")
    private String bgdh;

    /**
     *
     */
    @TableField("EmpId")
    private Long EmpId;

    /**
     *
     */
    @TableField("InputDate")
    private Date InputDate;

    /**
     *
     */
    @TableField("hdtzsj")
    private Date hdtzsj;

    /**
     *
     */
    @TableField("hdgc")
    private String hdgc;

    /**
     *
     */
    @TableField("hdje")
    private String hdje;

    /**
     *
     */
    @TableField("zltjsjsj")
    private Date zltjsjsj;

    /**
     *
     */
    @TableField("tsrksj")
    private Date tsrksj;

    /**
     *
     */
    @TableField("hdtsje")
    private String hdtsje;

    /**
     *
     */
    @TableField("dlzgc")
    private String dlzgc;

    /**
     *
     */
    @TableField("dlzh")
    private String dlzh;

    /**
     *
     */
    @TableField("dlzsj")
    private Date dlzsj;

    /**
     *
     */
    @TableField("dlztsje")
    private String dlztsje;

    /**
     *
     */
    @TableField("totalpricebg")
    private String totalpricebg;

    /**
     * 类型：D|代理证;H|函调;
     */
    @TableField("type")
    private String type;




}
