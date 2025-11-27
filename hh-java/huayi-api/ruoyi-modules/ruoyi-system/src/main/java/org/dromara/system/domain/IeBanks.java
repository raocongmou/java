package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 多账户对象 ie_Banks
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_Banks")
public class IeBanks extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "BandNo", type = IdType.INPUT)
    private Long BandNo;

    /**
     * 开户行账号
     */
    @TableField("AccountNo")
    private String AccountNo;

    /**
     * 开户行名称
     */
    @TableField("BankName")
    private String BankName;

    /**
     * 关联号
     */
    @TableField("CustNo")
    private String CustNo;

    /**
     * $column.columnComment
     */
    @TableField("item1")
    private String item1;

    /**
     * $column.columnComment
     */
    @TableField("item2")
    private String item2;

    /**
     * $column.columnComment
     */
    @TableField("item3")
    private String item3;

    /**
     * $column.columnComment
     */
    @TableField("item4")
    private String item4;

    /**
     * $column.columnComment
     */
    @TableField("item5")
    private String item5;

    /**
     * $column.columnComment
     */
    @TableField("item6")
    private String item6;

    /**
     * $column.columnComment
     */
    @TableField("item7")
    private String item7;

    /**
     * $column.columnComment
     */
    @TableField("item8")
    private String item8;

    /**
     * $column.columnComment
     */
    @TableField("item9")
    private String item9;

    /**
     * $column.columnComment
     */
    @TableField("item10")
    private String item10;

    /**
     * 联行号
     */
    @TableField("banknum")
    private String banknum;

    /**
     * 所属银行
     */
    @TableField("ownbank")
    private String ownbank;




}
