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
 * 结算单开票信息对象 ie_jesuan_poinvoice
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_jesuan_poinvoice")
public class IeJesuanPoinvoice extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("MID")
    private Long MID;

    /**
     * 结算单主键
     */
    @TableField("SID")
    private Long SID;

    /**
     * 开票信息编号
     */
    @TableField("poinvoiceno")
    private String poinvoiceno;

    /**
     * 开票时间
     */
    @TableField("invoicedate")
    private Date invoicedate;

    /**
     * 开票公司
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 商品编码
     */
    @TableField("pdtcodec")
    private String pdtcodec;

    /**
     * 金额
     */
    @TableField("noteamount")
    private BigDecimal noteamount;

    /**
     * 退税率
     */
    @TableField("dtra")
    private BigDecimal dtra;

    /**
     * 增税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 其他费用
     */
    @TableField("otherrate")
    private BigDecimal otherrate;

    /**
     * 备注
     */
    @TableField("note")
    private String note;




}
