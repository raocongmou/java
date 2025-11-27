package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeWindControls;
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
import java.util.List;


/**
 * 风控单视图对象 ie_windcontrols
 *
 * @author skype
 * @date 2025-03-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeWindControls.class)
public class IeWindControlsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("docid")
    private Long docid;

    /**
     * 风控单号
     */
    @ExcelProperty(value = "风控单号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 单据来源
     */
    @ExcelProperty(value = "单据来源")
    @JsonProperty("sourcetype")
    private String sourcetype;

    /**
     * 发票号
     */
    @ExcelProperty(value = "发票号")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 报关金额
     */
    @ExcelProperty(value = "报关金额")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * 目的国代码
     */
    @ExcelProperty(value = "目的国代码")
    @JsonProperty("countrycode")
    private String countrycode;

    /**
     * 目的国(中文)
     */
    @ExcelProperty(value = "目的国(中文)")
    @JsonProperty("countryname")
    private String countryname;

    /**
     * 目的国(英文)
     */
    @ExcelProperty(value = "目的国(英文)")
    @JsonProperty("countrynamee")
    private String countrynamee;

    /**
     * 工厂
     */
    @ExcelProperty(value = "工厂")
    @JsonProperty("vendorname")
    private String vendorname;

    /**
     * 审核结果
     */
    @ExcelProperty(value = "审核结果")
    @JsonProperty("auditflag")
    private Long auditflag;

    private String auditflagStr;

    /**
     * 审核意见
     */
    @ExcelProperty(value = "审核意见")
    @JsonProperty("auditopinion")
    private String auditopinion;

    /**
     * 审核日期
     */
    @ExcelProperty(value = "审核日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeno")
    private String employeeno;

    /**
     * 业务员ID
     */
    @ExcelProperty(value = "业务员ID")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 部门ID
     */
    @ExcelProperty(value = "部门ID")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 录入人ID
     */
    @ExcelProperty(value = "录入人ID")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 录入日期
     */
    @ExcelProperty(value = "录入日期")
    @JsonProperty("docdate")
    private Date docdate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;

    /**
     * 标记
     */
    @ExcelProperty(value = "标记")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("flag3")
    private Long flag3;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("refno1")
    private String refno1;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("refno2")
    private String refno2;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("refno3")
    private String refno3;



    private String employeename;

    private String deptname;

    private String empname;




    List<IeWindcontrolPdtVo> ieWindcontrolPdts;


    List<IeWindcontrolReasonVo> ieWindcontrolReasons;


    List<IeWindcontrolAttentionVo> ieWindcontrolAttentions;


}
