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
 * 风控事由对象 ie_windcontrol_reason
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_windcontrol_reason")
public class IeWindcontrolReason extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 风控事由id 主键（sequencename = ‘ie_wind_reasonid’）
     */
    @TableId(value = "pkid", type = IdType.INPUT)
    private Long pkid;

    /**
     * 风控单ID
     */
    @TableField("fpkid")
    private Long fpkid;

    /**
     * 风控事由代码
     */
    @TableField("windcode")
    private String windcode;

    /**
     * 风控事由代码
     */
    @TableField("windreason")
    private String windreason;

    /**
     * 新建时的系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
