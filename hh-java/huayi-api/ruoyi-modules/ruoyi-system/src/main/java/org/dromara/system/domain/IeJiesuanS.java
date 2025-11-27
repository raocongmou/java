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
import java.util.Date;

/**
 * 出口结算单对象 ie_jiesuan_s
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_jiesuan_s")
public class IeJiesuanS extends MyBaseEntity{



    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "SID",type = IdType.INPUT)
    private Long SID;

    /**
     * 结算单号
     */
    @TableField("jsno")
    private String jsno;

    /**
     * 结算方式
     */
    @TableField("jstype")
    private String jstype;

    /**
     * 手续费率
     */
    @TableField("sxfrate")
    private BigDecimal sxfrate;

    /**
     * 我方简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 出口发票号
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 内部号码
     */
    @TableField("confirmno")
    private String confirmno;

    /**
     * 价格条款
     */
    @TableField("dlvterm")
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @TableField("dlvport")
    private String dlvport;

    /**
     * 运抵国/地区
     */
    @TableField("countrynamee")
    private String countrynamee;

    /**
     * 出口日期
     */
    @TableField("exportdate")
    private Date exportdate;

    /**
     * 发票币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * $column.columnComment
     */
    @TableField("totalprice")
    private BigDecimal totalprice;

    /**
     * 结算金额
     */
    @TableField("totalpricea")
    private BigDecimal totalpricea;

    /**
     * FOB报关金额
     */
    @TableField("totalpricebg")
    private BigDecimal totalpricebg;

    /**
     * $column.columnComment
     */
    @TableField("totalpricebga")
    private BigDecimal totalpricebga;

    /**
     * 1.海运费
     */
    @TableField("feiyong1")
    private BigDecimal feiyong1;

    /**
     * 2.内陆运费
     */
    @TableField("feiyong2")
    private BigDecimal feiyong2;

    /**
     * 3.保险费
     */
    @TableField("feiyong3")
    private BigDecimal feiyong3;

    /**
     * 4.银行费
     */
    @TableField("feiyong4")
    private BigDecimal feiyong4;

    /**
     * 5.邮寄费
     */
    @TableField("feiyong5")
    private BigDecimal feiyong5;

    /**
     * 6.L/C通知费
     */
    @TableField("feiyong6")
    private BigDecimal feiyong6;

    /**
     * 7.FORM A OR C.O.
     */
    @TableField("feiyong7")
    private BigDecimal feiyong7;

    /**
     * 8.商检费
     */
    @TableField("feiyong8")
    private BigDecimal feiyong8;

    /**
     * 9.现金交入
     */
    @TableField("feiyong9")
    private BigDecimal feiyong9;

    /**
     * 10.现金取出
     */
    @TableField("feiyong10")
    private BigDecimal feiyong10;

    /**
     * 11.费用
     */
    @TableField("feiyong11")
    private BigDecimal feiyong11;

    /**
     * 12.退税息
     */
    @TableField("feiyong12")
    private BigDecimal feiyong12;

    /**
     * 13.办公费：1‰
     */
    @TableField("feiyong13")
    private BigDecimal feiyong13;

    /**
     * 14.邮电费
     */
    @TableField("feiyong14")
    private BigDecimal feiyong14;

    /**
     * 15.印花税、水利基金：1.5‰
     */
    @TableField("feiyong15")
    private BigDecimal feiyong15;

    /**
     * 16.客户佣金
     */
    @TableField("feiyong16")
    private BigDecimal feiyong16;

    /**
     * 17.市局积累、管理费：3‰
     */
    @TableField("feiyong17")
    private BigDecimal feiyong17;

    /**
     * 18.集装箱码头包干费
     */
    @TableField("feiyong18")
    private BigDecimal feiyong18;

    /**
     * 19.其他
     */
    @TableField("feiyong19")
    private BigDecimal feiyong19;

    /**
     * 20.其他费用
     */
    @TableField("feiyong20")
    private BigDecimal feiyong20;

    /**
     * 收汇合计(USD)
     */
    @TableField("totalamountset")
    private BigDecimal totalamountset;

    /**
     * 收汇合计(RMB)
     */
    @TableField("totalamountseta")
    private BigDecimal totalamountseta;

    /**
     * 可退税额合计
     */
    @TableField("totalamountts")
    private BigDecimal totalamountts;

    /**
     * 收入合计
     */
    @TableField("totalamountsr")
    private BigDecimal totalamountsr;

    /**
     * 开票金额合计
     */
    @TableField("totalamountkp")
    private BigDecimal totalamountkp;

    /**
     * 付款金额合计
     */
    @TableField("totalamountpay")
    private BigDecimal totalamountpay;

    /**
     * 未付款金额
     */
    @TableField("totalamountwpay")
    private BigDecimal totalamountwpay;

    /**
     * 支出合计
     */
    @TableField("totalamountzc")
    private BigDecimal totalamountzc;

    /**
     * 我方收入
     */
    @TableField("totalamountlr")
    private BigDecimal totalamountlr;

    /**
     * 测算余额
     */
    @TableField("totalamountye")
    private BigDecimal totalamountye;

    /**
     * 协议号
     */
    @TableField("protocolno")
    private String protocolno;

    /**
     * 部门
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     * 客户
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     * 录入人
     */
    @TableField("EmpId")
    private Long EmpId;

    /**
     * 录入日期
     */
    @TableField("InputDate")
    private Date InputDate;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * $column.columnComment
     */
    @TableField("Status")
    private String Status;

    /**
     * 备注
     */
    @TableField("note")
    private String note;

    /**
     * 特殊情况需要计算退税
     */
    @TableField("othervarchar1")
    private String othervarchar1;

    /**
     * 预结算
     */
    @TableField("othervarchar2")
    private String othervarchar2;

    /**
     * $column.columnComment
     */
    @TableField("otherdecimal1")
    private Double otherdecimal1;

    /**
     * 海运费后面相关字段
     */
    @TableField("otherdecimal2")
    private Double otherdecimal2;

    /**
     * $column.columnComment
     */
    @TableField("otherdecimal3")
    private Double otherdecimal3;

    /**
     * 已退税额
     */
    @TableField("otherdecimal4")
    private Double otherdecimal4;

    /**
     * $column.columnComment
     */
    @TableField("otherdecimal5")
    private Double otherdecimal5;

    /**
     * $column.columnComment
     */
    @TableField("otherdecimal6")
    private Double otherdecimal6;

    /**
     * $column.columnComment
     */
    @TableField("otherdecimal7")
    private Double otherdecimal7;

    /**
     * 1
     */
    @TableField("otherdecimal8")
    private Double otherdecimal8;

    /**
     * $column.columnComment
     */
    @TableField("otherdatetime1")
    private Date otherdatetime1;

    /**
     * 退单日期
     */
    @TableField("otherdatetime2")
    private Date otherdatetime2;

    /**
     * $column.columnComment
     */
    @TableField("othertext")
    private String othertext;

    /**
     * 已交接
     */
    @TableField("isTakeOver")
    private String isTakeOver;

    /**
     * $column.columnComment
     */
    @TableField("TakeOverDate")
    private Date TakeOverDate;

    /**
     * $column.columnComment
     */
    @TableField("TakeOverMan")
    private Long TakeOverMan;

    /**
     * $column.columnComment
     */
    @TableField("deptidIn")
    private Long deptidIn;

    /**
     * $column.columnComment
     */
    @TableField("jzflag")
    private Long jzflag;

    /**
     * 报关单号
     */
    @TableField("bgdh")
    private String bgdh;

    /**
     * $column.columnComment
     */
    @TableField("dzempid")
    private Long dzempid;

    /**
     * $column.columnComment
     */
    @TableField("jsempid")
    private Long jsempid;

    /**
     * 所属团队
     */
    @TableField("teamid")
    private Long teamid;

    /**
     * 佣金率
     */
    @TableField("commrate")
    private BigDecimal commrate;

    /**
     * 实收费率
     */
    @TableField("feerate")
    private BigDecimal feerate;

    /**
     * 美元金额
     */
    @TableField("usdamount")
    private BigDecimal usdamount;

    /**
     * 返还
     */
    @TableField("commamount")
    private BigDecimal commamount;

    /**
     * $column.columnComment
     */
    @TableField("employeeno")
    private String employeeno;

    /**
     * $column.columnComment
     */
    @TableField("decamount")
    private BigDecimal decamount;

    /**
     * 委托方级别
     */
    @TableField("clientlevel")
    private String clientlevel;

    /**
     * $column.columnComment
     */
    @TableField("flag9")
    private Long flag9;

    /**
     * $column.columnComment
     */
    @TableField("isreturn")
    private Long isreturn;

    /**
     * $column.columnComment
     */
    @TableField("returndate")
    private Date returndate;

    /**
     * $column.columnComment
     */
    @TableField("returnman")
    private Long returnman;

    /**
     * $column.columnComment
     */
    @TableField("ischeck")
    private Long ischeck;

    /**
     * $column.columnComment
     */
    @TableField("checkdate")
    private Date checkdate;

    /**
     * $column.columnComment
     */
    @TableField("checkman")
    private Long checkman;

    /**
     * $column.columnComment
     */
    @TableField("returntype")
    private String returntype;

    /**
     * $column.columnComment
     */
    @TableField("cardname")
    private String cardname;

    /**
     * $column.columnComment
     */
    @TableField("cardno")
    private String cardno;

    /**
     * $column.columnComment
     */
    @TableField("cardbank")
    private String cardbank;

    /**
     * $column.columnComment
     */
    @TableField("isbad")
    private Long isbad;

    /**
     * $column.columnComment
     */
    @TableField("badtype")
    private String badtype;

    /**
     * $column.columnComment
     */
    @TableField("unsetamt")
    private BigDecimal unsetamt;

    /**
     * $column.columnComment
     */
    @TableField("unpayamt")
    private BigDecimal unpayamt;

    /**
     * $column.columnComment
     */
    @TableField("costamt")
    private BigDecimal costamt;

    /**
     * $column.columnComment
     */
    @TableField("lostamt")
    private BigDecimal lostamt;

    /**
     * $column.columnComment
     */
    @TableField("unincome")
    private BigDecimal unincome;

    /**
     * $column.columnComment
     */
    @TableField("isadt")
    private Long isadt;

    /**
     * $column.columnComment
     */
    @TableField("adtdate")
    private Date adtdate;

    /**
     * $column.columnComment
     */
    @TableField("adtman")
    private Long adtman;


    @TableField(exist = false)
    private String teamtitle;


}
