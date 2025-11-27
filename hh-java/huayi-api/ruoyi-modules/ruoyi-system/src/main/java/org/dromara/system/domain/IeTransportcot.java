package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 运输公司资料对象 IE_TransportCoT
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_TransportCoT")
public class IeTransportcot extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 运输公司号
     */
    @TableId(value = "TransCoNo", type = IdType.INPUT)
    private String TransCoNo;

    /**
     * 运输公司名称（英）
     */
    @TableField("CoNameE")
    private String CoNameE;

    /**
     * 运输公司名称（中）
     */
    @TableField("CoNameC")
    private String CoNameC;

    /**
     * 地址（英）
     */
    @TableField("CoAddrE")
    private String CoAddrE;

    /**
     * 地址（中）
     */
    @TableField("CoAddrC")
    private String CoAddrC;

    /**
     * 城市（英）
     */
    @TableField("CityE")
    private String CityE;

    /**
     * 城市（中）
     */
    @TableField("CityC")
    private String CityC;

    /**
     * 州/省（英）
     */
    @TableField("StateE")
    private String StateE;

    /**
     * 州/省（中）
     */
    @TableField("StateC")
    private String StateC;

    /**
     * 国家/地区（英）
     */
    @TableField("CountryE")
    private String CountryE;

    /**
     * 国家/地区（中）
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
     * 电子邮件
     */
    @TableField("Email")
    private String Email;

    /**
     * web地址
     */
    @TableField("WWW")
    private String WWW;

    /**
     * 邮政编码
     */
    @TableField("ZipCode")
    private String ZipCode;

    /**
     * 姓名
     */
    @TableField("Contact")
    private String Contact;

    /**
     * 经营性质
     */
    @TableField("TransCoType")
    private String TransCoType;

    /**
     * 运输方式
     */
    @TableField("ShipVia")
    private String ShipVia;

    /**
     * 计费重量单位
     */
    @TableField("WeightUOM")
    private String WeightUOM;

    /**
     * 计费体积单位
     */
    @TableField("VolumeUOM")
    private String VolumeUOM;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * $column.columnComment
     */
    @TableField("Control1")
    private String Control1;

    /**
     * 联行号
     */
    @TableField("Control2")
    private String Control2;

    /**
     * 公司简称
     */
    @TableField("Comshortening")
    private String Comshortening;

    /**
     * 开户行
     */
    @TableField("BankName")
    private String BankName;

    /**
     * 账号
     */
    @TableField("AccountNo")
    private String AccountNo;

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

    /**
     * 关联编号
     */
    @TableField("eid")
    private String eid;

    /**
     * 启信宝flag1：1 是 0 否 int
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 启信宝类型flag2：2 固定 1 变动 0 无 int
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * $column.columnComment
     */
    @TableField("flag3")
    private Long flag3;




}
