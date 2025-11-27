package org.dromara.system.domain.excelvo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.util.Date;

@ExcelIgnoreUnannotated
@Data
public class IePurchaseordersExcelVo {
    /**
     * 执行状态
     */
    @ExcelProperty(value = "执行状态",index = 0,converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "p_o_status")
    @JsonProperty(value = "POStatus")
    private String POStatus;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态",index = 1,converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "audit_status")
    @JsonProperty(value = "auditStatus")
    private String auditStatus;


    /**
     * 采购合同号
     */
    @JsonProperty(value = "PONo")
    @ExcelProperty(value = "采购合同号",index = 2)
    private String PONo;

    /**
     * 出口发票号
     */
    @JsonProperty(value = "OrderNo")
    @ExcelProperty(value = "出口发票号",index = 3)
    private String OrderNo;

    /**
     * 报关美金
     */
    @JsonProperty(value = "totalbgusdamt")
    @ExcelProperty(value = "报关美金",index =4)
    private String totalbgusdamt;

    /**
     * 协议号
     */
    @JsonProperty(value = "ProtocolNo")
    @ExcelProperty(value = "协议号",index = 5)
    private String protocolno;

    /**
     * 供货商简称
     */
    @JsonProperty(value = "VendorName")
    @ExcelProperty(value = "供货商简称",index = 6)
    private String VendorName;

    /**
     * 公司简称
     */
    @JsonProperty(value = "Conamejc")
    @ExcelProperty(value = "公司简称",index = 7)
    private String conamejc;


    /**
     * 要求开票日期
     */
    @JsonProperty(value = "YQSPDate")
    @ExcelProperty(value = "要求开票日期",index = 8)
    @DateTimeFormat("yyyy/MM/dd")
    private Date yqspdate;

    /**
     * 付款方式
     */
    @JsonProperty(value = "PayTerm")
    @ExcelProperty(value = "付款方式",index = 9)
    private String PayTerm;

    /**
     * 币种
     */
    @JsonProperty(value = "CurrencyCode")
    @ExcelProperty(value = "币种", index = 10)
    private String CurrencyCode;

    /**
     * 制作日期
     */
    @ExcelProperty(value = "制作日期",index = 11)
    @JsonProperty(value = "PODate")
    @DateTimeFormat("yyyy/MM/dd")
    private Date PODate;

    /**
     * 出口日期
     */
    @ExcelProperty(value = "出口日期",index = 12)
    @JsonProperty(value = "MSD")
    @DateTimeFormat("yyyy/MM/dd")
    private Date MSD;

    /**
     * 部门名字
     */
    @ExcelProperty(value = "部门名字",index = 13)
    @JsonProperty(value = "deptname")
    private String deptname;


    /**
     * 合作方
     */
    @ExcelProperty(value = "合作方",index = 14)
    @JsonProperty(value = "EmployeeName")
    private String EmployeeName;


    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人",index = 15)
    @JsonProperty(value = "empname")
    private String empname;
}
