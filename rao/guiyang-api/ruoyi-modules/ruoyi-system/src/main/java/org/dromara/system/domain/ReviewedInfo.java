package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 用户待审批记录对象 reviewed_info
 *
 * @author Xsx
 * @date 2025-07-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("reviewed_info")
public class ReviewedInfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 审批人id
     */
    @TableField("empid")
    private Long empid;

    /**
     * 待审批记录id
     */
    @TableField("ruid")
    private Long ruid;


    @TableField("createtime")
    private LocalDateTime createtime;

    @TableField("paraminfo")
    private String paraminfo;


}
