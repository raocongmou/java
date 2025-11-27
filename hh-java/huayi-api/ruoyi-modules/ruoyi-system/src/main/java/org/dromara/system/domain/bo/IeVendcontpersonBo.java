package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendcontperson;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 国内公司联系人业务对象 IE_VendContPerson
 *
 * @author Xsx
 * @date 2025-03-21
 */
@Data
@AutoMapper(target = IeVendcontperson.class, reverseConvertGenerate = false)
public class IeVendcontpersonBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;



    /**
     * 关联国内公司编号
     */
    private String vendorNo;

    /**
     * 姓名
     */
    private String name;

    /**
     * 职务
     */
    private String perTitle;

    /**
     * 地址
     */
    private String addr;

    /**
     * 电话
     */
    private String phone;

    /**
     * 传真
     */
    private String fax;

    /**
     * 手机号码
     */
    private String mobilPhone;

    /**
     * BP机
     */
    private String bP;

    /**
     * 邮箱
     */
    private String email;

    private Long vendorConperId;


}
