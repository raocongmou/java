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
 * 启信宝对外投资对象 ie_vendors_develop
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_develop")
public class IeVendorsDevelop extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "infoid", type = IdType.AUTO)
    private Long infoid;

    /**
     * eid关联
     */
    @TableField("eid")
    private String eid;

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
     * 插入时间
     */
    @TableField("insert_date")
    private Date insertDate;

    /**
     * 许可文件编号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 许可文件名称
     */
    @TableField("ordername")
    private String ordername;

    /**
     * 有效期开始
     */
    @TableField("start_date")
    private Date startDate;

    /**
     * 有效期结束
     */
    @TableField("end_date")
    private Date endDate;

    /**
     * 许可机关/本轮投资人
     */
    @TableField("department")
    private String department;

    /**
     * 对外投资信息/许可内容/融资金额
     */
    @TableField("content")
    private String content;

    /**
     * 状态/融资轮次
     */
    @TableField("status")
    private String status;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * 角色
     */
    @TableField("role")
    private String role;

    /**
     * 地区名称
     */
    @TableField("area_name")
    private String areaName;

    /**
     * 发布时间/融资日期
     */
    @TableField("date1")
    private Date date1;

    /**
     * $column.columnComment
     */
    @TableField("cancel_flag")
    private String cancelFlag;

    /**
     * $column.columnComment
     */
    @TableField("annual_report")
    private String annualReport;

    /**
     * $column.columnComment
     */
    @TableField("industry_type")
    private String industryType;




}
