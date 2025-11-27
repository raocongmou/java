package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 国内采购合同-联系信息对象 IE_POContactInfo
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_POContactInfo")
public class IePocontactinfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "POContactInfoID", type = IdType.AUTO)
    private Long POContactInfoID;

    /**
     * 采购合同号
     */
    @TableField("PONO")
    private String PONO;

    /**
     * 买方
     */
    @TableField("CoName")
    private String CoName;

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
     * 部门
     */
    @TableField("DeptName")
    private String DeptName;

    /**
     * 联系人
     */
    @TableField("Contact")
    private String Contact;

    /**
     * 职务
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
     * E-mail
     */
    @TableField("Email")
    private String Email;

    /**
     * 地址
     */
    @TableField("Addr")
    private String Addr;

    /**
     * 用户类型(B买方V卖方)
     */
    @TableField("Controla")
    private String Controla;

    /**
     * 税务登记号
     */
    @TableField("taxcode")
    private String taxcode;

    /**
     * 开户银行
     */
    @TableField("bankname")
    private String bankname;

    /**
     * 银行账号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 海关编码
     */
    @TableField("cocode")
    private String cocode;

    /**
     * 开票备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;
    /**
     * 公司id
     */
    @TableField("ContInfoId")
    private Long ContInfoId;




}
