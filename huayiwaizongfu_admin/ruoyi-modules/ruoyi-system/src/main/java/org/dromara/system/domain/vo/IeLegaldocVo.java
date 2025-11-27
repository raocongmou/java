package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeLegaldoc;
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
 * 条款视图对象 IE_LegalDoc
 *
 * @author Xsx
 * @date 2025-02-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeLegaldoc.class)
public class IeLegaldocVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


}
