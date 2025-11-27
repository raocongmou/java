package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName v_ie_jiesuan_s
 */
@TableName(value ="v_ie_jiesuan_s")
@Data
public class VIeJiesuanS {
    /**
     * 
     */
    @TableField(value = "SID")
    private Integer sid;

    /**
     * 
     */
    @TableField(value = "jsno")
    private String jsno;

    /**
     * 
     */
    @TableField(value = "jstype")
    private String jstype;

    /**
     * 
     */
    @TableField(value = "sxfrate")
    private BigDecimal sxfrate;

    /**
     * 
     */
    @TableField(value = "conamejc")
    private String conamejc;

    /**
     * 
     */
    @TableField(value = "invoiceno")
    private String invoiceno;

    /**
     * 
     */
    @TableField(value = "confirmno")
    private String confirmno;

    /**
     * 
     */
    @TableField(value = "dlvterm")
    private String dlvterm;

    /**
     * 
     */
    @TableField(value = "dlvport")
    private String dlvport;

    /**
     * 
     */
    @TableField(value = "countrynamee")
    private String countrynamee;

    /**
     * 
     */
    @TableField(value = "exportdate")
    private Date exportdate;

    /**
     * 
     */
    @TableField(value = "currencycode")
    private String currencycode;

    /**
     * 
     */
    @TableField(value = "exchrate")
    private BigDecimal exchrate;

    /**
     * 
     */
    @TableField(value = "totalprice")
    private BigDecimal totalprice;

    /**
     * 
     */
    @TableField(value = "totalpricea")
    private BigDecimal totalpricea;

    /**
     * 
     */
    @TableField(value = "totalpricebg")
    private BigDecimal totalpricebg;

    /**
     * 
     */
    @TableField(value = "totalpricebga")
    private BigDecimal totalpricebga;

    /**
     * 
     */
    @TableField(value = "feiyong1")
    private BigDecimal feiyong1;

    /**
     * 
     */
    @TableField(value = "feiyong2")
    private BigDecimal feiyong2;

    /**
     * 
     */
    @TableField(value = "feiyong3")
    private BigDecimal feiyong3;

    /**
     * 
     */
    @TableField(value = "feiyong4")
    private BigDecimal feiyong4;

    /**
     * 
     */
    @TableField(value = "feiyong5")
    private BigDecimal feiyong5;

    /**
     * 
     */
    @TableField(value = "feiyong6")
    private BigDecimal feiyong6;

    /**
     * 
     */
    @TableField(value = "feiyong7")
    private BigDecimal feiyong7;

    /**
     * 
     */
    @TableField(value = "feiyong8")
    private BigDecimal feiyong8;

    /**
     * 
     */
    @TableField(value = "feiyong9")
    private BigDecimal feiyong9;

    /**
     * 
     */
    @TableField(value = "feiyong10")
    private BigDecimal feiyong10;

    /**
     * 
     */
    @TableField(value = "feiyong11")
    private BigDecimal feiyong11;

    /**
     * 
     */
    @TableField(value = "feiyong12")
    private BigDecimal feiyong12;

    /**
     * 
     */
    @TableField(value = "feiyong13")
    private BigDecimal feiyong13;

    /**
     * 
     */
    @TableField(value = "feiyong14")
    private BigDecimal feiyong14;

    /**
     * 
     */
    @TableField(value = "feiyong15")
    private BigDecimal feiyong15;

    /**
     * 
     */
    @TableField(value = "feiyong16")
    private BigDecimal feiyong16;

    /**
     * 
     */
    @TableField(value = "feiyong17")
    private BigDecimal feiyong17;

    /**
     * 
     */
    @TableField(value = "feiyong18")
    private BigDecimal feiyong18;

    /**
     * 
     */
    @TableField(value = "feiyong19")
    private BigDecimal feiyong19;

    /**
     * 
     */
    @TableField(value = "feiyong20")
    private BigDecimal feiyong20;

    /**
     * 
     */
    @TableField(value = "totalamountset")
    private BigDecimal totalamountset;

    /**
     * 
     */
    @TableField(value = "totalamountseta")
    private BigDecimal totalamountseta;

    /**
     * 
     */
    @TableField(value = "totalamountts")
    private BigDecimal totalamountts;

    /**
     * 
     */
    @TableField(value = "totalamountsr")
    private BigDecimal totalamountsr;

    /**
     * 
     */
    @TableField(value = "totalamountkp")
    private BigDecimal totalamountkp;

    /**
     * 
     */
    @TableField(value = "totalamountpay")
    private BigDecimal totalamountpay;

    /**
     * 
     */
    @TableField(value = "totalamountwpay")
    private BigDecimal totalamountwpay;

    /**
     * 
     */
    @TableField(value = "totalamountzc")
    private BigDecimal totalamountzc;

    /**
     * 
     */
    @TableField(value = "totalamountlr")
    private BigDecimal totalamountlr;

    /**
     * 
     */
    @TableField(value = "totalamountye")
    private BigDecimal totalamountye;

    /**
     * 
     */
    @TableField(value = "protocolno")
    private String protocolno;

    /**
     * 
     */
    @TableField(value = "DeptId")
    private Integer deptid;

    /**
     * 
     */
    @TableField(value = "EmployeeId")
    private Integer employeeid;

    /**
     * 
     */
    @TableField(value = "EmpId")
    private Integer empid;

    /**
     * 
     */
    @TableField(value = "InputDate")
    private Date inputdate;

    /**
     * 
     */
    @TableField(value = "auditstatus")
    private String auditstatus;

    /**
     * 
     */
    @TableField(value = "Status")
    private String status;

    /**
     * 
     */
    @TableField(value = "note")
    private String note;

    /**
     * 
     */
    @TableField(value = "othervarchar1")
    private String othervarchar1;

    /**
     * 
     */
    @TableField(value = "othervarchar2")
    private String othervarchar2;

    /**
     * 
     */
    @TableField(value = "otherdecimal1")
    private BigDecimal otherdecimal1;

    /**
     * 
     */
    @TableField(value = "otherdecimal2")
    private BigDecimal otherdecimal2;

    /**
     * 
     */
    @TableField(value = "otherdecimal3")
    private BigDecimal otherdecimal3;

    /**
     * 
     */
    @TableField(value = "otherdecimal4")
    private BigDecimal otherdecimal4;

    /**
     * 
     */
    @TableField(value = "otherdecimal5")
    private BigDecimal otherdecimal5;

    /**
     * 
     */
    @TableField(value = "otherdecimal6")
    private BigDecimal otherdecimal6;

    /**
     * 
     */
    @TableField(value = "otherdecimal7")
    private BigDecimal otherdecimal7;

    /**
     * 
     */
    @TableField(value = "otherdecimal8")
    private BigDecimal otherdecimal8;

    /**
     * 
     */
    @TableField(value = "otherdatetime1")
    private Date otherdatetime1;

    /**
     * 
     */
    @TableField(value = "otherdatetime2")
    private Date otherdatetime2;

    /**
     * 
     */
    @TableField(value = "othertext")
    private String othertext;

    /**
     * 
     */
    @TableField(value = "isTakeOver")
    private Boolean istakeover;

    /**
     * 
     */
    @TableField(value = "TakeOverDate")
    private Date takeoverdate;

    /**
     * 
     */
    @TableField(value = "TakeOverMan")
    private Integer takeoverman;

    /**
     * 
     */
    @TableField(value = "deptidIn")
    private Integer deptidin;

    /**
     * 
     */
    @TableField(value = "jzflag")
    private Integer jzflag;

    /**
     * 
     */
    @TableField(value = "bgdh")
    private String bgdh;

    /**
     * 
     */
    @TableField(value = "dzempid")
    private Integer dzempid;

    /**
     * 
     */
    @TableField(value = "jsempid")
    private Integer jsempid;

    /**
     * 
     */
    @TableField(value = "teamid")
    private Integer teamid;

    /**
     * 
     */
    @TableField(value = "commrate")
    private BigDecimal commrate;

    /**
     * 
     */
    @TableField(value = "feerate")
    private BigDecimal feerate;

    /**
     * 
     */
    @TableField(value = "usdamount")
    private BigDecimal usdamount;

    /**
     * 
     */
    @TableField(value = "commamount")
    private BigDecimal commamount;

    /**
     * 
     */
    @TableField(value = "employeeno")
    private String employeeno;

    /**
     * 
     */
    @TableField(value = "decamount")
    private BigDecimal decamount;

    /**
     * 
     */
    @TableField(value = "clientlevel")
    private String clientlevel;

    /**
     * 
     */
    @TableField(value = "flag9")
    private Integer flag9;

    /**
     * 
     */
    @TableField(value = "isreturn")
    private Integer isreturn;

    /**
     * 
     */
    @TableField(value = "returndate")
    private Date returndate;

    /**
     * 
     */
    @TableField(value = "returnman")
    private Integer returnman;

    /**
     * 
     */
    @TableField(value = "ischeck")
    private Integer ischeck;

    /**
     * 
     */
    @TableField(value = "checkdate")
    private Date checkdate;

    /**
     * 
     */
    @TableField(value = "checkman")
    private Integer checkman;

    /**
     * 
     */
    @TableField(value = "returntype")
    private String returntype;

    /**
     * 
     */
    @TableField(value = "cardname")
    private String cardname;

    /**
     * 
     */
    @TableField(value = "cardno")
    private String cardno;

    /**
     * 
     */
    @TableField(value = "cardbank")
    private String cardbank;

    /**
     * 
     */
    @TableField(value = "isbad")
    private Integer isbad;

    /**
     * 
     */
    @TableField(value = "badtype")
    private String badtype;

    /**
     * 
     */
    @TableField(value = "unsetamt")
    private BigDecimal unsetamt;

    /**
     * 
     */
    @TableField(value = "unpayamt")
    private BigDecimal unpayamt;

    /**
     * 
     */
    @TableField(value = "costamt")
    private BigDecimal costamt;

    /**
     * 
     */
    @TableField(value = "lostamt")
    private BigDecimal lostamt;

    /**
     * 
     */
    @TableField(value = "unincome")
    private BigDecimal unincome;

    /**
     * 
     */
    @TableField(value = "isadt")
    private Integer isadt;

    /**
     * 
     */
    @TableField(value = "adtdate")
    private Date adtdate;

    /**
     * 
     */
    @TableField(value = "adtman")
    private Integer adtman;

    /**
     * 
     */
    @TableField(value = "auditstatusTitle")
    private String auditstatustitle;

    /**
     * 
     */
    @TableField(value = "deptname")
    private String deptname;

    /**
     * 
     */
    @TableField(value = "EmployeeName")
    private String employeename;

    /**
     * 
     */
    @TableField(value = "EMPName")
    private String empname;
}