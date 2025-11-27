package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 保险公司联系人对象 IE_InsurCoContactT
 *
 * @author skype
 * @date 2025-03-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_InsurCoContactT")
public class IeInsurcocontactt extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "PreferOrder", type = IdType.AUTO)
    private Long PreferOrder;

    /**
     * 保险公司号
     */
    @TableField("InsurCoNo")
    private String InsurCoNo;

    /**
     * 姓名
     */
    @TableField("Name")
    private String Name;

    /**
     * 职务
     */
    @TableField("Title")
    private String Title;

    /**
     * 地址
     */
    @TableField("Addr")
    private String Addr;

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
     * 移动电话
     */
    @TableField("MobilPhone")
    private String MobilPhone;

    /**
     * BP机
     */
    @TableField("BP")
    private String BP;




}
