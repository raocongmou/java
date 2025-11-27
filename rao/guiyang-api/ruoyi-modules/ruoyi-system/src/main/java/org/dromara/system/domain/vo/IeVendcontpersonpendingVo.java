package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeVendcontpersonpending;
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
 * 商品准入联系信息视图对象 ie_vendcontpersonpending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendcontpersonpending.class)
public class IeVendcontpersonpendingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("vendorConperId")
    private Long VendorConperId;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("vendorNo")
    private String VendorNo;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("name")
    private String Name;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("perTitle")
    private String PerTitle;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("addr")
    private String Addr;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("phone")
    private String Phone;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("fax")
    private String Fax;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("mobilPhone")
    private String MobilPhone;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("bP")
    private String BP;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("email")
    private String Email;

    /**
     *
     */
    @ExcelProperty(value = "")
    @JsonProperty("employeeId")
    private Long EmployeeId;


}
