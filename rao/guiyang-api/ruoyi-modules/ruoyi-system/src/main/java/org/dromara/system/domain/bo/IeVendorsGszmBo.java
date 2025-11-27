package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsGszm;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 启信宝主业务对象 ie_vendors_gszm
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@AutoMapper(target = IeVendorsGszm.class, reverseConvertGenerate = false)
public class IeVendorsGszmBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 企业EID
     */
    @NotBlank(message = "企业EID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String eid;

    /**
     * 注册号
     */
    @NotBlank(message = "注册号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String regNo;

    /**
     * 社会信用代码
     */
    @NotBlank(message = "社会信用代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String creditNo;

    /**
     * 公司名称
     */
    @NotBlank(message = "公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 企业类型
     */
    @NotBlank(message = "企业类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String econKind;

    /**
     * 经营范围
     */
    @NotBlank(message = "经营范围不能为空", groups = { AddGroup.class, EditGroup.class })
    private String scope;

    /**
     * 经营期限起始日期
     */
    @NotNull(message = "经营期限起始日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date termStart;

    /**
     * 经营期限结束日期
     */
    @NotNull(message = "经营期限结束日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date termEnd;

    /**
     * 法定代表人
     */
    @NotBlank(message = "法定代表人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String operName;

    /**
     * 成立日期
     */
    @NotNull(message = "成立日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startDate;

    /**
     * 注册资本(新)
     */
    @NotBlank(message = "注册资本(新)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String registCapiNew;

    /**
     * 货币单位
     */
    @NotBlank(message = "货币单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyUnit;

    /**
     * 企业状态码
     */
    @NotBlank(message = "企业状态码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String newStatusCode;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 电话
     */
    @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 邮箱
     */
    @NotBlank(message = "邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 网址
     */
    @NotBlank(message = "网址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String webUrl;

    /**
     * 域名
     */
    @NotBlank(message = "域名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String domain;

    /**
     * 分支机构
     */
    @NotBlank(message = "分支机构不能为空", groups = { AddGroup.class, EditGroup.class })
    private String subsidiaryName;



}
