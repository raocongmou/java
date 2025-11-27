package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.AcctCurrencycode;

/**
 * 币种业务对象 Acct_CurrencyCode
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@AutoMapper(target = AcctCurrencycode.class, reverseConvertGenerate = false)
@EqualsAndHashCode(callSuper = true)
public class AcctCurrencycodeBo extends MyBaseEntity {

    /**
     * 币符
     */
    @NotBlank(message = "币符不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 符号
     */
    @NotBlank(message = "符号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencysym;

    /**
     * 中文名称
     */
    @NotBlank(message = "中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyname;

    /**
     * 英文名称
     */
    @NotBlank(message = "英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencynameE;

    /**
     * 类型（0：普通币种；1：统计比；2：本位币）
     */
    @NotBlank(message = "类型（0：普通币种；1：统计比；2：本位币）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jiz;

    /**
     * 兑换单位
     */
    @NotNull(message = "兑换单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long currencyunit;

    /**
     * 主键
     */
//    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long intsid;

    /**
     * $column.columnComment
     */
//    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ecomcode;



}
