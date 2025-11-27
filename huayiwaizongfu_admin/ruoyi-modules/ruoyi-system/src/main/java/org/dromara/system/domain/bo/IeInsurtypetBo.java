package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeInsurtypet;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 保险险种管理业务对象 IE_InsurTypeT
 *
 * @author skype
 * @date 2025-03-11
 */
@Data
@AutoMapper(target = IeInsurtypet.class, reverseConvertGenerate = false)
public class IeInsurtypetBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 保险险种
     */
    @NotBlank(message = "保险险种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurType;

    /**
     * 中文名称
     */
    @NotBlank(message = "中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurTypNameC;

    /**
     * 英文名称
     */
    @NotBlank(message = "英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurTypNameE;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Insurgoodrate;

    /**
     * 保险条款说明中文
     */
    @NotBlank(message = "保险条款说明中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurTermC;

    /**
     * 保险条款说明英文
     */
    @NotBlank(message = "保险条款说明英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InsurTermE;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contrla;



}
