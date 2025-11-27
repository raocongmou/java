package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeInsurcocontactt;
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
 * 保险公司联系人视图对象 IE_InsurCoContactT
 *
 * @author skype
 * @date 2025-03-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInsurcocontactt.class)
public class IeInsurcocontacttVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
//    @JsonProperty("PreferOrder")
    private Long preferOrder;

    /**
     * 保险公司号
     */
    @ExcelProperty(value = "保险公司号")
//    @JsonProperty("InsurCoNo")
    private String insurCoNo;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
//    @JsonProperty("Name")
    private String name;

    /**
     * 职务
     */
    @ExcelProperty(value = "职务")
//    @JsonProperty("Title")
    private String title;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
//    @JsonProperty("Addr")
    private String addr;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
//    @JsonProperty("Phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
//    @JsonProperty("Fax")
    private String fax;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
//    @JsonProperty("Email")
    private String email;

    /**
     * 移动电话
     */
    @ExcelProperty(value = "移动电话")
//    @JsonProperty("MobilPhone")
    private String mobilPhone;

    /**
     * BP机
     */
    @ExcelProperty(value = "BP机")
//    @JsonProperty("BP")
    private String BP;


}
