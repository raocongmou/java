package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubDatasharegrp;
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
 * 共享组视图对象 pub_datasharegrp
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubDatasharegrp.class)
public class PubDatasharegrpVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 共享组主键
     */
    @ExcelProperty(value = "共享组主键")
    @JsonProperty("sharegrpid")
    private Long sharegrpid;

    /**
     * 共享组名称
     */
    @ExcelProperty(value = "共享组名称")
    @JsonProperty("sharegrpname")
    private String sharegrpname;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 控制符
     */
    @ExcelProperty(value = "控制符")
    @JsonProperty("control")
    private String control;

    /**
     * 部门标识
     */
    @ExcelProperty(value = "部门标识")
    @JsonProperty("deptflag")
    private String deptflag;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    @JsonProperty("deptid")
    private Long deptid;

    @JsonProperty("deptname")
    @ExcelProperty(value = "部门名称")
    private String deptname;


}
