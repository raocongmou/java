package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsChange;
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
 * 更名信息业务对象 ie_vendors_change
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Data
@AutoMapper(target = IeVendorsChange.class, reverseConvertGenerate = false)
public class IeVendorsChangeBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 关联字段
     */
//    @NotBlank(message = "关联字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String vendorno;

    /**
     * 更名钱名称
     */
//    @NotBlank(message = "更名钱名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamec;

    /**
     * 更名后名称
     */
//    @NotBlank(message = "更名后名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String newname;

    /**
     * 更名后简称
     */
//    @NotBlank(message = "更名后简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String newabb;

    /**
     * 更名人
     */
//    @NotNull(message = "更名人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 更名人
     */
//    @NotNull(message = "更名人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



}
