package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubCityx;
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
 * 城市信息视图对象 Pub_CityX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubCityx.class)
public class PubCityxVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("cityId")
    private Long CityID;

    /**
     * 城市中文名
     */
    @ExcelProperty(value = "城市中文名")
    @JsonProperty("cityName")
    private String CityName;

    /**
     * 城市英文名
     */
    @ExcelProperty(value = "城市英文名")
    @JsonProperty("cityNameE")
    private String citynameE;

    /**
     * 州/省id
     */
    @ExcelProperty(value = "州/省id")
    @JsonProperty("stateID")
    private Long StateID;

    /**
     * 国家id
     */
    @ExcelProperty(value = "国家id")
    @JsonProperty("countryID")
    private Long CountryID;

    /**
     * 洲id
     */
    @ExcelProperty(value = "洲id")
    @JsonProperty("continentID")
    private Long ContinentID;

    /**
     * 城市代码1
     */
    @ExcelProperty(value = "城市代码1")
    @JsonProperty("cityCode1")
    private String CityCode1;

    /**
     * 城市代码2
     */
    @ExcelProperty(value = "城市代码2")
    @JsonProperty("cityCode2")
    private String CityCode2;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;


}
