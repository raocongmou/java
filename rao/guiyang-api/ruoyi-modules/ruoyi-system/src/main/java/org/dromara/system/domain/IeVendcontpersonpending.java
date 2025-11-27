package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 商品准入联系信息对象 ie_vendcontpersonpending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_vendcontpersonpending")
public class IeVendcontpersonpending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "VendorConperId", type = IdType.AUTO)
    private Long VendorConperId;

    /**
     * 关联国内公司编号
     */
    @TableField("VendorNo")
    private String VendorNo;

    /**
     * 姓名
     */
    @TableField("Name")
    private String Name;

    /**
     * 职务
     */
    @TableField("PerTitle")
    private String PerTitle;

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
     * 手机号码
     */
    @TableField("MobilPhone")
    private String MobilPhone;

    /**
     * BP机
     */
    @TableField("BP")
    private String BP;

    /**
     * 邮箱
     */
    @TableField("Email")
    private String Email;

    /**
     *
     */
    @TableField("EmployeeId")
    private Long EmployeeId;




}
