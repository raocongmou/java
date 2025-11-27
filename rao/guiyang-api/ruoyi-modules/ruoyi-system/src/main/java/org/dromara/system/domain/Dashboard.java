package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 首页驾驶舱对象 dashboard
 *
 * @author Xsx
 * @date 2025-08-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("dashboard")
public class Dashboard extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 客户端id
     */
    @TableField("client_id")
    private String clientId;

    /**
     * 客户端key
     */
    @TableField("client_key")
    private String clientKey;

    /**
     * 客户端秘钥
     */
    @TableField("client_secret")
    private String clientSecret;

    /**
     * 授权类型
     */
    @TableField("grant_type")
    private String grantType;

    /**
     * 设备类型
     */
    @TableField("device_type")
    private String deviceType;

    /**
     * token活跃超时时间
     */
    @TableField("active_timeout")
    private Long activeTimeout;

    /**
     * token固定超时
     */
    @TableField("timeout")
    private Long timeout;

    /**
     * 状态（0正常 1停用）
     */
    @TableField("status")
    private String status;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    @TableField("del_flag")
    private String delFlag;




}
