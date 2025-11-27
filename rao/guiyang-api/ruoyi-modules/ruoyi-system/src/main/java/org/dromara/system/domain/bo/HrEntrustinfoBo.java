package org.dromara.system.domain.bo;

import org.dromara.system.domain.HrEntrustinfo;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 合作方基本信息业务对象 hr_entrustinfo
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@AutoMapper(target = HrEntrustinfo.class, reverseConvertGenerate = false)
public class HrEntrustinfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sid;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 法人代表
     */
    @NotBlank(message = "法人代表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String legalman;

    /**
     * 注册资本(万元)
     */
    @NotNull(message = "注册资本(万元)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal registeredcap;

    /**
     * 成立日期
     */
    @NotNull(message = "成立日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startdate;

    /**
     * 联系人1
     */
    @NotBlank(message = "联系人1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactc1;

    /**
     * 联系人2
     */
    @NotBlank(message = "联系人2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactc2;

    /**
     * 联系人3
     */
    @NotBlank(message = "联系人3不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactc3;

    /**
     * 电话1
     */
    @NotBlank(message = "电话1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone1;

    /**
     * 电话2
     */
    @NotBlank(message = "电话2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone2;

    /**
     * 电话3
     */
    @NotBlank(message = "电话3不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone3;

    /**
     * 手机1
     */
    @NotBlank(message = "手机1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bp1;

    /**
     * 手机2
     */
    @NotBlank(message = "手机2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bp2;

    /**
     * 手机3
     */
    @NotBlank(message = "手机3不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bp3;

    private String email1;

    private String tenantId;



}
