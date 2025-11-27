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
 * 持续关注对象 ie_windcontrol_attention
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_windcontrol_attention")
public class IeWindcontrolAttention extends MyBaseEntity{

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
     * 项目
     */
    @TableField("attitem")
    private String attitem;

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
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 新建时的系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
