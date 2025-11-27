package org.dromara.system.domain.vo;

import org.dromara.system.domain.TMiddlegroundConfig;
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
 * 控制台数据权限设置视图对象 t_middleground_config
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TMiddlegroundConfig.class)
public class TMiddlegroundConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 数据编码
     */
    @ExcelProperty(value = "数据编码")
    @JsonProperty("dataobj")
    private String dataobj;

    /**
     * 是否显示
     */
    @ExcelProperty(value = "是否显示")
    @JsonProperty("visible")
    private String visible;

    /**
     * 权限范围 A 所有 P 个人
     */
    @ExcelProperty(value = "权限范围")
    @JsonProperty("scope")
    private String scope;

    @JsonProperty("employeeno")
    private String employeeno;

    @JsonProperty("employeename")
    private String employeename;



}
