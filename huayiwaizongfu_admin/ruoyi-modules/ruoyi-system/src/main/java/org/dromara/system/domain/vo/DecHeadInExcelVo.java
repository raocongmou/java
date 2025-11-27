package org.dromara.system.domain.vo;

import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 出口报关单导出
 */
@Data
@ExcelIgnoreUnannotated
public class DecHeadInExcelVo {
    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称", index = 0)
    private String tradeShortName;
    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号", index = 1)
    private String entryId;
    /**
     * 状态
     */
    @ExcelProperty(value = "状态", index = 2)
    private String docstatusName;
    /**
     * 单证员
     */
    @ExcelProperty(value = "单证员", index = 3)
    private String empName;
    /**
     * 合同协议号
     */
    @ExcelProperty(value = "合同协议号", index = 4)
    private String contrNo;
    /**
     * 监管方式
     */
    @ExcelProperty(value = "监管方式", index = 5)
    private String tradeModeName;
    /**
     * 申报日期
     */
    //@ExcelProperty(value = "申报日期", index = 16)
    private Date ddate;
    /**
     * 申报日期
     */
    @ExcelProperty(value = "申报日期", index = 6)
    private String ddateStr;

    public String getDdateStr() {
        return DateUtil.format(getDdate(), "yyyy-MM-dd");
    }

    /**
     * 进口日期
     */
    //@ExcelProperty(value = "进口日期", index = 17)
    private Date iEDate;
    /**
     * 进口日期
     */
    @ExcelProperty(value = "进口日期", index = 7)
    private String iEDateStr;

    public String getIEDateStr() {
        return DateUtil.format(getIEDate(), "yyyy-MM-dd");
    }

    /**
     * 进口关别
     */
    @ExcelProperty(value = "进口关别", index = 8)
    private String iEPortName;
    /**
     * 提单号
     */
    @ExcelProperty(value = "提单号", index = 9)
    private String billNo;
    /**
     * 启运国
     */
    @ExcelProperty(value = "启运国", index = 10)
    private String tradeCountryName;
    /**
     * 经停港
     */
    @ExcelProperty(value = "经停港", index = 11)
    private String distinatePortName;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种", index = 12)
    private String currency;
    /**
     * 金额
     */
    @ExcelProperty(value = "金额", index = 13)
    private String amount;
    /**
     * 集装箱
     */
    @ExcelProperty(value = "集装箱", index = 14)
    private String containers;
    /**
     * 商品
     */
    @ExcelProperty(value = "商品", index = 15)
    private String spname;
    /**
     * 统一编号
     */
    @ExcelProperty(value = "统一编号", index = 16)
    private String seqNo;
}
