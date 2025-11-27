package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeVendemployee;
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
 * 国内公司业务员视图对象 IE_VendEmployee
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendemployee.class)
public class IeVendemployeeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关联国内公司编码
     */
    @ExcelProperty(value = "关联国内公司编码")
    @JsonProperty("vendorno")
    private String vendorno;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeid")
    private Long employeeid;

    @ExcelProperty(value = "业务员姓名")
    @JsonProperty("employeeName")
    private String employeeName;


    private Long deptId;

    private String deptName;

    private String employeeNo;


}
