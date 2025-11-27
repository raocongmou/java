package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import org.dromara.system.domain.TCodes;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 海关基础数据详情业务对象 t_codes
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@AutoMapper(target = TCodes.class, reverseConvertGenerate = false)
public class TCodesBo {



    /**
     * 主键
     */
    private Long pkid;


    /**
     * 编码分类
     */
    @NotBlank(message = "编码分类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String codeobj;

    /**
     * 编码分类中文备注
     */
    @NotBlank(message = "编码分类中文备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String codeobjdesc;

    /**
     * 编码值
     */
    @NotBlank(message = "编码值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String code;

    /**
     * 中文名称
     */
    @NotBlank(message = "中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String namec;

    /**
     * 英文名称
     */
    @NotBlank(message = "英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String namee;

    /**
     * 简称
     */
    @NotBlank(message = "简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String abbr;

    /**
     * 编码值1
     */
    @NotBlank(message = "编码值1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String code1;

    /**
     * 中文名称1
     */
    @NotBlank(message = "中文名称1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String namec1;

    /**
     * 英文名称1
     */
    @NotBlank(message = "英文名称1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String namee1;

    /**
     * 简称1
     */
    @NotBlank(message = "简称1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String abbr1;

    /**
     * 转换率
     */
    @NotNull(message = "转换率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rate;

    /**
     * 使用标识符（0废弃，1使用）
     */
    @NotNull(message = "使用标识符（0废弃，1使用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 地区
     */
    @NotBlank(message = "地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attr1;



}
