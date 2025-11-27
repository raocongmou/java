package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 单证受理联系信息对象 IE_InvContactInfopending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_InvContactInfopending")
public class IeInvcontactinfopending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 联系信息主键
     */
    @TableId(value = "ContactInfoID",type = IdType.AUTO)
    private Long ContactInfoID;

    /**
     * 单证编号
     */
    @TableField("InvoiceNo")
    private String InvoiceNo;

    /**
     * 公司名
     */
    @TableField("CoName")
    private String CoName;

    /**
     * 联系人
     */
    @TableField("Contact")
    private String Contact;

    /**
     * 职位
     */
    @TableField("Title")
    private String Title;

    /**
     * 邮政编码
     */
    @TableField("ZipCode")
    private String ZipCode;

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
     *
     */
    @TableField("Email")
    private String Email;

    /**
     *
     */
    @TableField("BP")
    private String BP;

    /**
     * 地址
     */
    @TableField("Addr")
    private String Addr;

    /**
     * 信息类型 C 客户  B 公司
     */
    @TableField("Controla")
    private String Controla;

    /**
     *
     */
    @TableField("Controlb")
    private String Controlb;

    /**
     *
     */
    @TableField("addrc")
    private String addrc;

    /**
     * 销售外商
     */
    @TableField("conamec")
    private String conamec;

    /**
     * 主表主键
     */
    @TableField("uniqueid")
    private Long uniqueid;

    /**
     * 国别
     */
    @TableField("Country")
    private String Country;

    /**
     * 省
     */
    @TableField("State")
    private String State;

    /**
     * 市
     */
    @TableField("City")
    private String City;

}
