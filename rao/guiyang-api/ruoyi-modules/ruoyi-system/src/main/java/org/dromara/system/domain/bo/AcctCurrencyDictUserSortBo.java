package org.dromara.system.domain.bo;

import org.dromara.system.domain.AcctCurrencyDictUserSort;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;

/**
 * 用户货币字典设置业务对象 acct_currency_dict_user_sort
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Data
@AutoMapper(target = AcctCurrencyDictUserSort.class, reverseConvertGenerate = false)
public class AcctCurrencyDictUserSortBo {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 货币编码
     */
    @NotBlank(message = "货币编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyCode;

    /**
     * 排序
     */
    @NotNull(message = "排序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sortOrder;



}
