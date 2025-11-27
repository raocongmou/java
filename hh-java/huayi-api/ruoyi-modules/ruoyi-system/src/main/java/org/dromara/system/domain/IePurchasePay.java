package org.dromara.system.domain;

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
 * 国内采购合同-预计付款对象 IE_Purchase_pay
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_Purchase_pay")
public class IePurchasePay extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "MID", type = IdType.AUTO)
    private Long MID;

    /**
     * 采购合同
     */
    @TableField("pono")
    private String pono;

    /**
     * 项目
     */
    @TableField("rcvconame")
    private String rcvconame;

    /**
     * 美金金额
     */
    @TableField("payusdamount")
    private BigDecimal payusdamount;

    /**
     * 人民币金额
     */
    @TableField("payrmbamount")
    private BigDecimal payrmbamount;

    /**
     * 备注
     */
    @TableField("note")
    private String note;




}
