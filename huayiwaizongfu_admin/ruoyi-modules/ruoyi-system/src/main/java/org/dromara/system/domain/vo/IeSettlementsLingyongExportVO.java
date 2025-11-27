package org.dromara.system.domain.vo;


import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;
import org.dromara.common.core.utils.StringUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

@Data
public class IeSettlementsLingyongExportVO {

    @ExcelProperty(value = "确认")
    private String flagChar;

    @ExcelProperty(value = "收汇单号")
    private String settlementno;

    @DateTimeFormat("yyyy/MM/dd")
    @ExcelProperty(value = "结汇日期")
    private Date settlementdate;

    @ExcelProperty(value = "付款公司")
    private String cmpid;

    @ExcelProperty(value = "国别")
    private String countryname;

    @ExcelProperty(value = "发票号")
    private String invoiceno;

    @ExcelProperty(value = "公司简称")
    private String conamejc;

    @ExcelProperty(value = "业务员编码")
    private String employeeno;

    @ExcelProperty(value = "水单币别")
    private String currencycode;

    @ExcelProperty(value = "折RMB汇率")
    private String exchangerate;

    @ExcelProperty(value = "发票入帐金额(原币)")
    private String totalmoney;

    @ExcelProperty(value = "折RMB金额")
    private String enteraccountmoney;

    @ExcelProperty(value = "折USD汇率")
    private String exchangeratestat;

    @ExcelProperty(value = "折USD金额")
    private String enteraccountmoneyUsd;

    @ExcelProperty(value = "结汇银行")
    private String settlementbank;

    @ExcelProperty(value = "银行账号")
    private String accountno;

    @ExcelProperty(value = "业务员")
    private String employeename;

    @ExcelProperty(value = "部门")
    private String deptName;

    @ExcelProperty(value = "团队")
    private String teamid;

    @ExcelProperty(value = "录入人")
    private String inputerName;

    @ExcelProperty(value = "领用录入人部门")
    private String inputerDeptName;

    @ExcelProperty(value = "涉敏")
    private String flag1;

    @ExcelProperty(value = "涉敏事项")
    private String senmatter;

    @ExcelProperty(value = "涉敏说明")
    private String sencomment;

    @ExcelProperty(value = "应收账款科目")
    private String yszkkm;

    @ExcelProperty(value = "银行存款科目")
    private String yhckkm;

    // public String getExchangerate() {
    //     if (StringUtils.isEmpty(exchangerate)) {
    //         return null;
    //     }
    //     return new BigDecimal(exchangerate).stripTrailingZeros().toPlainString();
    // }


}
