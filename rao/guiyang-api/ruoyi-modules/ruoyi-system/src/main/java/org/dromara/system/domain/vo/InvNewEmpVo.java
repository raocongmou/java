package org.dromara.system.domain.vo;

import org.dromara.system.domain.InvNewEmp;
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
 * 新增客户视图对象 Inv_new_emp
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = InvNewEmp.class)
public class InvNewEmpVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String sbdate;


    private String conamejc;


    private String deptname;
    private String employeeno;
    private String employeename;
    private String empname;
    @JsonProperty("employeename_js")
    private String employeenamejs;


}
