package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeStandarddoc;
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
 * 单据编号表视图对象 IE_StandardDoc
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeStandarddoc.class)
public class IeStandarddocVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 单据编号
     */
    @ExcelProperty(value = "单据编号")
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("ObjNameE")
    private String ObjNameE;

    /**
     * 中文名
     */
    @ExcelProperty(value = "中文名")
    @JsonProperty("ObjNameC")
    private String ObjNameC;

    /**
     * 题头
     */
    @ExcelProperty(value = "题头")
    @JsonProperty("TitleName")
    private String TitleName;


}
