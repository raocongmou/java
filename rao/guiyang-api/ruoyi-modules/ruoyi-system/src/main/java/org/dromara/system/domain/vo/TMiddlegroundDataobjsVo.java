package org.dromara.system.domain.vo;

import org.dromara.system.domain.TMiddlegroundDataobjs;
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
 * 控制台基础数据分类视图对象 t_middleground_dataobjs
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TMiddlegroundDataobjs.class)
public class TMiddlegroundDataobjsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 编码
     */
    @ExcelProperty(value = "编码")
    @JsonProperty("dataobj")
    private String dataobj;

    /**
     * 中文名
     */
    @ExcelProperty(value = "中文名")
    @JsonProperty("dataobjname")
    private String dataobjname;

    /**
     * 权限控制
     */
    @ExcelProperty(value = "权限控制")
    @JsonProperty("scopeflag")
    private Long scopeflag;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("dataobjdesc")
    private String dataobjdesc;


}
