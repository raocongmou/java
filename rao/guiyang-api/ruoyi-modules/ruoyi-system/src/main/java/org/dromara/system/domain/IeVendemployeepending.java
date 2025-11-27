package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 商品准入合作方信息对象 ie_vendemployeepending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_vendemployeepending")
public class IeVendemployeepending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关联国内公司编码
     */
    @TableField(value = "vendorno")
    private String vendorno;

    /**
     * 业务员编码
     */
    @TableField(value = "employeeid")
    private Long employeeid;




}
