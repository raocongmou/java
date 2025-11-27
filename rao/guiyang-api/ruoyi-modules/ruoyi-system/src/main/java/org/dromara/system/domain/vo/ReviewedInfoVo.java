package org.dromara.system.domain.vo;

import org.dromara.system.domain.ReviewedInfo;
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
 * 用户待审批记录视图对象 reviewed_info
 *
 * @author Xsx
 * @date 2025-07-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ReviewedInfo.class)
public class ReviewedInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @JsonProperty("createtime")
    private Date createtime;

    /**
     * 审批人id
     */
    @ExcelProperty(value = "审批人id")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 待审批记录id
     */
    @ExcelProperty(value = "待审批记录id")
    @JsonProperty("ruid")
    private Long ruid;


    /**
     * 记录请求体内容
     */
    private String paraminfo;


}
