package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 保险公司保险费率对象 IE_InsurRateT
 *
 * @author skype
 * @date 2025-03-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_InsurRateT")
public class IeInsurratet extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "InsurRateID", type = IdType.AUTO)
    private Long InsurRateID;

    /**
     * 保险公司号
     */
    @TableField("InsurCoNo")
    private String InsurCoNo;

    /**
     * 保险险种
     */
    @TableField("InsurType")
    private String InsurType;

    /**
     * 保险地区
     */
    @TableField("InsurRegion")
    private String InsurRegion;

    /**
     * 被保货物
     */
    @TableField("InsurGoods")
    private String InsurGoods;

    /**
     * 保险费率
     */
    @TableField("InsurRate")
    private BigDecimal InsurRate;

    /**
     * $column.columnComment
     */
    @TableField("CompensateRate")
    private BigDecimal CompensateRate;

    /**
     * 保险条款
     */
    @TableField("InsurTerm")
    private String InsurTerm;

    /**
     * 备忘录
     */
    @TableField("remark")
    private String remark;




}
