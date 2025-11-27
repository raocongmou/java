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
 * 风控事由明细对象 ie_windcontrol_reason_detail
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_windcontrol_reason_detail")
public class IeWindcontrolReasonDetail extends MyBaseEntity{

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
    @TableField("docid")
    private Long docid;

    /**
     * 风控事由id
     */
    @TableField("fpkid")
    private Long fpkid;

    /**
     * 项目
     */
    @TableField("item")
    private String item;

    /**
     * 关联单
     */
    @TableField("docno")
    private String docno;

    /**
     * 勾选（0/1)，默认0
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 默认0
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 新建时的系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
