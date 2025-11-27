package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.system.domain.IeTable3x;

/**
 * SQLservice数据字典业务对象 IE_Table3X
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@AutoMapper(target = IeTable3x.class, reverseConvertGenerate = false)
public class IeTable3xBo{

    /**
     * 主键id
     */
    private Long RefID;

    /**
     * 字典类型
     */
    @NotBlank(message = "字典类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefObj;

    /**
     * 字典类型编码
     */
    @NotBlank(message = "字典类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefValueCode;

    /**
     * 字典类型英文值
     */
    @NotBlank(message = "字典类型英文值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refvalueE;

    /**
     * 字典类型中文值
     */
    @NotBlank(message = "字典类型中文值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefValue;


    private String UOMs;

    private String AcceleKey;
    private Long OccurTimes;
    private String AcctCode;

    /**
     * 查询关键字
     */
    private String keyword;

}
