package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.system.domain.AcctCurrencyDict;

import java.io.Serial;

/**
 * 币种字典业务对象 acct_currency_dict
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Data
@AutoMapper(target = AcctCurrencyDict.class, reverseConvertGenerate = false)
public class AcctCurrencyDictBo {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 货币代码（如USD、CNY）
     */
    @NotBlank(message = "货币代码（如USD、CNY）不能为空", groups = { EditGroup.class })
    private String currencyCode;

    /**
     * 货币名称（如美元、人民币）
     */
    @NotBlank(message = "货币名称（如美元、人民币）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyName;

    /**
     * 发行国家/地区
     */
    @NotBlank(message = "发行国家/地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String country;

    /**
     * 货币符号（如$、¥）
     */
    @NotBlank(message = "货币符号（如$、¥）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencySymbol;

    /**
     * 汇率单位（默认100外币）
     */
    @NotNull(message = "汇率单位（默认100外币）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long unit;

    /**
     * 是否活跃（1-是，0-否）
     */
    @NotNull(message = "是否活跃（1-是，0-否）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isActive;

    /**
     * 货币英文名称
     */
    @NotBlank(message = "货币英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyEnglishName;



}
