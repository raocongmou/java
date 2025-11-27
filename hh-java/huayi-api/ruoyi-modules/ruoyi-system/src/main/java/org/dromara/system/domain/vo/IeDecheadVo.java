package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeDechead;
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
 * 进出口报关单视图对象 ie_dechead
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeDechead.class)
public class IeDecheadVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("entry_id")
    private String entryId;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("consno")
    private String consno;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("consName")
    private String consName;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("protocolno")
    private String protocolno;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 单证员
     */
    @ExcelProperty(value = "单证员")
    @JsonProperty("empid")
    private Long empid;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("invid")
    private Long invid;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    @JsonProperty("docstatus")
    private String docstatus;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("note_s")
    private String noteS;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("invoicedate")
    private Date invoicedate;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("sealno")
    private String sealno;

    /**
     * 匹配
     */
    @ExcelProperty(value = "匹配")
    @JsonProperty("matchflag")
    private Long matchflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("matchdate")
    private Date matchdate;

    /**
     * 确认
     */
    @ExcelProperty(value = "确认")
    @JsonProperty("confirm")
    private Long confirm;

    /**
     * 确认人
     */
    @ExcelProperty(value = "确认人")
    @JsonProperty("confirmid")
    private Long confirmid;

    /**
     * 确认日期
     */
    @ExcelProperty(value = "确认日期")
    @JsonProperty("confirmdate")
    private Date confirmdate;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("relaseid")
    private Long relaseid;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("relasedate")
    private Date relasedate;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("statusflag")
    private Long statusflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("hxflag")
    private Long hxflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("rzflag")
    private Long rzflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("taxflag")
    private Long taxflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("sbflag")
    private Long sbflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("crdate")
    private Date crdate;


}
