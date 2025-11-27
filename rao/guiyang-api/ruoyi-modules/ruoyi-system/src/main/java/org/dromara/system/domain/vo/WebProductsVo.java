package org.dromara.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.WebProducts;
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
 * 产品主视图对象 web_products
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WebProducts.class)
public class WebProductsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("productsId")
    private Long productsId;

    /**
     * 产品名称
     */
    @ExcelProperty(value = "产品名称")
    @JsonProperty("productName")
    private String productName;

    /**
     * 分类ID（外键，关联 categories.id）
     */
    @ExcelProperty(value = "分类ID", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "外=键，关联,c=ategories.id")
    @JsonProperty("categoryId")
    private Long categoryId;

    /**
     * 图片地址（字符串路径）
     */
    @ExcelProperty(value = "图片地址", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "字=符串路径")
    @JsonProperty("imageUrl")
    private String imageUrl;

    @JsonProperty("imagePath")
    private String imagePath;
    /**
     * 企业ID（外键，关联 companies.id）
     */
    @ExcelProperty(value = "企业ID", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "外=键，关联,c=ompanies.id")
    @JsonProperty("companyId")
    private Long companyId;

    @JsonProperty("createTime")
    private Date createTime;

    @JsonProperty("orderNum")
    private Integer orderNum;

    private String status;



    private String categoryName;
    private String companyName;
    private String logoUrl;
    private String description;
    private String companyAddress;
    private String companyPhone;
    private String companyEmail;
    private String companyWebsite;
    private String companyLongitude;
    private String companyLatitude;

    private WebCategoryVo category;
}
