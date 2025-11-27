package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 【请填写功能名称】对象 IE_NegotBank
 *
 * @author Xsx
 * @date 2025-01-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_NegotBank")
public class IeNegotbank extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 银行简称
     */
    @TableField("NegoBankAbb")
    private String NegoBankAbb;

    /**
     * 银行中文全称
     */
    @TableField("Kembm")
    private String Kembm;

    /**
     * 银行中文全称
     */
    @TableField("NegoBankNameC")
    private String NegoBankNameC;

    /**
     * 银行英文全称
     */
    @TableField("NegoBankNameE")
    private String NegoBankNameE;

    /**
     * 银行账号
     */
    @TableField("accountNo")
    private String accountNo;

    /**
     * 使用标志
     */
    @TableField("UsageFlag")
    private String UsageFlag;

    /**
     * 授信额度
     */
    @TableField("CriditSum")
    private BigDecimal CriditSum;

    /**
     * 信用贷款可证
     */
    @TableField("CSflag")
    private String CSflag;

    /**
     * 所属银行
     */
    @TableField("ownbank")
    private String ownbank;

    @TableField("CurrencyCode")
    private String CurrencyCode;

    @TableField("CSDate")
    private Long CSDate;

    @TableField("conamejc")
    private String conamejc;
}
