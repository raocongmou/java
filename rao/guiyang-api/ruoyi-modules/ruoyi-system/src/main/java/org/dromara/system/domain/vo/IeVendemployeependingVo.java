package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeVendemployeepending;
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
 * 商品准入合作方信息视图对象 ie_vendemployeepending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendemployeepending.class)
public class IeVendemployeependingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 供应商编号
     */
    @ExcelProperty(value = "供应商编号")
    @JsonProperty("vendorno")
    private String vendorno;

    /**
     * 合作方id
     */
    @ExcelProperty(value = "合作方id")
    @JsonProperty("employeeid")
    private Long employeeid;


    @JsonProperty("employeeNo")
    private String employeeNo;
    @JsonProperty("employeeName")
    private String employeeName;
    @JsonProperty("deptName")
    private String deptName;
    @JsonProperty("deptId")
    private Long deptId;


}
