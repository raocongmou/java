package org.dromara.system.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 控制台数据权限设置对象 t_middleground_config
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("t_middleground_config")
public class TMiddlegroundConfig extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 用户id
     */
    @TableField("empid")
    private Long empid;

    /**
     * 数据编码
     */
    @TableField("dataobj")
    private String dataobj;

    /**
     * 是否显示
     */
    @TableField("visible")
    private Long visible;

    /**
     * 权限范围
     */
    @TableField("scope")
    private String scope;


    @TableField(exist = false)
    private String employeeno;

    @TableField(exist = false)
    private String employeename;




}
