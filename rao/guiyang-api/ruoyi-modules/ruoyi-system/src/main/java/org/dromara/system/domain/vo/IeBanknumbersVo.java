package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeBanknumbers;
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
 * 开户行视图对象 ie_banknumbers
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeBanknumbers.class)
public class IeBanknumbersVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @ExcelProperty(value = "主键id")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
    @JsonProperty("bankname")
    private String bankname;

    /**
     * 联行号
     */
    @ExcelProperty(value = "联行号")
    @JsonProperty("banknum")
    private String banknum;

    /**
     * 录入时间
     */
    @ExcelProperty(value = "录入时间")
    @JsonProperty("inputdate")
    private Date inputdate;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 是否使用 0是 1否
     */
    @ExcelProperty(value = "是否使用 0是 1否")
    @JsonProperty("useflag")
    private Long useflag;


}
