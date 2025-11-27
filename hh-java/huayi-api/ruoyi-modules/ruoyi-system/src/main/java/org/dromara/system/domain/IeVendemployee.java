package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 国内公司业务员对象 IE_VendEmployee
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_VendEmployee")
public class IeVendemployee extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关联国内公司编码
     */
    @TableField("vendorno")
    private String vendorno;

    /**
     * 业务员编码
     */
    @TableField("employeeid")
    private Long employeeid;




}
