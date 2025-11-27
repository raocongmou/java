package org.dromara.system.domain.vo;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeJiesuanS;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;


/**
 * 出口结算单视图对象 ie_jiesuan_s
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeJiesuanS.class)
public class IeJiesuanSVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("SID")
    private Long SID;

    /**
     * 结算单号
     */
    @ExcelProperty(value = "结算单号")
    @JsonProperty("jsno")
    private String jsno;

    /**
     * 结算方式
     */
    @ExcelProperty(value = "结算方式")
    @JsonProperty("jstype")
    private String jstype;

    /**
     * 手续费率
     */
    @ExcelProperty(value = "手续费率")
    @JsonProperty("sxfrate")
    private BigDecimal sxfrate;

    /**
     * 我方简称
     */
    @ExcelProperty(value = "我方简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 出口发票号
     */
    @ExcelProperty(value = "出口发票号")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 内部号码
     */
    @ExcelProperty(value = "内部号码")
    @JsonProperty("confirmno")
    private String confirmno;

    /**
     * 价格条款
     */
    @ExcelProperty(value = "价格条款")
    @JsonProperty("dlvterm")
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @ExcelProperty(value = "价格条款港口")
    @JsonProperty("dlvport")
    private String dlvport;

    /**
     * 运抵国/地区
     */
    @ExcelProperty(value = "运抵国/地区")
    @JsonProperty("countrynamee")
    private String countrynamee;

    /**
     * 出口日期
     */
    @ExcelProperty(value = "出口日期")
    @JsonProperty("exportdate")
    private Date exportdate;



    @JsonProperty("exportdateFormat")
    private String exportdateFormat;

    public String getExportdateFormat() {
        return DateUtil.format(this.getExportdate(), "yyyy-MM-dd");
    }

    /**
     * 发票币种
     */
    @ExcelProperty(value = "发票币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * $column.columnComment
     */
    @JsonProperty("totalprice")
    private BigDecimal totalprice;

    /**
     * 结算金额
     */
    @ExcelProperty(value = "结算金额")
    @JsonProperty("totalpricea")
    private BigDecimal totalpricea;

    /**
     * FOB报关金额
     */
    @ExcelProperty(value = "FOB报关金额")
    @JsonProperty("totalpricebg")
    private BigDecimal totalpricebg;

    /**
     * $column.columnComment
     */
    @JsonProperty("totalpricebga")
    private BigDecimal totalpricebga;

    /**
     * 1.海运费
     */
    @ExcelProperty(value = "1.海运费")
    @JsonProperty("feiyong1")
    private BigDecimal feiyong1;

    /**
     * 2.内陆运费
     */
    @ExcelProperty(value = "2.内陆运费")
    @JsonProperty("feiyong2")
    private BigDecimal feiyong2;

    /**
     * 3.保险费
     */
    @ExcelProperty(value = "3.保险费")
    @JsonProperty("feiyong3")
    private BigDecimal feiyong3;

    /**
     * 4.银行费
     */
    @ExcelProperty(value = "4.银行费")
    @JsonProperty("feiyong4")
    private BigDecimal feiyong4;

    /**
     * 5.邮寄费
     */
    @ExcelProperty(value = "5.邮寄费")
    @JsonProperty("feiyong5")
    private BigDecimal feiyong5;

    /**
     * 6.L/C通知费
     */
    @ExcelProperty(value = "6.L/C通知费")
    @JsonProperty("feiyong6")
    private BigDecimal feiyong6;

    /**
     * 7.FORM A OR C.O.
     */
    @ExcelProperty(value = "7.FORM A OR C.O.")
    @JsonProperty("feiyong7")
    private BigDecimal feiyong7;

    /**
     * 8.商检费
     */
    @ExcelProperty(value = "8.商检费")
    @JsonProperty("feiyong8")
    private BigDecimal feiyong8;

    /**
     * 9.现金交入
     */
    @ExcelProperty(value = "9.现金交入")
    @JsonProperty("feiyong9")
    private BigDecimal feiyong9;

    /**
     * 10.现金取出
     */
    @ExcelProperty(value = "10.现金取出")
    @JsonProperty("feiyong10")
    private BigDecimal feiyong10;

    /**
     * 11.费用
     */
    @ExcelProperty(value = "11.费用")
    @JsonProperty("feiyong11")
    private BigDecimal feiyong11;

    /**
     * 12.退税息
     */
    @ExcelProperty(value = "12.退税息")
    @JsonProperty("feiyong12")
    private BigDecimal feiyong12;

    /**
     * 13.办公费：1‰
     */
    @ExcelProperty(value = "13.办公费：1‰")
    @JsonProperty("feiyong13")
    private BigDecimal feiyong13;

    /**
     * 14.邮电费
     */
    @ExcelProperty(value = "14.邮电费")
    @JsonProperty("feiyong14")
    private BigDecimal feiyong14;

    /**
     * 15.印花税、水利基金：1.5‰
     */
    @ExcelProperty(value = "15.印花税、水利基金：1.5‰")
    @JsonProperty("feiyong15")
    private BigDecimal feiyong15;

    /**
     * 16.客户佣金
     */
    @ExcelProperty(value = "16.客户佣金")
    @JsonProperty("feiyong16")
    private BigDecimal feiyong16;

    /**
     * 17.市局积累、管理费：3‰
     */
    @ExcelProperty(value = "17.市局积累、管理费：3‰")
    @JsonProperty("feiyong17")
    private BigDecimal feiyong17;

    /**
     * 18.集装箱码头包干费
     */
    @ExcelProperty(value = "18.集装箱码头包干费")
    @JsonProperty("feiyong18")
    private BigDecimal feiyong18;

    /**
     * 19.其他
     */
    @ExcelProperty(value = "19.其他")
    @JsonProperty("feiyong19")
    private BigDecimal feiyong19;

    /**
     * 20.其他费用
     */
    @ExcelProperty(value = "20.其他费用")
    @JsonProperty("feiyong20")
    private BigDecimal feiyong20;

    /**
     * 收汇合计(USD)
     */
    @ExcelProperty(value = "收汇合计(USD)")
    @JsonProperty("totalamountset")
    private BigDecimal totalamountset;

    /**
     * 收汇合计(RMB)
     */
    @ExcelProperty(value = "收汇合计(RMB)")
    @JsonProperty("totalamountseta")
    private BigDecimal totalamountseta;

    /**
     * 可退税额合计
     */
    @ExcelProperty(value = "可退税额合计")
    @JsonProperty("totalamountts")
    private BigDecimal totalamountts;

    /**
     * 收入合计
     */
    @ExcelProperty(value = "收入合计")
    @JsonProperty("totalamountsr")
    private BigDecimal totalamountsr;

    /**
     * 开票金额合计
     */
    @ExcelProperty(value = "开票金额合计")
    @JsonProperty("totalamountkp")
    private BigDecimal totalamountkp;

    /**
     * 付款金额合计
     */
    @ExcelProperty(value = "付款金额合计")
    @JsonProperty("totalamountpay")
    private BigDecimal totalamountpay;

    /**
     * 未付款金额
     */
    @ExcelProperty(value = "未付款金额")
    @JsonProperty("totalamountwpay")
    private BigDecimal totalamountwpay;

    /**
     * 支出合计
     */
    @ExcelProperty(value = "支出合计")
    @JsonProperty("totalamountzc")
    private BigDecimal totalamountzc;

    /**
     * 我方收入
     */
    @ExcelProperty(value = "我方收入")
    @JsonProperty("totalamountlr")
    private BigDecimal totalamountlr;

    /**
     * 测算余额
     */
    @ExcelProperty(value = "测算余额")
    @JsonProperty("totalamountye")
    private BigDecimal totalamountye;

    /**
     * 协议号
     */
    @ExcelProperty(value = "协议号")
    @JsonProperty("protocolno")
    private String protocolno;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     * 客户
     */
    @ExcelProperty(value = "客户")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("EmpId")
    private Long EmpId;

    /**
     * 录入日期
     */
    @ExcelProperty(value = "录入日期")
    @JsonProperty("InputDate")
    private Date InputDate;



    @JsonProperty("InputDateFormat")
    private String InputDateFormat;

    public String getInputDateFormat() {

        return DateUtil.format(this.getInputDate(), "yyyy-MM-dd");
    }


    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 退税标识
     */
    @JsonProperty("Status")
    private String Status;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("note")
    private String note;

    /**
     * 特殊情况需要计算退税
     */
    @ExcelProperty(value = "特殊情况需要计算退税")
    @JsonProperty("othervarchar1")
    private String othervarchar1;

    /**
     * 预结算
     */
    @ExcelProperty(value = "预结算")
    @JsonProperty("othervarchar2")
    private String othervarchar2;

    /**
     * $column.columnComment
     */
    @JsonProperty("otherdecimal1")
    private Long otherdecimal1;

    /**
     * 海运费后面相关字段
     */
    @ExcelProperty(value = "海运费后面相关字段")
    @JsonProperty("otherdecimal2")
    private Double otherdecimal2;

    /**
     * $column.columnComment
     */
    @JsonProperty("otherdecimal3")
    private Double otherdecimal3;

    /**
     * 已退税额
     */
    @ExcelProperty(value = "已退税额")
    @JsonProperty("otherdecimal4")
    private Double otherdecimal4;

    /**
     * $column.columnComment
     */
    @JsonProperty("otherdecimal5")
    private Double otherdecimal5;

    /**
     * $column.columnComment
     */
    @JsonProperty("otherdecimal6")
    private Double otherdecimal6;

    /**
     * $column.columnComment
     */
    @JsonProperty("otherdecimal7")
    private Double otherdecimal7;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("otherdecimal8")
    private Double otherdecimal8;

    /**
     * $column.columnComment
     */
    @JsonProperty("otherdatetime1")
    private Date otherdatetime1;

    /**
     * 退单日期
     */
    @ExcelProperty(value = "退单日期")
    @JsonProperty("otherdatetime2")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date otherdatetime2;

    /**
     * $column.columnComment
     */
    @JsonProperty("othertext")
    private String othertext;

    /**
     * 已交接
     */
    @ExcelProperty(value = "已交接")
    @JsonProperty("isTakeOver")
    private String isTakeOver;

    /**
     * $column.columnComment
     */
    @JsonProperty("TakeOverDate")
    private Date TakeOverDate;

    /**
     * $column.columnComment
     */
    @JsonProperty("TakeOverMan")
    private Long TakeOverMan;

    /**
     * $column.columnComment
     */
    @JsonProperty("deptidIn")
    private Long deptidIn;

    /**
     * $column.columnComment
     */
    @JsonProperty("jzflag")
    private Long jzflag;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("bgdh")
    private String bgdh;

    /**
     * $column.columnComment
     */
    @JsonProperty("dzempid")
    private Long dzempid;

    /**
     * $column.columnComment
     */
    @JsonProperty("jsempid")
    private Long jsempid;

    /**
     * 所属团队
     */
    @ExcelProperty(value = "所属团队")
    @JsonProperty("teamid")
    private Long teamid;

    /**
     * 佣金率
     */
    @ExcelProperty(value = "佣金率")
    @JsonProperty("commrate")
    private BigDecimal commrate;

    /**
     * 实收费率
     */
    @ExcelProperty(value = "实收费率")
    @JsonProperty("feerate")
    private BigDecimal feerate;

    /**
     * 美元金额
     */
    @ExcelProperty(value = "美元金额")
    @JsonProperty("usdamount")
    private BigDecimal usdamount;

    /**
     * 返还
     */
    @ExcelProperty(value = "返还")
    @JsonProperty("commamount")
    private BigDecimal commamount;


    /**
     * $column.columnComment
     */
    @JsonProperty("decamount")
    private BigDecimal decamount;

    /**
     * 委托方级别
     */
    @ExcelProperty(value = "委托方级别")
    @JsonProperty("clientlevel")
    private String clientlevel;

    /**
     * $column.columnComment
     */
    @JsonProperty("flag9")
    private Long flag9;

    /**
     * $column.columnComment
     */
    @JsonProperty("isreturn")
    private Long isreturn;

    /**
     * $column.columnComment
     */
    @JsonProperty("returndate")
    private Date returndate;

    /**
     * $column.columnComment
     */
    @JsonProperty("returnman")
    private Long returnman;

    /**
     * $column.columnComment
     */
    @JsonProperty("ischeck")
    private Long ischeck;

    /**
     * $column.columnComment
     */
    @JsonProperty("checkdate")
    private Date checkdate;

    /**
     * $column.columnComment
     */
    @JsonProperty("checkman")
    private Long checkman;

    /**
     * $column.columnComment
     */
    @JsonProperty("returntype")
    private String returntype;

    /**
     * $column.columnComment
     */
    @JsonProperty("cardname")
    private String cardname;

    /**
     * $column.columnComment
     */
    @JsonProperty("cardno")
    private String cardno;

    /**
     * $column.columnComment
     */
    @JsonProperty("cardbank")
    private String cardbank;

    /**
     * $column.columnComment
     */
    @JsonProperty("isbad")
    private Long isbad;


    /**
     * $column.columnComment
     */
    @JsonProperty("badtype")
    private List<String> badtypearr;

    public List<String> getBadtypearr() {
        if (ObjectUtil.isNotEmpty(badtype)) {
            List<String> split = StrUtil.split(badtype, ",");
            return split;
        }
        return List.of();
    }


    @TableField("badtype")
    @JsonProperty("badtypeo")
    private String badtype;

    /**
     * $column.columnComment
     */
    @JsonProperty("unsetamt")
    private BigDecimal unsetamt;

    /**
     * $column.columnComment
     */
    @JsonProperty("unpayamt")
    private BigDecimal unpayamt;

    /**
     * $column.columnComment
     */
    @JsonProperty("costamt")
    private BigDecimal costamt;

    /**
     * $column.columnComment
     */
    @JsonProperty("lostamt")
    private BigDecimal lostamt;

    /**
     * $column.columnComment
     */
    @JsonProperty("unincome")
    private BigDecimal unincome;

    /**
     * $column.columnComment
     */
    @JsonProperty("isadt")
    private Long isadt;

    /**
     * $column.columnComment
     */
    @JsonProperty("adtdate")
    private Date adtdate;

    /**
     * $column.columnComment
     */
    @JsonProperty("adtman")
    private Long adtman;

    @JsonProperty("auditstatusTitle")
    private String auditstatusTitle;
    @JsonProperty("deptname")
    private String deptname;
    @JsonProperty("EmployeeName")
    private String EmployeeName;
    @JsonProperty("employeeno")
    private String employeeno;
    @JsonProperty("EMPName")
    private String EMPName;
    @JsonProperty("teamtitle")
    private String teamtitle;
    // 换汇成本
    @JsonProperty("huanhuicb")
    private Double huanhuicb;
    // 退税状态
    @JsonProperty("tsStatus")
    private Double tsStatus;


    // 客户
    @JsonProperty("CoNameE")
    private String CoNameE;

    // 贸易国
    @JsonProperty("CountryNameC")
    private String CountryNameC;

    //单证员名
    @JsonProperty("dzempname")
    private String dzempname;
    //结算员名
    @JsonProperty("jsempname")
    private String jsempname;
    //计算换汇成本的汇率
    @JsonProperty("usdrate")
    private Double usdrate;



    //费用合计
    @JsonProperty("totalDueSum")
    private Double totalDueSum;
    //退单日期
    @JsonProperty("tddate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date tddate;
    @JsonProperty("DiscCommC")
    private String DiscCommC;

}
