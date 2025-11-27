package org.dromara.system.domain.bo;

import org.dromara.system.domain.THscodeFlNew;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 商品大类业务对象 t_hscode_fl_new
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Data
@AutoMapper(target = THscodeFlNew.class, reverseConvertGenerate = false)
public class THscodeFlNewBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品分类名称
     */
    @NotBlank(message = "商品分类名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 海关编码
     */
    @NotBlank(message = "海关编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hscode;

    /**
     * 名字
     */
    @NotBlank(message = "名字不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 编码1
     */
    @NotBlank(message = "编码1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String code;



}
