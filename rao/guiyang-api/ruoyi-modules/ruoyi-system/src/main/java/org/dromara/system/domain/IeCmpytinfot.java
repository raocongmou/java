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
 * 公司联系信息对象 ie_cmpytinfot
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_cmpytinfot")
public class IeCmpytinfot extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "continfoid",type = IdType.AUTO)
	private Long continfoid;


    /**
     * 移动电话
     */
    @TableField("bp")
    private String bp;
    /**
     * 公司类型
     */
    @TableField("continfotype")
    private Integer continfotype;

    /**
     * 公司名字
     */
    @TableField("coname")
    private String coname;

    /**
     * 地址
     */
    @TableField("addr")
    private String addr;

    /**
     * 英文名
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 省
     */
    @TableField("statenamee")
    private String statenamee;

    /**
     * 市
     */
    @TableField("citynamee")
    private String citynamee;

    /**
     * 英文地址
     */
    @TableField("addre")
    private String addre;

    /**
     * 邮编
     */
    @TableField("zipcode")
    private String zipcode;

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
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 默认标识
     */
    @TableField("control")
    private String control;

    /**
     * 公司号
     */
    @TableField("cocode")
    private String cocode;

    /**
     * 税号
     */
    @TableField("TaxCode")
    private String TaxCode;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 开户行
     */
    @TableField("bankname")
    private String bankname;

    /**
     * 账号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 1
     */
    @TableField("sbflag")
    private Long sbflag;

    /**
     * 1
     */
    @TableField("flag")
    private Long flag;

    /**
     * 1
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 1
     */
    @TableField("flag2")
    private Long flag2;

    private String tenantId;


}
