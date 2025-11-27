package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 商品准入多银行信息对象 ie_bankspending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_bankspending")
public class IeBankspending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "BandNo", type = IdType.AUTO)
    private Long BandNo;

    /**
     *
     */
    @TableField("AccountNo")
    private String AccountNo;

    /**
     *
     */
    @TableField("BankName")
    private String BankName;

    /**
     *
     */
    @TableField("CustNo")
    private String CustNo;

    /**
     *
     */
    @TableField("item1")
    private String item1;

    /**
     *
     */
    @TableField("item2")
    private String item2;

    /**
     *
     */
    @TableField("item3")
    private String item3;

    /**
     *
     */
    @TableField("item4")
    private String item4;

    /**
     *
     */
    @TableField("item5")
    private String item5;

    /**
     *
     */
    @TableField("item6")
    private String item6;

    /**
     *
     */
    @TableField("item7")
    private String item7;

    /**
     *
     */
    @TableField("item8")
    private String item8;

    /**
     *
     */
    @TableField("item9")
    private String item9;

    /**
     *
     */
    @TableField("item10")
    private String item10;

    /**
     *
     */
    @TableField("banknum")
    private String banknum;

    /**
     *
     */
    @TableField("ownbank")
    private String ownbank;




}
