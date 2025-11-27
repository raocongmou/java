package org.dromara.system.domain.bo;

import org.dromara.system.domain.TCodesMain;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 海关基础数据主业务对象 t_codes_main
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@AutoMapper(target = TCodesMain.class, reverseConvertGenerate = false)
public class TCodesMainBo{

    /**
     * 编码分类
     */
    @NotBlank(message = "编码分类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String codeobj;

    /**
     * 中文备注
     */
    @NotBlank(message = "中文备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String codeobjdesc;


    private Long tcodetypeId;



}
