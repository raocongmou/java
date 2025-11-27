package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubDatasharegrpm;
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
 * 共享组明细视图对象 pub_datasharegrpm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubDatasharegrpm.class)
public class PubDatasharegrpmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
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
     * 分享人id
     */
    @ExcelProperty(value = "分享人id")
    @JsonProperty("sharedmanid")
    private Long sharedmanid;

    /**
     * 控制标识
     */
    @ExcelProperty(value = "控制标识")
    @JsonProperty("control")
    private String control;

    @JsonProperty("deptname")
    @ExcelProperty(value = "部门名称")
    private String deptname;


    @JsonProperty("employeeno")
    private String employeeno;

    @JsonProperty("employeename")
    private String employeename;



}
