package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

/**
 * 【请填写功能名称】对象 company_info
 *
 * @author LionLi
 * @date 2025-08-06
 */
@Data
@DS("kingbase")
@TableName("ie_cmpytinfot")
public class CompanyInfo  {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "continfoid", type = IdType.AUTO)
    private Long id;

    /**
     * 公司名
     */
    @TableField("coname")
    private String coname;

    /**
     * 公司名(英)
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 国家/地区名
     */
    @TableField("countryname")
    private String countryname;

    /**
     * 省名
     */
    @TableField("statename")
    private String statename;

    /**
     * 国家/地区名(英)
     */
    @TableField("countrynamee")
    private String countrynamee;

    private Integer continfotype;

    /**
     * 省名(英)
     */
    @TableField("statenamee")
    private String statenamee;

    /**
     * 城市名
     */
    @TableField("cityname")
    private String cityname;

    /**
     * 城市名(英)
     */
    @TableField("citynamee")
    private String citynamee;

    /**
     * 地址
     */
    @TableField("addr")
    private String addr;

    /**
     * 地址(英)
     */
    @TableField("addre")
    private String addre;

    /**
     * 电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 邮编
     */
    @TableField("zipcode")
    private String zipcode;

    /**
     * EMail
     */
    @TableField("email")
    private String email;

    /**
     * 网址
     */
    @TableField("remark")
    private String remark;

    /**
     * 海关登记号
     */
    @TableField("cocode")
    private String cocode;

    /**
     * 社会信用代码
     */
    @TableField("taxcode")
    private String taxcode;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 帐号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 开户行
     */
    @TableField("bankname")
    private String bankname;




}
