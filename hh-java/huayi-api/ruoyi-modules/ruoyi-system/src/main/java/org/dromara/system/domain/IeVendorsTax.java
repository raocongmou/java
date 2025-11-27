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
 * 启信宝税务信息对象 ie_vendors_tax
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_tax")
public class IeVendorsTax extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableField("infoid")
    private Long infoid;

    /**
     * eid关联
     */
    @TableField("eid")
    private String eid;

    /**
     * 是否具有一般纳税人资格
     */
    @TableField("has_qualific")
    private String hasQualific;

    /**
     * 纳税人资格认定日期
     */
    @TableField("judge_date")
    private Date judgeDate;

    /**
     * 主管税务机关
     */
    @TableField("manage_organ")
    private String manageOrgan;

    /**
     * 纳税人资格
     */
    @TableField("qualification")
    private String qualification;

    /**
     * A级纳税人评定年份
     */
    @TableField("year1")
    private String year1;

    /**
     * 维度
     */
    @TableField("changeTablename")
    private String changeTablename;

    /**
     * 记录类型（新增）
     */
    @TableField("changeType")
    private String changeType;




}
