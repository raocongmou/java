package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeJiesuanS;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 出口结算单业务对象 ie_jiesuan_s
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = IeJiesuanS.class, reverseConvertGenerate = false)
public class IeJiesuanSBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
//    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long SID;

    /**
     * 结算单号
     */
//    @NotBlank(message = "结算单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jsno;

    /**
     * 结算方式
     */
//    @NotBlank(message = "结算方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jstype;

    /**
     * 手续费率
     */
//    @NotNull(message = "手续费率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sxfrate;

    /**
     * 我方简称
     */
//    @NotBlank(message = "我方简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 出口发票号
     */
//    @NotBlank(message = "出口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * 内部号码
     */
//    @NotBlank(message = "内部号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String confirmno;

    /**
     * 价格条款
     */
//    @NotBlank(message = "价格条款不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvterm;

    /**
     * 价格条款港口
     */
//    @NotBlank(message = "价格条款港口不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvport;

    /**
     * 运抵国/地区
     */
//    @NotBlank(message = "运抵国/地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrynamee;

    /**
     * 出口日期
     */
//    @NotNull(message = "出口日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date exportdate;

    /**
     * 发票币种
     */
//    @NotBlank(message = "发票币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 汇率
     */
    //@NotNull(message = "汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalprice;

    /**
     * 结算金额
     */
    //@NotNull(message = "结算金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalpricea;

    /**
     * FOB报关金额
     */
    //@NotNull(message = "FOB报关金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalpricebg;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalpricebga;

    /**
     * 1.海运费
     */
    //@NotNull(message = "1.海运费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong1;

    /**
     * 2.内陆运费
     */
    //@NotNull(message = "2.内陆运费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong2;

    /**
     * 3.保险费
     */
    //@NotNull(message = "3.保险费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong3;

    /**
     * 4.银行费
     */
    //@NotNull(message = "4.银行费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong4;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong5;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong6;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong7;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong8;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong9;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong10;

    /**
     * 11.费用
     */
    //@NotNull(message = "11.费用不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong11;

    /**
     * 12.退税息
     */
    //@NotNull(message = "12.退税息不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong12;

    /**
     * 13.办公费：1‰
     */
    //@NotNull(message = "13.办公费：1‰不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong13;

    /**
     * 14.邮电费
     */
    //@NotNull(message = "14.邮电费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong14;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong15;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong16;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong17;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong18;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong19;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feiyong20;

    /**
     * 收汇合计(USD)
     */
    //@NotNull(message = "收汇合计(USD)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountset;

    /**
     * 收汇合计(RMB)
     */
    //@NotNull(message = "收汇合计(RMB)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountseta;

    /**
     * 可退税额合计
     */
    //@NotNull(message = "可退税额合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountts;

    /**
     * 收入合计
     */
    //@NotNull(message = "收入合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountsr;

    /**
     * 开票金额合计
     */
    //@NotNull(message = "开票金额合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountkp;

    /**
     * 付款金额合计
     */
    //@NotNull(message = "付款金额合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountpay;

    /**
     * 未付款金额
     */
    //@NotNull(message = "未付款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountwpay;

    /**
     * 支出合计
     */
    //@NotNull(message = "支出合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountzc;

    /**
     * 我方收入
     */
    //@NotNull(message = "我方收入不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountlr;

    /**
     * 测算余额
     */
    //@NotNull(message = "测算余额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalamountye;

    /**
     * 协议号
     */
    //@NotBlank(message = "协议号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 部门
     */
    //@NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     * 客户
     */
    //@NotNull(message = "客户不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     * 录入人
     */
    //@NotNull(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmpId;

    /**
     * 录入日期
     */
    //@NotNull(message = "录入日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date InputDate;

    /**
     * 审批状态
     */
    //@NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditstatus;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Status;

    /**
     * 备注
     */
    //@NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String note;

    /**
     * 特殊情况需要计算退税
     */
    //@NotBlank(message = "特殊情况需要计算退税不能为空", groups = { AddGroup.class, EditGroup.class })
    private String othervarchar1;

    /**
     * 预结算
     */
    //@NotBlank(message = "预结算不能为空", groups = { AddGroup.class, EditGroup.class })
    private String othervarchar2;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal1;

    /**
     * 海运费后面相关字段
     */
    //@NotNull(message = "海运费后面相关字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal otherdecimal2;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal3;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal4;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal5;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal6;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal7;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double otherdecimal8;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date otherdatetime1;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date otherdatetime2;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String othertext;

    /**
     * 已交接
     */
    //@NotNull(message = "已交接不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isTakeOver;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date TakeOverDate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long TakeOverMan;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptidIn;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jzflag;

    /**
     * 报关单号
     */
    //@NotBlank(message = "报关单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bgdh;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dzempid;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jsempid;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long teamid;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal commrate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feerate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal usdamount;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal commamount;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String employeeno;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal decamount;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String clientlevel;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag9;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isreturn;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date returndate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long returnman;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ischeck;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date checkdate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long checkman;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String returntype;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cardname;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cardno;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cardbank;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isbad;

    /**
     * $column.columnComment
     */
    //@NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String badtype;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unsetamt;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unpayamt;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal costamt;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal lostamt;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unincome;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isadt;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date adtdate;

    /**
     * $column.columnComment
     */
    //@NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long adtman;

    /**
     * 所属团队
     */

    private String teamtitle;


}
