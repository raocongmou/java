package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysMenuCustom;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 常用菜单业务对象 sys_menu_custom
 *
 * @author LionLi
 * @date 2024-12-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysMenuCustom.class, reverseConvertGenerate = false)
public class SysMenuCustomBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long mcid;

    /**
     * 对应菜单管理的主键
     */
//    @NotNull(message = "对应菜单管理的主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long menuId;

    /**
     * 菜单名称
     */

    private String menuName;


}
