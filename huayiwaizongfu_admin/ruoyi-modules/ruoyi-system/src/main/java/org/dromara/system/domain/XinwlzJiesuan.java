package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 *
 * @TableName xinwlz_jiesuan
 */
@TableName(value ="xinwlz_jiesuan")
@DS("sqlserverdb")
@Data
public class XinwlzJiesuan {
    /**
     *
     */
    @TableField(value = "sid")
    private Integer sid;

    /**
     *
     */
    @TableField(value = "deptid")
    private Integer deptid;

    /**
     *
     */
    @TableField(value = "employeeid")
    private Integer employeeid;

    /**
     *
     */
    @TableField(value = "employeeno")
    private String employeeno;

    /**
     *
     */
    @TableField(value = "employeename")
    private String employeename;

    /**
     *
     */
    @TableField(value = "oriamount")
    private BigDecimal oriamount;

    /**
     *
     */
    @TableField(value = "totalamount")
    private BigDecimal totalamount;

    /**
     *
     */
    @TableField(value = "profitamount")
    private BigDecimal profitamount;

    /**
     *
     */
    @TableField(value = "payamount")
    private BigDecimal payamount;

    /**
     *
     */
    @TableField(value = "createdate")
    private Date createdate;

    /**
     *
     */
    @TableField(value = "modifydate")
    private Date modifydate;

    /**
     *
     */
    @TableField(value = "mid")
    private Integer mid;

    /**
     *
     */
    @TableField(value = "msid")
    private Integer msid;

    /**
     *
     */
    @TableField(value = "memployeeid")
    private Integer memployeeid;

    /**
     *
     */
    @TableField(value = "wldate")
    private Date wldate;

    /**
     *
     */
    @TableField(value = "wlconame")
    private String wlconame;

    /**
     *
     */
    @TableField(value = "wlno")
    private String wlno;

    /**
     *
     */
    @TableField(value = "wlname")
    private String wlname;

    /**
     *
     */
    @TableField(value = "srcurrencycode")
    private String srcurrencycode;

    /**
     *
     */
    @TableField(value = "sramount")
    private BigDecimal sramount;

    /**
     *
     */
    @TableField(value = "srexchangerate")
    private BigDecimal srexchangerate;

    /**
     *
     */
    @TableField(value = "sramountrmb")
    private BigDecimal sramountrmb;

    /**
     *
     */
    @TableField(value = "zccurrencycode")
    private String zccurrencycode;

    /**
     *
     */
    @TableField(value = "zcamount")
    private BigDecimal zcamount;

    /**
     *
     */
    @TableField(value = "zcexchangerate")
    private BigDecimal zcexchangerate;

    /**
     *
     */
    @TableField(value = "zcamountrmb")
    private BigDecimal zcamountrmb;

    /**
     *
     */
    @TableField(value = "yeamount")
    private BigDecimal yeamount;

    /**
     *
     */
    @TableField(value = "lryeamount")
    private BigDecimal lryeamount;

    /**
     *
     */
    @TableField(value = "note")
    private String note;

    /**
     *
     */
    @TableField(value = "ftnote")
    private String ftnote;

    /**
     *
     */
    @TableField(value = "invoiceno")
    private String invoiceno;

    /**
     *
     */
    @TableField(value = "xgid")
    private Integer xgid;

    /**
     *
     */
    @TableField(value = "jlyeamount")
    private BigDecimal jlyeamount;

    /**
     *
     */
    @TableField(value = "yfpshamount")
    private BigDecimal yfpshamount;

    /**
     *
     */
    @TableField(value = "wfpshamount")
    private BigDecimal wfpshamount;

    /**
     *
     */
    @TableField(value = "yfphkamount")
    private BigDecimal yfphkamount;

    /**
     *
     */
    @TableField(value = "wfphkamount")
    private BigDecimal wfphkamount;

    /**
     *
     */
    @TableField(value = "iscs")
    private String iscs;

    /**
     *
     */
    @TableField(value = "yfpshamountyb")
    private BigDecimal yfpshamountyb;

    /**
     *
     */
    @TableField(value = "wfpshamountyb")
    private BigDecimal wfpshamountyb;

    /**
     *
     */
    @TableField(value = "sortdate")
    private Date sortdate;

    /**
     *
     */
    @TableField(value = "paytype")
    private String paytype;

    /**
     *
     */
    @TableField(value = "flag")
    private Integer flag;

    /**
     *
     */
    @TableField(value = "flag1")
    private Integer flag1;

    /**
     *
     */
    @TableField(value = "xgid1")
    private Integer xgid1;

    /**
     *
     */
    @TableField(value = "orisetamountyb")
    private BigDecimal orisetamountyb;

    /**
     *
     */
    @TableField(value = "orisetamountrmb")
    private BigDecimal orisetamountrmb;

    /**
     *
     */
    @TableField(value = "oripayamountyb")
    private BigDecimal oripayamountyb;

    /**
     *
     */
    @TableField(value = "oripayamountrmb")
    private BigDecimal oripayamountrmb;

    /**
     *
     */
    @TableField(value = "jzzyeamount")
    private BigDecimal jzzyeamount;

    /**
     *
     */
    @TableField(value = "jzlramount")
    private BigDecimal jzlramount;

    /**
     *
     */
    @TableField(value = "jzhkyeamount")
    private BigDecimal jzhkyeamount;

    /**
     *
     */
    @TableField(value = "flagjz")
    private Integer flagjz;

    /**
     *
     */
    @TableField(value = "countryname")
    private String countryname;
}
