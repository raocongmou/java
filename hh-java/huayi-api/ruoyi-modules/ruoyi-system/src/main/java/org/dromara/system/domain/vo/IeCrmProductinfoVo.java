package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeCrmProductinfo;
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
 * 客户商品视图对象 ie_crm_productinfo
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCrmProductinfo.class)
public class IeCrmProductinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("mid")
    private Long mid;

    /**
     * 客户编号
     */
    @ExcelProperty(value = "客户编号")
    @JsonProperty("custno")
    private String custno;

    /**
     * 商品编号 海关编号
     */
    @ExcelProperty(value = "商品编号 海关编号")
    @JsonProperty("pdtcodeno")
    private String pdtcodeno;

    /**
     * 中文名
     */
    @ExcelProperty(value = "中文名")
    @JsonProperty("pdtnamec")
    private String pdtnamec;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 单价
     */
    @ExcelProperty(value = "单价")
    @JsonProperty("unitprice")
    private BigDecimal unitprice;

    /**
     * 商品大类
     */
    @ExcelProperty(value = "商品大类")
    @JsonProperty("pdtclass")
    private String pdtclass;

    /**
     * 审批标识 1是已审批
     */
    @ExcelProperty(value = "审批标识 1是已审批")
    @JsonProperty("auditflag")
    private String auditflag;

    /**
     * 审批人
     */
    @ExcelProperty(value = "审批人")
    @JsonProperty("auditman")
    private Long auditman;

    /**
     * 审批日期
     */
    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 审批结果
     */
    @ExcelProperty(value = "审批结果")
    @JsonProperty("auditopinion")
    private String auditopinion;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("sbys")
    private String sbys;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("checkflag")
    private String checkflag;
    /**
     * 大类
     */
    @ExcelProperty(value = "大类")
    @JsonProperty("dalei")
    private String dalei;


}
