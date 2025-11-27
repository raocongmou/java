package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeBanks;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 多账户业务对象 ie_Banks
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Data
@AutoMapper(target = IeBanks.class, reverseConvertGenerate = false)
public class IeBanksBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long BandNo;

    /**
     * 开户行账号
     */
//    @NotBlank(message = "开户行账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AccountNo;

    /**
     * 开户行名称
     */
//    @NotBlank(message = "开户行名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BankName;

    /**
     * 联行号
     */
//    @NotBlank(message = "联行号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String banknum;

    /**
     * 所属银行
     */
//    @NotBlank(message = "所属银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownbank;





}
