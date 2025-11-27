package org.dromara.system.domain.vo;

import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.WebCompany;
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
 * 企业信息视图对象 web_company
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WebCompany.class)
public class WebCompanyVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("companyId")
    private Long companyId;

    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    @JsonProperty("companyName")
    private String companyName;

    /**
     * 公司Logo地址
     */
    @ExcelProperty(value = "公司Logo地址")
    @JsonProperty("logoUrl")
    private String logoUrl;

    private String logoPath;

    /**
     * 公司简介
     */
    @ExcelProperty(value = "公司简介")
    @JsonProperty("description")
    private String description;

    /**
     * 公司地址
     */
    @ExcelProperty(value = "公司地址")
    @JsonProperty("address")
    private String address;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 联系邮箱
     */
    @ExcelProperty(value = "联系邮箱")
    @JsonProperty("email")
    private String email;

    /**
     * 公司官网
     */
    @ExcelProperty(value = "公司官网")
    @JsonProperty("website")
    private String website;

    /**
     * 产品主键
     */
    @ExcelProperty(value = "产品主键")
    @JsonProperty("productId")
    private Long productId;

    /**
     * 经度
     */
    @ExcelProperty(value = "经度")
    @JsonProperty("longitude")
    private String longitude;

    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    @JsonProperty("latitude")
    private String latitude;

    @JsonProperty("orderNum")
    private Integer orderNum;

    private String status;


    private List<WebCategoryVo> categoryList;
}
