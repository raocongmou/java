package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeProducttaxrate;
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
 * 商品库税率表业务对象 ie_producttaxrate
 *
 * @author Xsx
 * @date 2025-08-13
 */
@Data
@AutoMapper(target = IeProducttaxrate.class, reverseConvertGenerate = false)
public class IeProducttaxrateBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pdtrid;

    /**
     * 商品ID
     */
    @NotNull(message = "商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pdtid;

    /**
     * 增值税退税率
     */
    @NotNull(message = "增值税退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtra;

    /**
     * 消费税退税率
     */
    @NotNull(message = "消费税退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtrc;

    /**
     * 增值税征税率
     */
    @NotNull(message = "增值税征税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 消费税征税率
     */
    @NotNull(message = "消费税征税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @NotNull(message = "关税税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trcst;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contrl1;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contrl2;



}
