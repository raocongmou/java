package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendemployeepending;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 商品准入合作方信息业务对象 ie_vendemployeepending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@AutoMapper(target = IeVendemployeepending.class, reverseConvertGenerate = false)
public class IeVendemployeependingBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 供应商编号
     */
    @NotBlank(message = "供应商编号不能为空", groups = { EditGroup.class })
    private String vendorno;

    /**
     * 合作方id
     */
    @NotNull(message = "合作方id不能为空", groups = { EditGroup.class })
    private Long employeeid;



}
