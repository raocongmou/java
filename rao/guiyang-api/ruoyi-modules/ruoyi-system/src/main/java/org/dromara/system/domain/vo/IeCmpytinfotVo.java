package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeCmpytinfot;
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
 * 公司联系信息视图对象 ie_cmpytinfot
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCmpytinfot.class)
public class IeCmpytinfotVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("continfoid")
    private Long continfoid;

    /**
     * 公司名字
     */
    @ExcelProperty(value = "公司名字")
    @JsonProperty("coname")
    private String coname;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("addr")
    private String addr;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 省
     */
    @ExcelProperty(value = "省")
    @JsonProperty("statenamee")
    private String statenamee;

    /**
     * 市
     */
    @ExcelProperty(value = "市")
    @JsonProperty("citynamee")
    private String citynamee;

    /**
     * 英文地址
     */
    @ExcelProperty(value = "英文地址")
    @JsonProperty("addre")
    private String addre;

    /**
     * 邮编
     */
    @ExcelProperty(value = "邮编")
    @JsonProperty("zipcode")
    private String zipcode;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String fax;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
    @JsonProperty("email")
    private String email;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 默认标识
     */
    @ExcelProperty(value = "默认标识")
    @JsonProperty("control")
    private String control;

    /**
     * 移动电话
     */
    @ExcelProperty(value = "移动电话")
    @JsonProperty("bp")
    private String bp;


    /**
     * 公司号
     */
    @ExcelProperty(value = "公司号")
    @JsonProperty("cocode")
    private String cocode;

    /**
     * 税号
     */
    @ExcelProperty(value = "税号")
    @JsonProperty("TaxCode")
    private String TaxCode;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
    @JsonProperty("bankname")
    private String bankname;

    /**
     * 账号
     */
    @ExcelProperty(value = "账号")
    @JsonProperty("taxno")
    private String taxno;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("sbflag")
    private Long sbflag;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("flag")
    private Long flag;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("flag2")
    private Long flag2;

    private String tenantId;

}
