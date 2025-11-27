package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeReftablex;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 业务基础数据主业务对象 IE_RefTableX
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@AutoMapper(target = IeReftablex.class, reverseConvertGenerate = false)
public class IeReftablexBo {



    /**
     * 主键
     */
    private Long RefID;

    /**
     * 业务类型
     */
    @NotBlank(message = "业务类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefObj;

    /**
     * 业务类型名称
     */
    @NotBlank(message = "业务类型名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefValue;

    /**
     * 业务类型英文名
     */
    @NotBlank(message = "业务类型英文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refvalueE;

    /**
     * 业务类型备注
     */
    @NotBlank(message = "业务类型备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Classs;



}
