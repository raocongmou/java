package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 用户和数据角色关联对象 sys_user_datarole
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Data
@TableName("sys_user_datarole")
public class SysUserDatarole{


    /**
     * 用户ID
     */
    @TableId(type = IdType.INPUT)
    private Long userId;

    /**
     * 角色ID
     */

    private Long dataroleId;


}
