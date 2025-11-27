package org.dromara.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.PubCountryx;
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
 * 国家地区视图对象 Pub_CountryX
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubCountryx.class)
public class PubCountryxVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("CountryID")
    private Long CountryID;

    /**
     * 城市中文
     */
    @ExcelProperty(value = "城市中文")
    @JsonProperty("CountryName")
    private String CountryName;

    /**
     * 城市英文
     */
    @ExcelProperty(value = "城市英文")
    @JsonProperty("CountryName_e")
    private String countrynameE;

    /**
     * 编码
     */
    @ExcelProperty(value = "编码")
    @JsonProperty("CountryCode_E")
    private String countrycodeE;

    /**
     * 编码简写
     */
    @ExcelProperty(value = "编码简写")
    @JsonProperty("CountryCode_C")
    private String countrycodeC;

    /**
     * 自定义编码
     */
    @ExcelProperty(value = "自定义编码")
    @JsonProperty("CustomNo")
    private String CustomNo;

    /**
     * 所在州 中文
     */
    @JsonProperty("ContinentName")
    @TableField("ContinentName")
    private String ContinentName;

    /**
     * 所在州 英文
     */
    @JsonProperty("ContinentNameE")
    @TableField("ContinentName_e")
    private String ContinentNameE;

}
