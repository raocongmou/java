package org.dromara.system.domain.vo;

import org.dromara.system.domain.THscodeFlNew;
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
 * 商品大类视图对象 t_hscode_fl_new
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = THscodeFlNew.class)
public class THscodeFlNewVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品分类名称
     */
    @ExcelProperty(value = "商品分类名称")
    @JsonProperty("type")
    private String type;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("hscode")
    private String hscode;

    /**
     * 名字
     */
    @ExcelProperty(value = "名字")
    @JsonProperty("name")
    private String name;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 编码1
     */
    @ExcelProperty(value = "编码1")
    @JsonProperty("code")
    private String code;


}
