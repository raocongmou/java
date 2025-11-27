package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.PubCountryx;

import java.io.Serial;

/**
 * 国家地区业务对象 Pub_CountryX
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = PubCountryx.class, reverseConvertGenerate = false)
public class PubCountryxBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long CountryID;

    /**
     * 城市中文
     */
    @NotBlank(message = "城市中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CountryName;

    /**
     * 城市英文
     */
    @NotBlank(message = "城市英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrynameE;

    /**
     * 编码
     */
    @NotBlank(message = "编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrycodeE;

    /**
     * 编码简写
     */
    @NotBlank(message = "编码简写不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrycodeC;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long CapitalID;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ContinentID;

    /**
     * 自定义编码
     */
    @NotBlank(message = "自定义编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CustomNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ETCNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno2;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno3;



}
