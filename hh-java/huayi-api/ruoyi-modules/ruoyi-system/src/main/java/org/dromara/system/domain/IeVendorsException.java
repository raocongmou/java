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
 * 启信宝融资情况对象 ie_vendors_exception
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_exception")
public class IeVendorsException extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "infoid", type = IdType.AUTO)
    private Long infoid;

    /**
     * 维度
     */
    @TableField("changeTablename")
    private String changeTablename;

    /**
     * 类型
     */
    @TableField("changeType")
    private String changeType;

    /**
     * eid关联
     */
    @TableField("eid")
    private String eid;

    /**
     * 注册号/登记编号
     */
    @TableField("number")
    private String number;

    /**
     * 登记日期/股权出质设立登记日期/协助公示通知书文号
     */
    @TableField("infoDate")
    private Date infoDate;

    /**
     * 被担保债权数额/出质股权数额/股权数额
     */
    @TableField("amount")
    private String amount;

    /**
     * 状态
     */
    @TableField("status")
    private String status;

    /**
     * 作出决定机关
     */
    @TableField("court")
    private String court;

    /**
     * 案由
     */
    @TableField("case_cause")
    private String caseCause;

    /**
     * 公示时间
     */
    @TableField("hearing_date")
    private Date hearingDate;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * $column.columnComment
     */
    @TableField("detail")
    private String detail;

    /**
     * 结果
     */
    @TableField("result")
    private String result;

    /**
     * 公示信息
     */
    @TableField("tags")
    private String tags;

    /**
     * 被担保债权种类
     */
    @TableField("type")
    private String type;

    /**
     * 出质人名称/被执行人姓名
     */
    @TableField("people")
    private String people;

    /**
     * 质权人名称
     */
    @TableField("people01")
    private String people01;

    /**
     * 角色
     */
    @TableField("role")
    private String role;

    /**
     * $column.columnComment
     */
    @TableField("history_overdue_amount")
    private String historyOverdueAmount;

    /**
     * 移入原因
     */
    @TableField("in_reason")
    private String inReason;

    /**
     * 移入时间
     */
    @TableField("in_date")
    private Date inDate;

    /**
     * 移出原因
     */
    @TableField("out_reason")
    private String outReason;

    /**
     * 移出时间
     */
    @TableField("out_date")
    private Date outDate;

    /**
     * $column.columnComment
     */
    @TableField("content")
    private String content;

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
