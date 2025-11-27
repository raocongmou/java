package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 共享组明细对象 pub_datasharegrpm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("pub_datasharegrpm")
public class PubDatasharegrpm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("sharegrpid")
    private Long sharegrpid;

    /**
     * 分享人id
     */
    @TableField("sharedmanid")
    private Long sharedmanid;

    /**
     * 控制标识
     */
    @TableField("control")
    private String control;




}
