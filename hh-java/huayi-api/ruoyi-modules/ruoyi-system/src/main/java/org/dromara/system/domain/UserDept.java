package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 部门用户关联对象 user_dept
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Data
@TableName("user_dept")
public class UserDept{

    /**
     * 用户ID
     */
    @TableId(type = IdType.INPUT)
    private Long userId;

    /**
     * 部门id
     */
    private Long deptId;


}
