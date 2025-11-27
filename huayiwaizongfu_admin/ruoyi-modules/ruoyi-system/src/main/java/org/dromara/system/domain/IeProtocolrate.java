package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 出口协议明细表对象 IE_protocolRate
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_protocolRate")
public class IeProtocolrate extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "ProRateid", type = IdType.AUTO)
    private Long ProRateid;

    /**
     * 协议ID
     */
    @TableField("protocolID")
    private Long protocolID;

    /**
     * 退税率%
     */
    @TableField("DTRA")
    private Long DTRA;

    /**
     * 汇比
     */
    @TableField("OtherRate")
    private Long OtherRate;

    /**
     * 征税率%
     */
    @TableField("atr")
    private Long atr;




}
