package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.Fumianqingdan;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 负面清单视图对象 fumianqingdan
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Fumianqingdan.class)
public class FumianqingdanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @JsonProperty("cname")
    private String cname;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    @JsonProperty("code")
    private String code;

    /**
     * 成立时间
     */
    @ColumnWidth(20)
    @ExcelProperty(value = "成立日期")
    @JsonProperty("startdate")
    private Date startdate;


    /**
     * 注册资本(万元)
     */
    @ExcelProperty(value = "注册资本(万元)")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * 企业类型
     */
    @JsonProperty("qiyetype")
    private String qiyetype;

    @ExcelProperty(value = "企业类型")
    private String qiyetypeName;

    /**
     * 纳税人资质
     */
    @JsonProperty("zizhi")
    private String zizhi;

    @ExcelProperty(value = "纳税人资质")
    private String zizhiName;

    /**
     * 行政处罚
     */
    @JsonProperty("chufa")
    private String chufa;

    @ExcelProperty(value = "行政处罚")
    private String chufaName;

    /**
     * 纳税信用等级
     */
    @ExcelProperty(value = "纳税信用等级")
    @JsonProperty("nslevel")
    private String nslevel;


    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;


    private Date createTime;
}
