package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 单证联系信息对象 IE_InvContactInfo
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_InvContactInfo")
public class IeInvcontactinfo extends MyBaseEntity{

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
     * 公司信息表id
     */
    @TableField("ContInfoId")
    private Long ContInfoId;

    /**
     * 公司名
     */
    @TableField("CoName")
    private String CoName;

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
     * $column.columnComment
     */
    @TableField("Email")
    private String Email;

    /**
     * $column.columnComment
     */
    @TableField("BP")
    private String BP;
    @TableField("addrc")
    private String addrc;

    @TableField("Controlb")
    private String Controlb;


}
