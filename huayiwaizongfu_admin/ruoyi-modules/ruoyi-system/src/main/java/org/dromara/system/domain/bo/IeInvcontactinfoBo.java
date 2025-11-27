package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeInvcontactinfo;

import java.io.Serial;

/**
 * 单证联系信息业务对象 IE_InvContactInfo
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = IeInvcontactinfo.class, reverseConvertGenerate = false)
public class IeInvcontactinfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 联系信息主键
     */
    private Long ContactInfoID;

    /**
     * 单证编号
     */
    private String InvoiceNo;

    /**
     * 公司信息表id
     */
    private Long ContInfoId;

    /**
     * 公司名
     */
    private String CoName;

    /**
     * 国别
     */
    private String Country;

    /**
     * 省
     */
    private String State;

    /**
     * 市
     */
    private String City;

    /**
     * $column.columnComment
     */
    private String Deptname;

    /**
     * 联系人
     */
    private String Contact;

    /**
     * 职位
     */
    private String Title;

    /**
     * 邮政编码
     */
    private String ZipCode;

    /**
     * 电话
     */
    private String Phone;

    /**
     * 传真
     */
    private String Fax;

    /**
     * $column.columnComment
     */
    private String Email;

    /**
     * $column.columnComment
     */
    private String BP;

    /**
     * 地址
     */
    private String Addr;

    /**
     * 信息类型 C 客户  B 公司
     */
    private String Controla;

    /**
     * $column.columnComment
     */
    private String Controlb;

    /**
     * $column.columnComment
     */
    private String addrc;

    /**
     * 销售外商
     */
    private String conamec;

    /**
     * 主表主键
     */
    @NotNull(message = "主表主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long uniqueid;



}
