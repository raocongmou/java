package org.dromara.system.domain.bo;

import org.dromara.system.domain.TMiddlegroundDataobjs;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 控制台基础数据分类业务对象 t_middleground_dataobjs
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Data
@AutoMapper(target = TMiddlegroundDataobjs.class, reverseConvertGenerate = false)
public class TMiddlegroundDataobjsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 编码
     */
    @NotBlank(message = "编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataobj;

    /**
     * 中文名
     */
    @NotBlank(message = "中文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataobjname;

    /**
     * 权限控制
     */
    @NotNull(message = "权限控制不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long scopeflag;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataobjdesc;



}
