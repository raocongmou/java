package org.dromara.system.domain.excelvo;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 新往来账导出
 */
@Data
@ExcelIgnoreUnannotated
public class XinwlzExcelVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;



    @ExcelProperty(value = "结算状态", index = 0,converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "iscs")
    private String iscs;

    @ExcelProperty(value = "日期", index = 1)
    @DateTimeFormat("yyyy/MM/dd")
    private Date wldate;

    @ExcelProperty(value = "往来单位", index = 2)
    private String wlconame;

    @ExcelProperty(value = "编码", index = 3)
    private String wlno;

    @ExcelProperty(value = "出口发票", index = 4)
    private String invoiceno;

    @ExcelProperty(value = "项目", index = 5)
    private String wlname;

    @ExcelProperty(value = "收入币种", index = 6)
    private String srcurrencycode;

    @ExcelProperty(value = "收入金额", index = 7)
    private Double sramount;

//    @ExcelProperty(value = "收入金额", index = 7)
    private String sramountc;

    public String getSramountc() {
        if(ObjectUtil.isNotEmpty(getSramount())){
            return NumberUtil.decimalFormat(",###.00", Convert.toDouble(getSramount(),0.0));
        }else{
            return "";
        }

    }


    @ExcelProperty(value = "收入汇率", index = 8)
    private String srexchangerate;

    @ExcelProperty(value = "收入金额(RMB)", index = 9)
    private Double sramountrmb;
//    @ExcelProperty(value = "收入金额(RMB)", index = 9)
    private String sramountrmbc;
    public String getSramountrmbc() {
        Double aDouble = Convert.toDouble(getSramountrmb(), 0.0);
        if(aDouble != 0.0){
            return NumberUtil.decimalFormat(",###.00",aDouble);
        }else{
            return "";
        }
    }

    @ExcelProperty(value = "支出金额(RMB)", index = 10)
    private Double zcamountrmb;

    private String zcamountrmbc;
    public String getZcamountrmbc() {
        Double aDouble = Convert.toDouble(getZcamountrmb(), 0.0);
        if(aDouble != 0.0){
            return NumberUtil.decimalFormat(",###.00",aDouble);
        }else{
            return "";
        }
    }

    @ExcelProperty(value = "余额", index = 11)
    private Double yue;

    private String yuec;
    public String getYuec() {
        Double aDouble = Convert.toDouble(getYue(), 0.0);
        if(aDouble != 0.0){
            return NumberUtil.decimalFormat(",###.00",aDouble);
        }else{
            return "";
        }
    }

    @ExcelProperty(value = "摘要", index = 12)
    private String note;

    @ExcelProperty(value = "国别", index = 13)
    private String countryname;



}
