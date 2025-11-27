package org.dromara.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.WebCategory;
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
 * 产品分类视图对象 web_category
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WebCategory.class)
public class WebCategoryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("categoryId")
    private Long categoryId;

    /**
     * 分类名称
     */
    @ExcelProperty(value = "分类名称")
    @JsonProperty("categoryName")
    private String categoryName;


    @TableField("createtime")
    private Date createTime;

    @JsonProperty("orderNum")
    private Integer orderNum;

    /**
     * 0 未发布  1 已发布
     */
    private String status;

    private List<WebProductsVo> productList;
}
