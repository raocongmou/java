package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsException;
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
 * 启信宝融资情况视图对象 ie_vendors_exception
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsException.class)
public class IeVendorsExceptionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 维度
     */
    @ExcelProperty(value = "维度")
    @JsonProperty("changeTablename")
    private String changeTablename;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型")
    @JsonProperty("changeType")
    private String changeType;

    /**
     * eid关联
     */
    @ExcelProperty(value = "eid关联")
    @JsonProperty("eid")
    private String eid;

    /**
     * 注册号/登记编号
     */
    @ExcelProperty(value = "注册号/登记编号")
    @JsonProperty("number")
    private String number;

    /**
     * 登记日期/股权出质设立登记日期/协助公示通知书文号
     */
    @ExcelProperty(value = "登记日期/股权出质设立登记日期/协助公示通知书文号")
    @JsonProperty("infoDate")
    private Date infoDate;

    /**
     * 被担保债权数额/出质股权数额/股权数额
     */
    @ExcelProperty(value = "被担保债权数额/出质股权数额/股权数额")
    @JsonProperty("amount")
    private String amount;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    @JsonProperty("status")
    private String status;

    /**
     * 作出决定机关
     */
    @ExcelProperty(value = "作出决定机关")
    @JsonProperty("court")
    private String court;

    /**
     * 案由
     */
    @ExcelProperty(value = "案由")
    @JsonProperty("caseCause")
    private String caseCause;

    /**
     * 公示时间
     */
    @ExcelProperty(value = "公示时间")
    @JsonProperty("hearingDate")
    private Date hearingDate;

    /**
     * 标题
     */
    @ExcelProperty(value = "标题")
    @JsonProperty("title")
    private String title;

    /**
     * 结果
     */
    @ExcelProperty(value = "结果")
    @JsonProperty("result")
    private String result;

    /**
     * 公示信息
     */
    @ExcelProperty(value = "公示信息")
    @JsonProperty("tags")
    private String tags;

    /**
     * 被担保债权种类
     */
    @ExcelProperty(value = "被担保债权种类")
    @JsonProperty("type")
    private String type;

    /**
     * 出质人名称/被执行人姓名
     */
    @ExcelProperty(value = "出质人名称/被执行人姓名")
    @JsonProperty("people")
    private String people;

    /**
     * 质权人名称
     */
    @ExcelProperty(value = "质权人名称")
    @JsonProperty("people01")
    private String people01;

    /**
     * 角色
     */
    @ExcelProperty(value = "角色")
    @JsonProperty("role")
    private String role;

    /**
     * 移入原因
     */
    @ExcelProperty(value = "移入原因")
    @JsonProperty("inReason")
    private String inReason;

    /**
     * 移入时间
     */
    @ExcelProperty(value = "移入时间")
    @JsonProperty("inDate")
    private Date inDate;

    /**
     * 移出原因
     */
    @ExcelProperty(value = "移出原因")
    @JsonProperty("outReason")
    private String outReason;

    /**
     * 移出时间
     */
    @ExcelProperty(value = "移出时间")
    @JsonProperty("outDate")
    private Date outDate;

    /**
     * 已阅标识
     */
    @ExcelProperty(value = "已阅标识")
    @JsonProperty("readflag")
    private Long readflag;

    /**
     * 阅读时间
     */
    @ExcelProperty(value = "阅读时间")
    @JsonProperty("readdate")
    private Date readdate;

    /**
     * 阅读人
     */
    @ExcelProperty(value = "阅读人")
    @JsonProperty("readman")
    private Long readman;


}
