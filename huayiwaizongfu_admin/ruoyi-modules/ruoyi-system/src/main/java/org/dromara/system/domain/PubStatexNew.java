package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 国内省信息对象 Pub_StateX_New
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("Pub_StateX_New")
public class PubStatexNew extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 省id
     */
    @TableField("StateID")
    private Long StateID;

    /**
     * 省名称
     */
    @TableField("StateName")
    private String StateName;




}
