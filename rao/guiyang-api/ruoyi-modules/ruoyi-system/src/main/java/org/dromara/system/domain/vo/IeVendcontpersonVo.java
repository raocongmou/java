package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeVendcontperson;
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
 * 国内公司联系人视图对象 IE_VendContPerson
 *
 * @author Xsx
 * @date 2025-03-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendcontperson.class)
public class IeVendcontpersonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private Long VendorConperId;


    /**
     * 关联国内公司编号
     */
    @ExcelProperty(value = "关联国内公司编号")
    @JsonProperty("vendorNo")
    private String VendorNo;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
    @JsonProperty("name")
    private String Name;

    /**
     * 职务
     */
    @ExcelProperty(value = "职务")
    @JsonProperty("perTitle")
    private String PerTitle;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("addr")
    private String Addr;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String Phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String Fax;

    /**
     * 手机号码
     */
    @ExcelProperty(value = "手机号码")
    @JsonProperty("mobilPhone")
    private String MobilPhone;

    /**
     * BP机
     */
    @ExcelProperty(value = "BP机")
    @JsonProperty("bP")
    private String BP;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
    @JsonProperty("email")
    private String Email;


}
