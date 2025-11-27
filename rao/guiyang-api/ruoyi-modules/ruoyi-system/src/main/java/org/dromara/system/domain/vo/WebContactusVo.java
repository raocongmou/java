package org.dromara.system.domain.vo;

import org.dromara.system.domain.WebContactus;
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
 * 官网联系我们的提交单视图对象 web_contactus
 *
 * @author Xsx
 * @date 2025-10-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WebContactus.class)
public class WebContactusVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
    @JsonProperty("name")
    private String name;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
    @JsonProperty("mailbox")
    private String mailbox;

    /**
     * 公司
     */
    @ExcelProperty(value = "公司")
    @JsonProperty("company")
    private String company;

    /**
     * 项目
     */
    @ExcelProperty(value = "项目")
    @JsonProperty("project")
    private String project;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 咨询内容
     */
    @ExcelProperty(value = "咨询内容")
    @JsonProperty("consultationContent")
    private String consultationContent;

    /**
     * 主机地址
     */
    @ExcelProperty(value = "主机地址")
    @JsonProperty("conIp")
    private String conIp;


}
