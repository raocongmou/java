package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeCmpytinfot;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 公司联系信息业务对象 ie_cmpytinfot
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = IeCmpytinfot.class, reverseConvertGenerate = false)
public class IeCmpytinfotBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    private Long continfoid;

    /**
     * 公司名字
     */
    private String coname;

    /**
     * 地址
     */
    private String addr;

    /**
     * 英文名
     */
    private String conamee;

    /**
     * 省
     */
    private String statenamee;

    /**
     * 市
     */
    private String citynamee;

    /**
     * 英文地址
     */
    private String addre;

    /**
     * 邮编
     */
    private String zipcode;

    /**
     * 电话
     */
    private String phone;

    /**
     * 传真
     */
    private String fax;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 备注
     */
    private String remark;

    /**
     * 默认标识
     */
    private String control;

    /**
     * 公司号
     */
    private String cocode;

    /**
     * 税号
     */
    private String TaxCode;

    /**
     * 公司简称
     */
    private String conamejc;

    /**
     * 开户行
     */
    private String bankname;

    /**
     * 账号
     */
    private String taxno;

    /**
     * 1
     */
    private Long sbflag;

    /**
     * 1
     */
    private Long flag;

    /**
     * 1
     */
    private Long flag1;

    /**
     * 1
     */
    private Long flag2;

    private Integer continfotype;

    private String bp;

    private String tenantId;


}
