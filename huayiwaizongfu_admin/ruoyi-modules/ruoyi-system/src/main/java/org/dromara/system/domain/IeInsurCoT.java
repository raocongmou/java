package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;

import java.io.Serial;

/**
 * 保险公司对象 IE_InsurCoT
 *
 * @author skype
 * @date 2025-02-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_InsurCoT")
public class IeInsurCoT extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 保险公司号
     */
    @TableId(value = "InsurCoNo", type = IdType.INPUT)
    private String InsurCoNo;

    /**
     * 公司英文名称
     */
    @TableField("CoNameE")
    private String CoNameE;

    /**
     * 公司中文名称
     */
    @TableField("CoNameC")
    private String CoNameC;

    /**
     * 英文地址
     */
    @TableField("CoAddrE")
    private String CoAddrE;

    /**
     * 中文地址
     */
    @TableField("CoAddrC")
    private String CoAddrC;

    /**
     * 城市英文
     */
    @TableField("CityE")
    private String CityE;

    /**
     * 城市中文
     */
    @TableField("CityC")
    private String CityC;

    /**
     * 州/省英文
     */
    @TableField("StateE")
    private String StateE;

    /**
     * 州/省中文
     */
    @TableField("StateC")
    private String StateC;

    /**
     * 国家/地区英文
     */
    @TableField("CountryE")
    private String CountryE;

    /**
     * 国家/地区中文
     */
    @TableField("CountryC")
    private String CountryC;

    /**
     * 电话
     */
    @TableField("Phone")
    private String Phone;

    /**
     * 传真
     */
    @TableField("Fax")
    private String Fax;

    /**
     * 邮箱
     */
    @TableField("Email")
    private String Email;

    /**
     * 网址
     */
    @TableField("WWW")
    private String WWW;

    /**
     * 邮政编码
     */
    @TableField("ZipCode")
    private String ZipCode;

    /**
     * 公司类型
     */
    @TableField("InsurCoType")
    private String InsurCoType;

    /**
     * 保险范围
     */
    @TableField("InsurCoverage")
    private String InsurCoverage;

    /**
     * 状态
     */
    @TableField("Status")
    private String Status;

    /**
     * 扩展
     */
    @TableField("Control1")
    private String Control1;

    /**
     * 联行号
     */
    @TableField("Control2")
    private String Control2;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 账号
     */
    @TableField("AccountNo")
    private String AccountNo;

    /**
     * 开户行
     */
    @TableField("BankName")
    private String BankName;

    /**
     * 税号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 所属银行
     */
    @TableField("ownbank")
    private String ownbank;




}
