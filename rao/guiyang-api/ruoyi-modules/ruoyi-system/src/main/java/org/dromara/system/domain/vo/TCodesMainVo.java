package org.dromara.system.domain.vo;

import org.dromara.system.domain.TCodesMain;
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
 * 海关基础数据主视图对象 t_codes_main
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TCodesMain.class)
public class TCodesMainVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 编码分类
     */
    @ExcelProperty(value = "编码分类")
    @JsonProperty("codeobj")
    private String codeobj;

    /**
     * 中文备注
     */
    @ExcelProperty(value = "中文备注")
    @JsonProperty("codeobjdesc")
    private String codeobjdesc;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("tcodetype_id")
    private Long tcodetypeId;


}
