package org.dromara.system.domain.vo;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.format.FastDateFormat;
import cn.hutool.core.lang.Console;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.system.domain.VIeInvoices;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.Locale;


/**
 * 出口单证制作视图对象 IE_INVOICES
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = VIeInvoices.class)
public class VIeInvoicesVo extends IeInvoicesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @ExcelProperty(value = "行号", index = 1)
    private Integer rowNumber;

    /**
     *
     */

    @ExcelProperty(value = "执行状态", index = 3)
    private String statustitle;

    /**
     *
     */
    private String invoicetypename;

    /**
     *
     */
    @ExcelProperty(value ="审批状态", index = 2)
    private String auditstatustitle;

    /**
     *
     */
    private String deptname;

    /**
     *
     */
    @JsonProperty("EmployeeName")
    private String EmployeeName;
    /**
     *
     */
    private String employeeno;


    /**
     *
     */
    @JsonProperty("EMPName")
    private String EMPName;

    /**
     *
     */
    private String convertInvoicedate;

    /**
     *
     */
    private String convertJhdate1;

    /**
     *
     */
    private String convertLatshipdate;

    /**
     *
     */
    private String convertExpdate;

    /**
     *
     */
    private String convertIssuedate;


    private String personid;

    private String teamtitle;
    private String agentname;


    private String docstatus;
    @JsonProperty("ExportDate")
    private Date ExportDate;

    @JsonProperty("RefranceNo")
    private String RefranceNo;

    private String empid1name;
    private Integer empid1;

    private String invoicedateTextCn;

    private String ispending;
    @JsonProperty("finTakeOverManName")
    private String finTakeOverManName;
    @JsonProperty("invTakeOverManName")
    private String invTakeOverManName;

    public String getInvoicedateTextCn() {
        String f = DateUtil.format(this.getInvoiceDate(), "yyyy年MM月dd日");
        return f;
    }

    /**
     * 英文日期
     */
    private String convertInvoicedateEng;

    public void setConvertInvoicedateEng(String convertInvoicedateEng) {
        this.convertInvoicedateEng = FastDateFormat.getInstance("MMM.dd, yyyy", Locale.US).format(this.getInvoiceDate());
    }

    private String latShipDateEng;

    public String getLatShipDateEng() {
        FastDateFormat format = FastDateFormat.getInstance("MMM.dd, yyyy", Locale.US);
        return format.format(this.getLatShipDate());
    }


    public String getConvertInvoicedateEng() {
        FastDateFormat format = FastDateFormat.getInstance("MMM.dd, yyyy", Locale.US);
        return format.format(this.getInvoiceDate());
    }
    /**
     * 合同日期，Invoicedate字段往前减45天
     */
    private String hetongdateEng;
    public String getHetongdateEng() {
        if (this.getInvoiceDate() == null) {
            return "";
        }
        Date date = DateUtil.offsetDay(this.getInvoiceDate(), -45);
        FastDateFormat format = FastDateFormat.getInstance("MMM.dd, yyyy", Locale.US);
        return format.format(date);
    }





}
