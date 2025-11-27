package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeInsurCoT;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.util.List;

/**
 * 保险公司业务对象 IE_InsurCoT
 *
 * @author skype
 * @date 2025-02-17
 */
@Data
@AutoMapper(target = IeInsurCoT.class, reverseConvertGenerate = false)
public class IeInsurCoTBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 保险公司号
     */
//     @NotBlank(message = "保险公司号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurCoNo;

    /**
     * 公司英文名称
     */
    // @NotBlank(message = "公司英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameE;

    /**
     * 公司中文名称
     */
     @NotBlank(message = "公司中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameC;

    /**
     * 英文地址
     */
    // @NotBlank(message = "英文地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoAddrE;

    /**
     * 中文地址
     */
     @NotBlank(message = "中文地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoAddrC;

    /**
     * 城市英文
     */
    // @NotBlank(message = "城市英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CityE;

    /**
     * 城市中文
     */
    // @NotBlank(message = "城市中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CityC;

    /**
     * 州/省英文
     */
    // @NotBlank(message = "州/省英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String StateE;

    /**
     * 州/省中文
     */
    // @NotBlank(message = "州/省中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String StateC;

    /**
     * 国家/地区英文
     */
    // @NotBlank(message = "国家/地区英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CountryE;

    /**
     * 国家/地区中文
     */
    // @NotBlank(message = "国家/地区中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CountryC;

    /**
     * 电话
     */
     @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Phone;

    /**
     * 传真
     */
    // @NotBlank(message = "传真不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Fax;

    /**
     * 邮箱
     */
    // @NotBlank(message = "邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Email;

    /**
     * 网址
     */
    // @NotBlank(message = "网址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WWW;

    /**
     * 邮政编码
     */
    // @NotBlank(message = "邮政编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ZipCode;

    /**
     * 公司类型
     */
    // @NotBlank(message = "公司类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurCoType;

    /**
     * 保险范围
     */
//    // @NotBlank(message = "保险范围不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurCoverage;

    /**
     * 状态
     */
//    // @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Status;

    /**
     * 扩展
     */
//    // @NotBlank(message = "扩展不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Control1;

    /**
     * 联行号
     */
//    // @NotBlank(message = "联行号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Control2;

    /**
     * 备注
     */
//    // @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 账号
     */
//    // @NotBlank(message = "账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AccountNo;

    /**
     * 开户行
     */
//    // @NotBlank(message = "开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BankName;

    /**
     * 税号
     */
//    // @NotBlank(message = "税号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxno;

    /**
     * 所属银行
     */
//    // @NotBlank(message = "所属银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownbank;


    /**
     * 新增联系人
     */
    List<IeInsurcocontacttBo> insertContactList;

    /**
     * 修改联系人
     */
    List<IeInsurcocontacttBo> updateContactList;

    /**
     * 删除联系人
     */
    List<Long> deleteContactList;

    /**
     * 新增保险费率
     */
    List<IeInsurratetBo> insertRateList;

    /**
     * 修改保险费率
     */
    List<IeInsurratetBo> updateRateList;

    /**
     * 删除保险费率
     */
    List<Long> deleteRateList;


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



}
