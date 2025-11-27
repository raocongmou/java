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
 * 变更记录对象 ie_vendors_qxb_log
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_qxb_log")
public class IeVendorsQxbLog extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "logid", type = IdType.AUTO)
    private Long logid;

    /**
     * 关联编号
     */
    @TableField("eid")
    private String eid;

    /**
     * 所属运输公司名称（中）
     */
    @TableField("name")
    private String name;

    /**
     * 变更时间
     */
    @TableField("changeDate")
    private Date changeDate;

    /**
     * 变更类型
     */
    @TableField("changeType")
    private String changeType;

    /**
     * 监控维度
     */
    @TableField("changeTablename")
    private String changeTablename;

    /**
     * 变更字段
     */
    @TableField("changeFields")
    private String changeFields;

    /**
     * 变更前内容
     */
    @TableField("changeBefore")
    private String changeBefore;

    /**
     * 变更后内容
     */
    @TableField("changeAfter")
    private String changeAfter;

    /**
     * 创建时间
     */
    @TableField("insertDate")
    private Date insertDate;

    /**
     * 已阅标识
     */
    @TableField("readflag")
    private Long readflag;

    /**
     * 阅读时间
     */
    @TableField("readdate")
    private Date readdate;

    /**
     * 阅读人
     */
    @TableField("readman")
    private Long readman;




}
