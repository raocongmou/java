package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * data_permissions和data_permissions_onlyuser的id关联对象 data_permissions_net
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Data
//@EqualsAndHashCode(callSuper = true)
@TableName("data_permissions_net")
public class DataPermissionsNet {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     *
     */
    private Long permissionsuId;

    /**
     *
     */
    private Long permissionsId;


}
