package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubStatexNew;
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
 * 国内省信息视图对象 Pub_StateX_New
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubStatexNew.class)
public class PubStatexNewVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 省id
     */
    @ExcelProperty(value = "省id")
    @JsonProperty("StateID")
    private Long StateID;

    /**
     * 省名称
     */
    @ExcelProperty(value = "省名称")
    @JsonProperty("StateName")
    private String StateName;


}
