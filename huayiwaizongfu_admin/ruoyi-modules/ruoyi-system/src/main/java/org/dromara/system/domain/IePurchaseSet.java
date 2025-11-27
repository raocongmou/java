package org.dromara.system.domain;

import com.esotericsoftware.kryo.serializers.FieldSerializer;
import lombok.NonNull;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 国内采购合同-预计收汇对象 IE_Purchase_set
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_Purchase_set")
public class IePurchaseSet extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "MID", type = IdType.AUTO)
    private Long MID;

    /**
     * 采购合同
     */
    @TableField("pono")
    private String pono;
    /**
     * 日期
     */
    @TableField("settlementdate")
    private Date settlementdate;

    /**
     * 汇率
     */
    @TableField("exchangerate")
    private BigDecimal exchangerate;

    /**
     * 原币
     */
    @TableField("setusdamount")
    private BigDecimal setusdamount;

    /**
     * 备注
     */
    @TableField("note")
    private String note;

    @TableField("setrmbamount")
    private BigDecimal setrmbamount;




}
