package org.dromara.system.modules.exchange.rate.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 基础数据 - 汇率
 */
@Data
@TableName("base_exchange_rate")
public class BaseExchangeRateDto {


    /**
     * id 主键 自增
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id ;


    /**
     * 货币编号
     */
    @TableField(value = "currencyCode")
    private  String currencyCode;
    /**
     * 货币名称
     */
    @TableField(value = "currencyName")
    private  String currencyName;
    /**
     * 发布时间
     */
    @TableField(value = "publish_time")
    private LocalDateTime publishTime ;

    /**
     * 中行折算价
     */
    @TableField(value = "middle_rate")
    private BigDecimal middleRate ;
    /**
     * 现汇卖出价
     */
    @TableField(value = "selling_rate")
    private BigDecimal sellingRate;
    /**
     * 现钞买入价
     */
    @TableField(value = "cash_buying_rate")
    private BigDecimal cashBuyingRate;
    /**
     * 现汇买入价
     */
    @TableField(value = "buying_rate")
    private BigDecimal buyingRate;
    /**
     * 现钞卖出价
     */
    @TableField(value = "cash_selling_rate")
    private BigDecimal cashSellingRate;
    /**
     * 发布时间戳 (秒)
     */
    @TableField(value = "publish_timestamp")
    private Integer publishTimestamp;
    /**
     * 创建时间
     */
    @TableField(value = "crdate")
    private LocalDateTime crdate;


}
