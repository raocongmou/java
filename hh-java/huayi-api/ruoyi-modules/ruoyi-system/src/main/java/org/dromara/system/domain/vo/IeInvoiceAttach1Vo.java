package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeInvoiceAttach1;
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
 * 单证单据打印视图对象 ie_invoice_attach1
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoiceAttach1.class)
public class IeInvoiceAttach1Vo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("attchid")
    private Long attchid;

    /**
     * 出口单证号
     */
    @ExcelProperty(value = "出口单证号")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 单据类型
     */
    @ExcelProperty(value = "单据类型")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 份数
     */
    @ExcelProperty(value = "份数")
    @JsonProperty("refdocno")
    private String refdocno;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("docdate")
    private Date docdate;

    /**
     * 附加内容
     */
    @ExcelProperty(value = "附加内容")
    @JsonProperty("ObjText")
    private String ObjText;

    /**
     * 题头
     */
    @ExcelProperty(value = "题头")
    @JsonProperty("TitleName")
    private String TitleName;

    @JsonProperty("ObjNameC")
    private String ObjNameC;


}
