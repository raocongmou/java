package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywCriditletter;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 信用证资料视图对象 hhyw_criditletter
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywCriditletter.class)
public class HhywCriditletterVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信用证金额
     */
    @ExcelProperty(value = "信用证金额")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * 申请日期
     */
    @ExcelProperty(value = "申请日期")
    @JsonProperty("issuedate")
    private Date issuedate;

    /**
     * 信用证有效日期
     */
    @ExcelProperty(value = "信用证有效日期")
    @JsonProperty("expireddate")
    private Date expireddate;

    /**
     * 信用证天数
     */
    @ExcelProperty(value = "信用证天数")
    @JsonProperty("paydaysdesc")
    private String paydaysdesc;

    /**
     * 开证银行
     */
    @ExcelProperty(value = "开证银行")
    @JsonProperty("appbank")
    private String appbank;

    /**
     * 申请人账号
     */
    @ExcelProperty(value = "申请人账号")
    @JsonProperty("amountno")
    private String amountno;

    /**
     * 通知银行
     */
    @ExcelProperty(value = "通知银行")
    @JsonProperty("advisingbank")
    private String advisingbank;

    /**
     * 议付银行
     */
    @ExcelProperty(value = "议付银行")
    @JsonProperty("negobank")
    private String negobank;

    /**
     * 信用证号
     */
    @ExcelProperty(value = "信用证号")
    @JsonProperty("creditno")
    private String creditno;

    /**
     * 开证日期
     */
    @ExcelProperty(value = "开证日期")
    @JsonProperty("criditdate")
    private Date criditdate;

    /**
     * 执行状态
     */
    @ExcelProperty(value = "执行状态")
    @JsonProperty("status")
    private String status;

    /**
     * 商品有关描述
     */
    @ExcelProperty(value = "商品有关描述")
    @JsonProperty("apptext")
    private String apptext;

    /**
     * 所需单据描述
     */
    @ExcelProperty(value = "所需单据描述")
    @JsonProperty("apptext1")
    private String apptext1;

    /**
     * 信用证其他描述
     */
    @ExcelProperty(value = "信用证其他描述")
    @JsonProperty("criditdesc")
    private String criditdesc;

    /**
     * 主表记录ID
     */
    @ExcelProperty(value = "主表记录ID")
    @JsonProperty("impnoticsid")
    private Long impnoticsid;

    /**
     * 开证银行代码
     */
    @ExcelProperty(value = "开证银行代码")
    @JsonProperty("bankcode")
    private String bankcode;

    private Long pkid;

    /** 运输方式*/
    private String shipvia;
    /** 进口口岸*/
    private String exptport;
    /** 进口定单ID*/
    private Long impordersid;
}
