package org.dromara.system.domain.vo;

import org.dromara.system.domain.SysCusHsCodeItems;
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
 * 海关编码申报要素视图对象 sys_cus_hs_code_items
 *
 * @author Xsx
 * @date 2025-02-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysCusHsCodeItems.class)
public class SysCusHsCodeItemsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("hscode")
    private String hscode;

    /**
     * 元素编码
     */
    @ExcelProperty(value = "元素编码")
    @JsonProperty("element_code")
    private String elementCode;

    /**
     * 行号
     */
    @ExcelProperty(value = "行号")
    @JsonProperty("itemid")
    private Long itemid;

    /**
     * 申报要素名称
     */
    @ExcelProperty(value = "申报要素名称")
    @JsonProperty("item")
    private String item;

    /**
     * 标识
     */
    @ExcelProperty(value = "标识")
    @JsonProperty("flag")
    private Long flag;

    /**
     * 必填选项
     */
    @ExcelProperty(value = "必填选项")
    @JsonProperty("need")
    private Long need;

    /**
     * 使用字典
     */
    private String dict;


}
