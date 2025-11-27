package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.IeTransportcot;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.util.List;

/**
 * 运输公司业务对象 IE_TransportCoT
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@AutoMapper(target = IeTransportcot.class, reverseConvertGenerate = false)
public class IeTransportcotBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 运输公司号
     */
    private String TransCoNo;

    /**
     * 运输公司名称（英）
     */
//    @NotBlank(message = "运输公司名称（英）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameE;

    /**
     * 运输公司名称（中）
     */
    @NotBlank(message = "运输公司名称（中）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameC;

    /**
     * 地址（英）
     */
//    @NotBlank(message = "地址（英）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoAddrE;

    /**
     * 地址（中）
     */
    @NotBlank(message = "地址（中）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoAddrC;

    /**
     * 城市（英）
     */
//    @NotBlank(message = "城市（英）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CityE;

    /**
     * 城市（中）
     */
//    @NotBlank(message = "城市（中）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CityC;

    /**
     * 州/省（英）
     */
//    @NotBlank(message = "州/省（英）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String StateE;

    /**
     * 州/省（中）
     */
//    @NotBlank(message = "州/省（中）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String StateC;

    /**
     * 国家/地区（英）
     */
//    @NotBlank(message = "国家/地区（英）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CountryE;

    /**
     * 国家/地区（中）
     */
//    @NotBlank(message = "国家/地区（中）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CountryC;

    /**
     * 电话
     */
    @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Phone;

    /**
     * 传真
     */
//    @NotBlank(message = "传真不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Fax;

    /**
     * 电子邮件
     */
//    @NotBlank(message = "电子邮件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Email;

    /**
     * web地址
     */
//    @NotBlank(message = "web地址不能为空", groups = { AddGroup.class, EditGroup.class })
        @JsonProperty("www")
    private String WWW;

    /**
     * 邮政编码
     */
//    @NotBlank(message = "邮政编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ZipCode;

    /**
     * 姓名
     */
//    @NotBlank(message = "姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contact;

    /**
     * 经营性质
     */
//    @NotBlank(message = "经营性质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TransCoType;

    /**
     * 运输方式
     */
//    @NotBlank(message = "运输方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ShipVia;

    /**
     * 计费重量单位
     */
//    @NotBlank(message = "计费重量单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WeightUOM;

    /**
     * 计费体积单位
     */
//    @NotBlank(message = "计费体积单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VolumeUOM;

    /**
     * 备注
     */
    private String remark;

    /**
     * 联行号
     */
//    @NotBlank(message = "联行号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Control2;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Comshortening;

    /**
     * 开户行
     */
//    @NotBlank(message = "开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BankName;

    /**
     * 账号
     */
    private String AccountNo;

    /**
     * 新增多账号
     */
    private List<IeBanksBo> insertAccountNoList;

    /**
     * 编辑多账号
     */
    private List<IeBanksBo> updateAccountNoList;

    /**
     * 删除多账号
     */
    private List<String> deleteAccountNoList;

    /**
     * 税号
     */
//    @NotBlank(message = "税号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxno;

    /**
     * 所属银行
     */
//    @NotBlank(message = "所属银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownbank;

    /**
     * 启信宝flag1：1 是 0 否 int
     */
//    @NotNull(message = "启信宝flag1：1 是 0 否 int不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 启信宝类型flag2：2 固定 1 变动 0 无 int
     */
//    @NotNull(message = "启信宝类型flag2：2 固定 1 变动 0 无 int不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    private Long readStatus;



}
