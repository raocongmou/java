package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HrEntrustinfo;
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
 * 合作方基本信息视图对象 hr_entrustinfo
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HrEntrustinfo.class)
public class HrEntrustinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("sid")
    private Long sid;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 法人代表
     */
    @ExcelProperty(value = "法人代表")
    @JsonProperty("legalman")
    private String legalman;

    /**
     * 注册资本(万元)
     */
    @ExcelProperty(value = "注册资本(万元)")
    @JsonProperty("registeredcap")
    private BigDecimal registeredcap;

    /**
     * 成立日期
     */
    @ExcelProperty(value = "成立日期")
    @JsonProperty("startdate")
    private Date startdate;

    /**
     * 联系人1
     */
    @ExcelProperty(value = "联系人1")
    @JsonProperty("contactc1")
    private String contactc1;

    /**
     * 联系人2
     */
    @ExcelProperty(value = "联系人2")
    @JsonProperty("contactc2")
    private String contactc2;

    /**
     * 联系人3
     */
    @ExcelProperty(value = "联系人3")
    @JsonProperty("contactc3")
    private String contactc3;

    /**
     * 电话1
     */
    @ExcelProperty(value = "电话1")
    @JsonProperty("phone1")
    private String phone1;

    /**
     * 电话2
     */
    @ExcelProperty(value = "电话2")
    @JsonProperty("phone2")
    private String phone2;

    /**
     * 电话3
     */
    @ExcelProperty(value = "电话3")
    @JsonProperty("phone3")
    private String phone3;

    /**
     * 手机1
     */
    @ExcelProperty(value = "手机1")
    @JsonProperty("bp1")
    private String bp1;

    /**
     * 手机2
     */
    @ExcelProperty(value = "手机2")
    @JsonProperty("bp2")
    private String bp2;

    /**
     * 手机3
     */
    @ExcelProperty(value = "手机3")
    @JsonProperty("bp3")
    private String bp3;


}
