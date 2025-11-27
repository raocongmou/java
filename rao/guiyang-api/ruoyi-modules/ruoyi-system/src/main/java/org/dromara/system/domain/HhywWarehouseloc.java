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
 * 仓库主对象 hhyw_warehouseloc
 *
 * @author Xsx
 * @date 2025-09-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_warehouseloc")
public class HhywWarehouseloc extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 仓库编码
     */
    @TableField("warelocno")
    private String warelocno;

    /**
     * 仓库简称
     */
    @TableField("wareloc")
    private String wareloc;

    /**
     * 数据类型
     */
    @TableField("type")
    private String type;

    /**
     * 仓库名称
     */
    @TableField("warename")
    private String warename;

    /**
     * 仓库地址
     */
    @TableField("addr")
    private String addr;

    /**
     * 注册资本
     */
    @TableField("regcapital")
    private BigDecimal regcapital;

    /**
     * 状态
     */
    @TableField("state")
    private String state;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 库存上限
     */
    @TableField("totalvalue")
    private BigDecimal totalvalue;

    /**
     * 打印名称
     */
    @TableField("printname")
    private String printname;

    /**
     * 预留
     */
    @TableField("custno")
    private String custno;

    /**
     * 预留
     */
    @TableField("custname")
    private String custname;

    /**
     * 仓库组
     */
    @TableField("warelocgroup")
    private String warelocgroup;

    /**
     * 电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 联系人
     */
    @TableField("contact")
    private String contact;

    /**
     * 仓库类型
     */
    @TableField("waretype")
    private String waretype;

    /**
     * 地区
     */
    @TableField("area")
    private String area;

    /**
     * 预留
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 预留
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
