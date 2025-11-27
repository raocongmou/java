package org.dromara.system.domain.vo;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.SysCusHsCode;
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
 * 海关编码视图对象 sys_cus_hs_code
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysCusHsCode.class)
public class SysCusHsCodeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * HS编码
     */
    @ExcelProperty(value = "HS编码")
    @JsonProperty("hscode")
    private String hscode;

    /**
     * 商品中文描述
     */
    @ExcelProperty(value = "商品中文描述")
    @JsonProperty("cn_name")
    private String cnName;

    /**
     * 商品英文描述
     */
    @ExcelProperty(value = "商品英文描述")
    @JsonProperty("en_name")
    private String enName;

    /**
     * 商品CIQ代码
     */
    @ExcelProperty(value = "商品CIQ代码")
    @JsonProperty("ciq_ma")
    private String ciqMa;

    //检验检疫代码列表
    List<Map<String,String>> ciqMaList;

    /**
     * 出口关税
     */
    @ExcelProperty(value = "出口关税")
    @JsonProperty("ex_normal_rate")
    private String exNormalRate;

    /**
     * 出口退税
     */
    @ExcelProperty(value = "出口退税")
    @JsonProperty("ex_return_rate")
    private String exReturnRate;

    /**
     * 出口增值税
     */
    @ExcelProperty(value = "出口增值税")
    @JsonProperty("ex_tax_rate")
    private String exTaxRate;

    /**
     * 出口特殊税率
     */
    @ExcelProperty(value = "出口特殊税率")
    @JsonProperty("ex_special_rate")
    private String exSpecialRate;

    /**
     * 出口临时税率
     */
    @ExcelProperty(value = "出口临时税率")
    @JsonProperty("ex_temp_rate")
    private String exTempRate;

    /**
     * 申报要素
     */
    @ExcelProperty(value = "申报要素")
    @JsonProperty("g_model")
    private String gModel;

    // 申报要素列表
    private List<SysCusHsCodeItemsVo> gModelList;


    /**
     * 监管条件
     */
    @ExcelProperty(value = "监管条件")
    @JsonProperty("control_ma")
    private String controlMa;


    // 监管条件列表
    List<Map<String,String>> controlMaList;

    /**
     * 进口消费税
     */
    @ExcelProperty(value = "进口消费税")
    @JsonProperty("im_consume_rate")
    private String imConsumeRate;

    /**
     * 暂定进口税率
     */
    @ExcelProperty(value = "暂定进口税率")
    @JsonProperty("im_temp_rate")
    private String imTempRate;

    /**
     * 最惠国进口税率
     */
    @ExcelProperty(value = "最惠国进口税率")
    @JsonProperty("im_low_rate")
    private String imLowRate;

    /**
     * 普通进口税率
     */
    @ExcelProperty(value = "普通进口税率")
    @JsonProperty("im_normal_rate")
    private String imNormalRate;

    /**
     * 进口增值税
     */
    @ExcelProperty(value = "进口增值税")
    @JsonProperty("im_tax_rate")
    private String imTaxRate;

    /**
     * 法定单位
     */
    @ExcelProperty(value = "法定单位")
    @JsonProperty("unit")
    private String unit;

    /**
     * 法定第二单位
     */
    @ExcelProperty(value = "法定第二单位")
    @JsonProperty("unit2")
    private String unit2;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("note_s")
    private String noteS;

    /**
     * 法定单位名称
     */
    @ExcelProperty(value = "法定单位名称")
    @JsonProperty("unit_name")
    private String unitName;

    /**
     * 法定第二单位名称
     */
    @ExcelProperty(value = "法定第二单位名称")
    @JsonProperty("unit2_name")
    private String unit2Name;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    @JsonProperty(value ="hs_update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date hsUpdateTime;

    /**
     * 编码状态：（0:异常，1：正常）
     */
    @ExcelProperty(value = "编码状态：", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=:异常，1：正常")
    @JsonProperty("hs_status")
    private Long hsStatus;

    @JsonProperty("hs_code_taxrate_new")
    private LinkedHashMap<String, Object> hsCodeTaxrateNew;



}
