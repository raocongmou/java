package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @TableName IE_PdtCodeCT
 */
@TableName(value ="IE_PdtCodeCT")
@Data
public class IePdtcodect implements Serializable {
    /**
     *
     */
    @TableId(value = "PdtCodeC")
    private String pdtcodec;

    /**
     *
     */
    @TableField(value = "PdtNameE")
    private String pdtnamee;

    /**
     *
     */
    @TableField(value = "PdtNameC")
    private String pdtnamec;

    /**
     *
     */
    @TableField(value = "UnitC")
    private String unitc;

    /**
     *
     */
    @TableField(value = "UnitE")
    private String unite;

    /**
     *
     */
    @TableField(value = "Occurtimes")
    private Integer occurtimes;

    /**
     *
     */
    @TableField(value = "Needuse")
    private String needuse;

    /**
     *
     */
    @TableField(value = "DTRA")
    private BigDecimal dtra;

    /**
     *
     */
    @TableField(value = "DTRC")
    private BigDecimal dtrc;

    /**
     *
     */
    @TableField(value = "ATR")
    private BigDecimal atr;

    /**
     *
     */
    @TableField(value = "TRC")
    private BigDecimal trc;

    /**
     *
     */
    @TableField(value = "TRCst")
    private BigDecimal trcst;

    /**
     *
     */
    @TableField(value = "Contrla")
    private String contrla;

    /**
     *
     */
    @TableField(value = "bclass")
    private String bclass;

    /**
     *
     */
    @TableField(value = "bclassname")
    private String bclassname;

    /**
     *
     */
    @TableField(value = "taxcode")
    private String taxcode;

    /**
     *
     */
    @TableField(value = "flag")
    private Integer flag;

    /**
     *
     */
    @TableField(value = "taxflag")
    private Integer taxflag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
