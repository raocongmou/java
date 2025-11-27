package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubCityxNew;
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
 * 国内市名称视图对象 Pub_CityX_New
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubCityxNew.class)
public class PubCityxNewVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 市地区id
     */
    @ExcelProperty(value = "市地区id")
    @JsonProperty("CityID")
    private Long CityID;

    /**
     * 市区名称
     */
    @ExcelProperty(value = "市区名称")
    @JsonProperty("CityName")
    private String CityName;

    /**
     * 省id
     */
    @ExcelProperty(value = "省id")
    @JsonProperty("StateID")
    private Long StateID;


}
