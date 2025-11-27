package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.CompanyInfo;

import java.io.Serial;

/**
 * 【请填写功能名称】业务对象 company_info
 *
 * @author LionLi
 * @date 2025-08-06
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = CompanyInfo.class, reverseConvertGenerate = false)
public class CompanyInfoBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    //@NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 公司名
     */
    @NotBlank(message = "公司名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String coname;

    /**
     * 公司名(英)
     */
    @NotBlank(message = "公司名(英)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * 国家/地区名
     */
    @NotBlank(message = "国家/地区名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countryname;

    /**
     * 省名
     */
    @NotBlank(message = "省名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String statename;

    /**
     * 国家/地区名(英)
     */
    @NotBlank(message = "国家/地区名(英)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrynamee;

    /**
     * 省名(英)
     */
    @NotBlank(message = "省名(英)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String statenamee;

    /**
     * 城市名
     */
    @NotBlank(message = "城市名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cityname;

    /**
     * 城市名(英)
     */
    @NotBlank(message = "城市名(英)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String citynamee;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String addr;

    /**
     * 地址(英)
     */
    @NotBlank(message = "地址(英)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String addre;

    /**
     * 电话
     */
    @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 传真
     */
    //@NotBlank(message = "传真不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fax;

    /**
     * 邮编
     */
    //@NotBlank(message = "邮编不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zipcode;

    /**
     * EMail
     */
    //@NotBlank(message = "EMail不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 网址
     */
    //@NotBlank(message = "网址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 海关登记号
     */
    @NotBlank(message = "海关登记号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cocode;

    /**
     * 社会信用代码
     */
    @NotBlank(message = "社会信用代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxcode;

    /**
     * 公司简称
     */
    //@NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 帐号
     */
    //@NotBlank(message = "帐号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxno;

    /**
     * 开户行
     */
    //@NotBlank(message = "开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankname;



}
