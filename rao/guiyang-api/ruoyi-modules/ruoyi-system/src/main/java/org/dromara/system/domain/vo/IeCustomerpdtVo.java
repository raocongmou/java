package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeCustomerpdt;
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
 * 商品准入视图对象 ie_customerpdt
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCustomerpdt.class)
public class IeCustomerpdtVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 所属用户id
     */
    @ExcelProperty(value = "所属用户id")
    @JsonProperty("custid")
    private Long custid;

    @ExcelProperty(value = "所属用户名")
    @JsonProperty("custname")
    private String custname;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("hscode")
    private String hscode;

    /**
     * 中文品名
     */
    @ExcelProperty(value = "中文品名")
    @JsonProperty("pdtnamec")
    private String pdtnamec;

    /**
     * 英文品名
     */
    @ExcelProperty(value = "英文品名")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 货源地
     */
    @ExcelProperty(value = "货源地")
    @JsonProperty("district")
    private String district;

    /**
     * 唛头
     */
    @ExcelProperty(value = "唛头")
    @JsonProperty("shipmark")
    private String shipmark;

    /**
     * 申报要素
     */
    @ExcelProperty(value = "申报要素")
    @JsonProperty("sbys")
    private String sbys;

    /**
     * 第一法定单位
     */
    @ExcelProperty(value = "第一法定单位")
    @JsonProperty("unit1")
    private String unit1;

    /**
     * 第二法定单位
     */
    @ExcelProperty(value = "第二法定单位")
    @JsonProperty("unit2")
    private String unit2;

    /**
     * 增值税率
     */
    @ExcelProperty(value = "增值税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 退税率
     */
    @ExcelProperty(value = "退税率")
    @JsonProperty("dtra")
    private BigDecimal dtra;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @JsonProperty("createtime")
    private Date createtime;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理
     */
    @ExcelProperty(value = "受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理")
    @JsonProperty("shouliStatus")
    private String shouliStatus;

    /**
     * 受理日期
     */
    @ExcelProperty(value = "受理日期")
    @JsonProperty("shouliDate")
    private Date shouliDate;

    /**
     * 提交状态 N 未提交 Y 已提交
     */
    @ExcelProperty(value = "提交状态 N 未提交 Y 已提交")
    @JsonProperty("tijiaoStatus")
    private String tijiaoStatus;

    /**
     * 提交日期
     */
    @ExcelProperty(value = "提交日期")
    @JsonProperty("tijiaoDate")
    private Date tijiaoDate;

    /**
     * 退回不予受理原因
     */
    @ExcelProperty(value = "退回不予受理原因")
    @JsonProperty("denymsg1")
    private String denymsg1;

    /**
     * 货源地编码
     */
    @ExcelProperty(value = "货源地编码")
    @JsonProperty("districtcode")
    private String districtcode;

    @JsonProperty("custno")
    private String custno;



}
