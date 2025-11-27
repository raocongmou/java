package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 自定义列字段配置对象 sys_fieldconfig
 *
 * @author Xsx
 * @date 2024-12-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_fieldconfig")
public class SysFieldconfig extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 缓存名称
     */
    private String storekey;

    /**
     * 字段配置
     */
    private String storedata;





}
