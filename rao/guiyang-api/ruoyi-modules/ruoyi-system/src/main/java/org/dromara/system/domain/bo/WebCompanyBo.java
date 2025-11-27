package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.WebCompany;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 企业信息业务对象 web_company
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@AutoMapper(target = WebCompany.class, reverseConvertGenerate = false)
public class WebCompanyBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long companyId;

    /**
     * 公司名称
     */
    @NotBlank(message = "公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyName;

    /**
     * 公司Logo地址
     */
    @NotBlank(message = "公司Logo地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String logoUrl;

    /**
     * 公司简介
     */
    @NotBlank(message = "公司简介不能为空", groups = { AddGroup.class, EditGroup.class })
    private String description;

    /**
     * 公司地址
     */
    @NotBlank(message = "公司地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 联系邮箱
     */
    @NotBlank(message = "联系邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 公司官网
     */
    @NotBlank(message = "公司官网不能为空", groups = { AddGroup.class, EditGroup.class })
    private String website;

    /**
     * 产品主键
     */
    private Long productId;

    /**
     * 经度
     */
    @NotBlank(message = "经度不能为空", groups = { AddGroup.class, EditGroup.class })
    private String longitude;

    /**
     * 纬度
     */
    @NotBlank(message = "纬度不能为空", groups = { AddGroup.class, EditGroup.class })
    private String latitude;


    @NotBlank(message = "上传的对应的表模块编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    private Integer orderNum;

    private Integer status;



}
