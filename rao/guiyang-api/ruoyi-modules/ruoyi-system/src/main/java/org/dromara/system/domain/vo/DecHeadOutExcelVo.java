package org.dromara.system.domain.vo;

import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.util.Date;

/**
 * 出口报关单导出
 */
@Data
@ExcelIgnoreUnannotated
public class DecHeadOutExcelVo {
    /**
     * 匹配
     */
    @ExcelProperty(value = "匹配", index = 0, converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "matchflag")
    private String matchflag;
    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称", index = 1)
    private String tradeShortName;
    /**
     * 出口发票号
     */
    @ExcelProperty(value = "出口发票号", index = 2)
    private String invoiceno;
    /**
     * 部门
     */
    @ExcelProperty(value = "部门", index = 3)
    private String deptName;
    /**
     * 合作方
     */
    @ExcelProperty(value = "合作方", index = 4)
    private String employeeName;
    /**
     * 单证员
     */
    @ExcelProperty(value = "单证员", index = 5)
    private String empName;
    /**
     * 确认
     */
    @ExcelProperty(value = "确认", index = 6, converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "dec_confirm")
    private String confirm;
    /**
     * 确认人
     */
    @ExcelProperty(value = "确认人", index = 7)
    private String confirmName;

    /**
     * 确认日期
     */
    //@ExcelProperty(value = "确认日期", index = 9)
    private Date confirmdate;
    /**
     * 确认日期
     */
    @ExcelProperty(value = "确认日期", index = 8)
    private String confirmdateStr;

    public String getConfirmdateStr() {
        return DateUtil.format(getConfirmdate(), "yyyy-MM-dd");
    }

    /**
     * 预录入单单证已交接
     */
    //@ExcelProperty(value = "预录入单单证已交接", index = 10)
    private String isInvTakeOver;
    /**
     * 预录入单单证已交接
     */
    @ExcelProperty(value = "预录入单单证已交接", index = 9)
    private String isInvTakeOverc;

    public String getIsInvTakeOverc() {
        return "1".equals(getIsInvTakeOver()) ? "☑" : "□";
    }

    /**
     * 预录入单单证交接日期
     */
    @ExcelProperty(value = "预录入单单证交接日期", index = 10)
    private String InvTakeOverDate;
    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号", index = 11)
    private String entryId;
    /**
     * 状态
     */
    @ExcelProperty(value = "状态", index = 12)
    private String docstatusName;
    /**
     * 合同协议号
     */
    @ExcelProperty(value = "合同协议号", index = 13)
    private String contrNo;
    /**
     * 监管方式
     */
    @ExcelProperty(value = "监管方式", index = 14)
    private String tradeModeName;
    /**
     * 申报日期
     */
    //@ExcelProperty(value = "申报日期", index = 16)
    private Date ddate;
    /**
     * 申报日期
     */
    @ExcelProperty(value = "申报日期", index = 15)
    private String ddateStr;

    public String getDdateStr() {
        return DateUtil.format(getDdate(), "yyyy-MM-dd");
    }

    /**
     * 出口日期
     */
    //@ExcelProperty(value = "出口日期", index = 17)
    private Date iEDate;
    /**
     * 出口日期
     */
    @ExcelProperty(value = "出口日期", index = 16)
    private String iEDateStr;

    public String getIEDateStr() {
        return DateUtil.format(getIEDate(), "yyyy-MM-dd");
    }

    /**
     * 出口口岸
     */
    @ExcelProperty(value = "出口口岸", index = 17)
    private String iEPortName;
    /**
     * 提单号
     */
    @ExcelProperty(value = "提单号", index = 18)
    private String billNo;
    /**
     * 运抵国
     */
    @ExcelProperty(value = "运抵国", index = 19)
    private String tradeCountryName;
    /**
     * 指运港
     */
    @ExcelProperty(value = "指运港", index = 20)
    private String distinatePortName;
    /**
     * 币种
     */
    @ExcelProperty(value = "币种", index = 21)
    private String currency;
    /**
     * 金额
     */
    @ExcelProperty(value = "金额", index = 22)
    private String amount;
    /**
     * 集装箱
     */
    @ExcelProperty(value = "集装箱", index = 23)
    private String containers;
    /**
     * 商品
     */
    @ExcelProperty(value = "商品", index = 24)
    private String spname;
    /**
     * 统一编号
     */
    @ExcelProperty(value = "统一编号", index = 25)
    private String seqNo;
}
