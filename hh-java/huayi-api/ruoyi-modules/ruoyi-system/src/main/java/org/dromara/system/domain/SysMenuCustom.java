package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 常用菜单对象 sys_menu_custom
 *
 * @author LionLi
 * @date 2024-12-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_menu_custom")
public class SysMenuCustom extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "mcid")
    private Long mcid;

    /**
     * 对应菜单管理的主键
     */
    private Long menuId;


    /**
     * 菜单名称
     */
    @TableField(exist = false)
    private String menuName;

    @TableField(exist = false)
    private String path;
    @TableField(exist = false)
    private String icon;

}
