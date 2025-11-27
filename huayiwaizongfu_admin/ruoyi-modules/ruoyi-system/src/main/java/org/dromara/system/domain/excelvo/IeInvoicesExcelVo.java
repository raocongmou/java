package org.dromara.system.domain.excelvo;


import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 单据导出的vo对象
 */
@Data
@ExcelIgnoreUnannotated
public class IeInvoicesExcelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "行号", index = 0)
    private Integer rowNumber;

    @ExcelProperty(value = "审批状态", index = 1)
    private String auditstatustitle;

//    @ExcelProperty(value = "审批状态1", index = 38,converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "auditstatu")
//    private String AUDITSTATU;

    @ExcelProperty(value = "执行状态", index = 2)
    private String statustitle;

//    @ExcelProperty(value = "执行状态1", index = 39,converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "statuscomm")
//    private String STATUS;

    @ExcelProperty(value = "发票号", index = 3)
    private String InvoiceNo;

    @ExcelProperty(value = "贸易方式", index = 4)
    private String controlb;


    @TableField("RefNoTitle2")
    private String RefNoTitle2;



    @ExcelProperty(value = "自理报关", index = 5)
    private String RefNoTitle2show;
    public String getRefNoTitle2show() {
        return "Y".equals(getRefNoTitle2()) ? "是" : "否";
    }




    @TableField("CMMSNSIGN2")
    private String CMMSNSIGN2;



    @ExcelProperty(value = "新上行", index = 6)
    private String CMMSNSIGN2show;

    public String getCMMSNSIGN2show() {
        if ("Y".equals(getCMMSNSIGN2())){
            return "是";
        } else if ("N".equals(getCMMSNSIGN2())) {
            return "否";
        } else if("A".equals(getCMMSNSIGN2())) {
            return "激活";
        }
        return "";
    }


    @ExcelProperty(value = "付款方式", index = 7)
    @TableField("PayTerm")
    private String PayTerm;

    @ExcelProperty(value = "申报日期", index = 8)
    @DateTimeFormat("yyyy/MM/dd")
    @TableField("sbdate")
    private Date sbdate;


    @TableField("ExportDate")
    private Date ExportDate;



    @ExcelProperty(value = "出口日期", index = 9)
    private String ExportDatec;

    public String getExportDatec() {
        return DateUtil.format(getExportDate(), "yyyy/MM/dd");
    }



    @ExcelProperty(value = "退单日期", index = 10)
    @TableField("tddate")
    @DateTimeFormat("yyyy/MM/dd")
    private Date tddate;

    @ExcelProperty(value = "预录单单证交接日期", index = 11)
    @TableField("InvTakeOverDate")
    @DateTimeFormat("yyyy/MM/dd")
    private Date InvTakeOverDate;

    @ExcelProperty(value = "公司简称", index = 12)
    private String conamejc;

    @ExcelProperty(value = "客户简称", index = 13)
    @TableField("CoNameE")
    private String CoNameE;

    @ExcelProperty(value = "中文品名", index = 14)
    private String PdtNames;

    @ExcelProperty(value = "商品大类", index = 15)
    private String daleis;

    @ExcelProperty(value = "币种", index = 16)
    @TableField("CurrencyCode")
    private String CurrencyCode;


    @TableField("TotalPrice")
    private BigDecimal TotalPrice;



    @ExcelProperty(value = "发票金额", index = 17)
    private String TotalPriceF;

    public String getTotalPriceF() {
        if (getTotalPrice() == null){
            return "0.00";
        }
        return NumberUtil.decimalFormat(",###.00",getTotalPrice());
    }



    @TableField("TotalPriceA")
    private BigDecimal TotalPriceA;
    @ExcelProperty(value = "美元金额", index = 18)
    private String TotalPriceAF;

    public String getTotalPriceAF() {
        if (getTotalPriceA() == null){
            return "0.00";
        }
        return NumberUtil.decimalFormat(",###.00",getTotalPriceA());
    }



    @ExcelProperty(value = "起运港", index = 19)
    @TableField("PortShiping")
    private String PortShiping;

    @ExcelProperty(value = "运抵国/地区英文", index = 20)
    private String CountryNameE;

    @ExcelProperty(value = "运抵国/地区中文", index = 21)
    private String CountryNameC;

    @ExcelProperty(value = "运抵国所在洲", index = 22)
    private String continentofdestination;

    @ExcelProperty(value = "贸易国英文", index = 23)
    @TableField("DiscComm")
    private String DiscComm;

    @ExcelProperty(value = "贸易国中文", index = 24)
    private String countryoftradecn;

    @ExcelProperty(value = "贸易国所在洲", index = 25)
    private String continentoftrade;

    @ExcelProperty(value = "境内货源地", index = 26)
    private String originCriterions;

    @ExcelProperty(value = "报关单号", index = 27)
    @TableField("RefranceNo")
    private String RefranceNo;

    @TableField("Recamount")
    private BigDecimal Recamount;
    @ExcelProperty(value = "已收汇金额", index = 28)
    private String RecamountF;

    public String getRecamountF() {
        if (getRecamount() == null){
            return "0.00";
        }
        return NumberUtil.decimalFormat(",###.00",getRecamount());
    }




    @TableField("InvoiceDate")
    private Date InvoiceDate;
    @ExcelProperty(value = "制作日期", index = 29)
    private String InvoiceDatec;
    public String getInvoiceDatec() {
        return DateUtil.format(getInvoiceDate(), "yyyy/MM/dd");
    }

    @ExcelProperty(value = "业务员编号", index = 30)
    private String employeeno;

    @ExcelProperty(value = "业务员名称", index = 31)
    private String EmployeeName;

    @ExcelProperty(value = "业务员团队", index = 32)
    private String teamtitle;

    @ExcelProperty(value = "部门", index = 33)
    private String deptname;

    @ExcelProperty(value = "制单人", index = 34)
    private String EMPName;

    @ExcelProperty(value = "结算员", index = 35)
    private String jiesuanname;

    @ExcelProperty(value = "商品记录数", index = 36)
    private Integer goodsrecordcount;


    private BigDecimal totalvolume;

    @ExcelProperty(value = "总体积", index = 37)
    private String totalvolumef;

    public String getTotalvolumef() {
        if (getTotalvolume() == null){
            return "0";
        }
        return NumberUtil.decimalFormat(",###.##",getTotalvolume());
    }


}
