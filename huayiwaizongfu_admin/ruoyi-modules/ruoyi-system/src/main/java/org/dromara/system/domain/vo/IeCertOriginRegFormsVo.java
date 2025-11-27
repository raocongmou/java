package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeCertOriginRegForms;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 产地登记视图对象 ie_cert_origin_reg_forms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCertOriginRegForms.class)
public class IeCertOriginRegFormsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelIgnore
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 单据号
     */
    @ExcelProperty(value = "单据号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 签发日期
     */
    @ExcelIgnore
    @JsonProperty("signdate")
    private Date signdate;

    @ExcelProperty(value = "签发日期")
    private String signDateStr;

    /**
     * 原产地证号
     */
    @ExcelProperty(value = "原产地证号")
    @JsonProperty("certorino")
    private String certorino;

    /**
     * 证书号
     */
    @ExcelProperty(value = "证书号")
    @JsonProperty("certno")
    private String certno;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 发票号码
     */
    @ExcelProperty(value = "发票号码")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 应付（成本）
     */
    @ExcelProperty(value = "应付")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * 应收（收入）
     */
    @ExcelProperty(value = "应收")
    @JsonProperty("amount2")
    private BigDecimal amount2;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeno")
    private String employeeno;

    @ExcelIgnore
    private Long employeeid;

    /**
     * 单证员
     */
    @ExcelIgnore
    @JsonProperty("empid1")
    private Long empid1;

    /**
     * 制证人
     */
    @ExcelIgnore
    @JsonProperty("printman")
    private Long printman;

    /**
     * 制单人
     */
    @ExcelIgnore
    @JsonProperty("empid")
    private Long empid;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 业务员姓名
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("employeename")
    private String employeename;

    /**
     * 单证员姓名
     */
    @ExcelProperty(value = "单证员")
    @JsonProperty("empname1")
    private String empname1;

    /**
     * 制单人姓名
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empname")
    private String empname;

    /**
     * 制证人姓名
     */
    @ExcelProperty(value = "制证人")
    @JsonProperty("printmanname")
    private String printmanname;
}
