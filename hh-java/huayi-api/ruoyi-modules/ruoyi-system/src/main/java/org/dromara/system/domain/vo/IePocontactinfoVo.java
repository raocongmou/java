package org.dromara.system.domain.vo;

import org.dromara.system.domain.IePocontactinfo;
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
 * 国内采购合同-联系信息视图对象 IE_POContactInfo
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePocontactinfo.class)
public class IePocontactinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @JsonProperty("POContactInfoID")
    private Long POContactInfoID;

    /**
     * 采购合同号
     */
    @ExcelProperty(value = "采购合同号")
    @JsonProperty("PONO")
    private String PONO;

    /**
     * 买方
     */
    @ExcelProperty(value = "买方")
    @JsonProperty("CoName")
    private String CoName;

    /**
     * 省
     */
    @ExcelProperty(value = "省")
    @JsonProperty("State")
    private String State;

    /**
     * 市
     */
    @ExcelProperty(value = "市")
    @JsonProperty("City")
    private String City;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("DeptName")
    private String DeptName;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @JsonProperty("Contact")
    private String Contact;

    /**
     * 职务
     */
    @ExcelProperty(value = "职务")
    @JsonProperty("Title")
    private String Title;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
    @JsonProperty("ZipCode")
    private String ZipCode;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("Phone")
    private String Phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("Fax")
    private String Fax;

    /**
     * E-mail
     */
    @ExcelProperty(value = "E-mail")
    @JsonProperty("Email")
    private String Email;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("Addr")
    private String Addr;

    /**
     * 用户类型(B买方V卖方)
     */
    @ExcelProperty(value = "用户类型(B买方V卖方)")
    @JsonProperty("Controla")
    private String Controla;

    /**
     * 税务登记号
     */
    @ExcelProperty(value = "税务登记号")
    @JsonProperty("taxcode")
    private String taxcode;

    /**
     * 开户银行
     */
    @ExcelProperty(value = "开户银行")
    @JsonProperty("bankname")
    private String bankname;

    /**
     * 银行账号
     */
    @ExcelProperty(value = "银行账号")
    @JsonProperty("taxno")
    private String taxno;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("cocode")
    private String cocode;

    /**
     * 开票备注
     */
    @ExcelProperty(value = "开票备注")
    @JsonProperty("remark")
    private String remark;


}
